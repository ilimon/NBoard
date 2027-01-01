# NBoard Plus: agent instructions

## What this is
Bangla-first, privacy-respecting Android IME. Kotlin + Jetpack Compose UI, Rust core (`borno-engine`) over JNI, JSON layouts and themes, `.bornolang` language packs. GPL-3.0.

- Repo: `ilimon/NBoard`, default branch `main`. App ID: `io.github.ilimon.nboard` (source packages remain `com.codepotro.borno.*`).
- Lineage: JayedAhsan/Kiebord -> Aapan19/Kiebord (KieBoard+) -> this fork. See FORK.md.
- Fork goal: a maintained, telemetry-free KieBoard+ fork with its own branding and verifiable signed releases.

## Modules
`app`, `core/common`, `core/data`, `core/theme`, `feature/ime`, `feature/themedesigner`, `native/borno-engine`

## Toolchain (from build files)
JDK 17, compileSdk/targetSdk 36, minSdk 24, NDK 26.2.11394342, Gradle 9.1.0, AGP 9.0.1, Kotlin 2.2.10, Rust edition 2021 (CI uses stable).

## Editions
`-Pedition=full|medium|lite`, default `medium`. Full: ML Kit and Bergamot. Medium: Bergamot only (development). Lite: neither. Releases ship Full and Lite.

## Commands (taken from CI; run them before trusting a change)
- Kotlin tests: `./gradlew -Pedition=full testDebugUnitTest`, then again with `lite`
- Rust tests: `cargo test --manifest-path native/borno-engine/Cargo.toml`
- Debug APK: `./gradlew assembleDebug`
- Rust for Android (needs cargo-ndk), from `native/borno-engine`:
  `cargo ndk -t arm64-v8a -t armeabi-v7a -t x86_64 -o ../../feature/ime/src/main/jniLibs build --release`
- No instrumented tests exist.

## Code map
`IME` = `feature/ime/src/main/java/com/codepotro/borno/feature/ime`
`DATA` = `core/data/src/main/java/com/codepotro/borno/data`
`SETTINGS` = `app/src/main/java/com/codepotro/borno/kiebord/ui/settings`

- Input path: `IME/KiebordService.kt`
- Rust FFI: `IME/NativeEngine.kt`, `native/borno-engine/src/lib.rs`
- Suggestion ranking: `native/borno-engine/src/dictionary/mod.rs`
- Cursor-aware prefix: `IME/action/ComposingWordUtils.kt` (`suggestionPrefix`)
- Layout loader: `DATA/layout/LayoutRepository.kt`
- Language packs: `DATA/langpack/LanguagePackRepository.kt`
- Clipboard: `IME/clipboard/SandboxedClipboardManager.kt`, `ClipboardSensitiveDetector.kt`
- Quick actions: `IME/action/QuickActionResolver.kt`, `ShortcutRegistry.kt`
- Translation: `IME/translate/`
- Settings: `SETTINGS/`

## Conventions
- Minimal diffs, no drive-by reformatting.
- One logical change per commit; the message states why.
- Tests: JUnit 4 for Kotlin, built-in `#[cfg(test)]` for Rust.
- New UI text goes in `strings.xml` (`app` or `feature/ime`). Much existing text is still hardcoded; do not migrate it unasked.
- Work on a branch, open a PR, merge only after CI passes.

## Workflow
1. Read the code you will change and its callers and tests. Check `git log` for that file.
2. State the problem and plan in a few lines. Ask if the request is ambiguous or touches a hard rule.
3. For a bug, write a failing test first where the code is testable.
4. Make the smallest change that solves it. Match the surrounding style.
5. Stage, then run `scripts/verify.sh`. Fix failures; never weaken a test or the script to pass.
6. Review your own diff against the list below, then open a PR.

## Quality bar (reject your own diff if it has any of these)
- Unrequested refactors, renames, reformatting or files.
- Abstractions with one caller, speculative options, dead or commented-out code.
- Comments that restate the code, or docs that claim unimplemented behaviour.
- Swallowed exceptions, new `!!`, blocking I/O on the main thread.
- Allocation or disk access added to the per-keystroke or draw path.
- A new dependency where the standard library or existing code will do.
- `KiebordService.kt` and `KeyboardRootView.kt` are very large: put new logic in a focused file, but do not split them unasked.

## Definition of done
- `scripts/verify.sh` passes, or every skipped step is named in the PR and passes in CI.
- Behaviour that unit tests cannot reach (IME UI, gestures, clipboard on device) is listed as needing device testing, never reported as verified.
- Layout or language changes are checked against `tests/*.tsv` where relevant.
- README, CHANGELOG and this file are updated when behaviour or commands change.
- The PR says what changed, why, how it was verified and what was not.

## Hard rules
- No telemetry. No network call without explicit user opt-in.
- Never log clipboard contents, keystrokes or user text.
- Keep GPL-3.0 headers, attribution and CLA references (`CLA.md`; the CLA workflow stays disabled, no CLA is required here).
- Never commit keystores, passwords, tokens or base64 secrets.
- Stop and ask before: dependency swaps, layout or pack schema migrations, licensing-relevant changes, IME network permission changes, release tags.
- If git signing or auth fails, report it and stop. Do not work around it without explicit approval.

## Release
Tag `v*` triggers `release.yml`: signed Full and Lite APKs for arm64-v8a and armeabi-v7a. Secrets: `KEYSTORE_B64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` (`nboard`), `KEY_PASSWORD`. Bump `versionCode` and `versionName` first.

The workflow runs Kotlin (full + lite), Rust and release-notes composer tests
before building. APK and artifact names carry the tag version. The GitHub
release body is composed by `scripts/make_release_notes.py` from
`.github/RELEASE_TEMPLATE.md` and the tag's CHANGELOG.md section (unit tests
in `scripts/tests/`, run with `python3 -m unittest discover -s scripts/tests`).

Certificate SHA-256:
`94:31:83:76:1F:A7:0D:F7:9C:67:00:A8:62:6A:F7:62:2C:20:63:7C:E0:92:6F:C4:FA:61:B7:CC:26:CD:4C:BE`

Build gotchas (v2.2.0 postmortem — do not repeat):
- `dtolnay/rust-toolchain` requires a ref (`@stable`), never a commit SHA —
  SHA pins install a toolchain without Android std targets (E0463).
- The `x86_64-linux-android` Rust target IS required: Gradle `buildRustCore`
  compiles Rust for x86_64 even though release APK splits are ARM-only.
  Do not remove it from the workflow toolchain targets or `cargo ndk`.
- The tag-on-main ancestry check needs `fetch-depth: 0` on the build-release
  checkout; depth-1 clones produce false negatives.
- Workflow dispatch (`gh workflow run`) is not permitted for this integration;
  use the GitHub UI to run workflows manually.

## Permissions today
INTERNET, ACCESS_NETWORK_STATE, RECORD_AUDIO, VIBRATE, READ_MEDIA_IMAGES, READ_EXTERNAL_STORAGE (to API 32). Any addition needs approval.

## Known conflict
`.github/PULL_REQUEST_TEMPLATE.md` still asks contributors to accept an upstream CLA covering closed-source use, which contradicts "No CLA required". Do not tick those boxes or edit the template without the owner's decision.

## Brand
Sources and rules: `docs/brand/`. Ink `#0F1A24`, paper `#F6F1E7`, coral `#F2603B`, emerald `#0E8A6E`.

Design system values live in `design/tokens.json`; `python3 design/build.py`
generates `core/theme` `DesignTokens.kt` (see `design/DESIGN.md`). The landing
page uses its own design in `docs/styles/` + `docs/scripts/`. CI runs
`design/build.py --check` in `guard.yml`.

## Typography

Font pair: **Reyk** (Latin, 400/600) + **Anek Bangla** (Bangla, 400/600), both
OFL. Mapped in `KiebordTheme.kt` `KeyboardFontFamily`:
Normal(400)→regular, Medium(500)→regular, SemiBold(600)→semibold, Bold(700)→semibold.
Both fonts use identical weight mapping — no per-script weight divergence.
Monospace (system) is kept only for Theme Designer hex codes.

Matra keys use the Unicode-standard dotted circle (U+25CC) as base — this is
correct rendering, not a bug. No alternate base-consonant labelling setting.

