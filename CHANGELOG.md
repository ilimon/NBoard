# Changelog

All notable changes to NBoard Plus are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [2.4.0] — 2027-01-02

### Removed
- Screenshot auto-copy and image clipboard entirely (#70): deleted
  `ScreenshotWatcher` (MediaStore ContentObserver), `ClipboardPermissionActivity`,
  `ClipboardImage` composable, and all image support in `SandboxedClipboardManager`.
  Removed `READ_MEDIA_IMAGES` and `READ_EXTERNAL_STORAGE` permissions from the
  manifest. This also removes continuous MediaStore scanning overhead.

### Added
- Clipboard panel header shows clip count `(N)` when clips exist (#71)
- Clear-all button in clipboard panel header (visible when unpinned clips exist),
  with a confirmation dialog that states pinned clips are kept (#71)

### Fixed
- Reverted 300ms debounced clipboard save (#71): call sites are discrete user
  actions (copy, pin, delete, edit), not high-frequency; the debounce risked
  losing clipboard changes if the keyboard was destroyed within the delay window

### Changed
- Landing page version bumped to v2.3.0 download links and verify command (#69)
- AGENTS.md permissions list corrected: `READ_MEDIA_IMAGES` and
  `READ_EXTERNAL_STORAGE` no longer requested (removed in #70)

## [2.3.0] — 2027-01-01

### Added
- Theme import hardening: `.bornotheme` zip extraction capped at 256 entries,
  16 MB per entry and 64 MB total (zip-bomb / disk-exhaustion protection);
  embedded base64 wallpapers capped at 12M chars (~9 MB decoded) (#64)
- Feature-grid icons redrawn on the landing page: book for Offline
  dictionaries, I-beam cursor for Text editing, hand pointer for Fits your
  hand (#67)

### Changed
- Rust core: clippy clean (zero warnings), canonical `Ord`/`PartialOrd`
  for the f32-backed `State` type, 22 transitive dependency patch updates
  in `Cargo.lock` (#63)
- Typography and matra policy documented in AGENTS.md: Reyk + Anek Bangla
  400/600 with identical weight mapping; matra keys use the Unicode-standard
  U+25CC dotted-circle base (#66)
- Upstream sync state now tracks both Aapan19/Kiebord and JayedAhsan/Kiebord
  (#65)

### Fixed
- Test off-by-one in the zip entry-count cap unit test (#64)

## [2.2.0] — 2027-01-01

### Added
- Landing page polish: mobile navigation with sticky header, verifiable
  download block (APK sizes, release date, copy buttons for the verify
  command and SHA-256), complete social/SEO metadata (OG/Twitter, manifest,
  JSON-LD, robots.txt, sitemap.xml), accessible theme tabs with keyboard
  navigation and live captions
- Theme previews converted to WebP (about 60% smaller)
- Upstream sync monitor: scheduled workflow opens an issue when
  Aapan19/Kiebord moves ahead (`.upstream-sync-state`)

### Changed
- Bangla UI font switched to **Anek Bangla** (Google Fonts, SIL OFL) with
  real Regular/SemiBold weights mapped to match Reyk; Hadi and
  `SpacebarFont` removed — Reyk + Anek Bangla is now the only typography
  in app and landing
- Debug APK builds are manual-dispatch only; guard runs on push and PR;
  concurrency groups on all workflows
- Release workflow hardened: SHA-pinned actions, tag-on-main verification,
  cargo-ndk caching, unused x86_64 Rust target dropped
- CONTRIBUTING.md rewritten for the fork (GPL-3.0, no CLA); FORK.md updated
  with the upstream sync policy

### Fixed
- De-brand: "Share Borno" toolbar label → "Share NBoard Plus" (EN + BN)
- About licenses: stale Hadi credit replaced with Reyk + Anek Bangla

## [2.1.1] — 2027-01-01

### Security
- Language pack install rejects unsafe pack ids (`..`, path separators,
  hidden names) that could empty arbitrary directories, including the app's
  own data folder (#46)

### Fixed
- Auto-space after suggestion works mid-sentence: the next real character
  is inspected (zero-width characters skipped), the composing text is
  validated before stripping, and a newline remains a hard stop (#46)

### Changed
- App UI and landing page typography: Reyk Regular/SemiBold (Noah Burney,
  SIL OFL) for Latin text and Alinur Nakkhatra (Md. Alinur Islam, Lipighor)
  for Bangla, replacing Google Sans / Inter / Noto Sans Bengali. License
  texts ship in `docs/assets/fonts/`; the landing footer carries the
  Lipighor webfont backlink required by their EULA (#45)

## [2.1.0] — 2026-12-30

### Added
- Suggestion text size setting (Smaller / Default / Larger) under
  Corrections & Suggestions, applied to the keyboard suggestion strip
- Landing page rebuilt to the approved design (`docs/styles/`, `docs/scripts/`,
  `docs/assets/`) with real keyboard preview images replacing CSS key mocks;
  README links the landing page and shows theme previews
- Crisp vector-rendered keyboard preview images for the landing page and
  README, rendered from the real theme and layout data; new release banner,
  store feature graphic and social preview art

### Fixed
- Bangla phonetic: `eZ` now produces `এ্য` (for example `eZap` → `এ্যাপ`) in
  both the Borno and Swadhin phonetic engines (upstream issue #66)


## [2.0.1] — 2026-12-30

### Added
- Repo cleanup: removed a stale `.gitignore` entry and the unreferenced
  `en_sample.dict` asset (`gradle.properties` confirmed unchanged — CI showed
  its AGP flags are load-bearing)
- Design tokens wired in: `design/build.py --check` runs in CI (`guard.yml`),
  the landing page consumes generated `docs/tokens.css`, and generated
  `core/theme` `DesignTokens.kt` now backs `BrandColors` brand values

### Fixed
- Full and Medium APKs built by CI now include the offline Bergamot engine:
  `release.yml` and `debug-apk.yml` build `libbergamot_jni.so` with CMake
  (`scripts/build-bergamot.sh`). Previously no workflow produced it, so CI
  Full/Medium builds — including v2.0.0 — shipped without Bergamot translation

## [2.0.0] — 2026-12-30

### Added
- Landing page at `docs/index.html`, built on the brand assets in `docs/brand/`
  for serving via GitHub Pages
- Quick Actions settings screen, now reachable from the main settings list
- Release process: polished release-notes template (`.github/RELEASE_TEMPLATE.md`)
  composed by `scripts/make_release_notes.py` (unit tests in `scripts/tests/`),
  tag-derived APK and artifact names, and a test gate in `release.yml`
  (Kotlin full + lite, Rust, composer tests) before any signed build
- `scripts/verify.sh` gates: no new hardcoded colours outside `core/theme`,
  no new hardcoded UI text in `ui/`, and `values-bn` translation parity
- `BundledThemeQualityTest`: contrast and state rules for every bundled
  theme, plus catalog and Theme Studio preset checks
- New themes: NBoard Ink and NBoard Paper (signature pair) and the light
  Exclusive Verdant; new Signature, Pastels and Deep gallery groups
- `catalog.json` drives theme order, categories and descriptions
- Landing page and README compare all three build editions (Full / Medium
  / Lite); the landing page documents the on-device dictionary data and
  language packs

### Changed
- Version 2.0.0 (`versionCode` 7)
- Language pack catalog and all pack download URLs now point to `ilimon/NBoard`
  instead of the original `JayedAhsan/Kiebord` repository; all six `.bornolang`
  files are bundled in `language-packs/releases/` with matching SHA-256 hashes
- Default pack catalog URL in `LanguagePackRepository` repointed to this repository
- About screen update check identifies itself as `NBoard-Plus-UpdateCheck`
- OpenRouter requests identify the app as `NBoard Plus`
- New `BrandColors` palette in `core/theme` is the single source for settings,
  keyboard and theme studio colours
- Debug APK workflow now also builds on pull requests for pre-merge testing
- All 42 Borno themes now set a contrast-checked active option highlight
- Theme gallery follows the catalog order with localized titles, theme
  names on cards and descriptions in the preview sheet
- Default Dark/Default Light use the NBoard brand accents (the Default
  Light action key no longer has white-on-grey 1.34:1 text)
- Theme Studio presets credit Tokyo Night, Nord Frost, Catppuccin and
  Rosé Pine (MIT) in About and the theme guide

### Removed
- `bergamot-spike.yml` workflow (leftover experiment on a deleted branch)
- 35 dead branch triggers from the debug APK workflow; artifact renamed to
  `nboard-debug-apk`
- Upstream CLA section from the pull request template (no CLA required;
  GPL-3.0 governs contributions)

### Fixed
- README no longer claims per-app privacy profiles or a scheduled upstream-check
  workflow; neither is implemented
- CONTRIBUTING.md clone URL corrected to `ilimon/NBoard`
- IME module build fallback for REPO_SLUG corrected from `Aapan19/Kiebord`
  to `ilimon/NBoard` (affected local builds' OpenRouter referer)
- Remaining "Kiebord" brand leaks: setup-wizard subtitle, theme export author
  default, system clipboard label, About credits opening, docs guide titles
- Keyboard active-option highlight fallback was off-palette sky blue; now
  brand emerald
- Settings accessibility: 48dp back-button touch target with localized label,
  single switch focus stop with state description on toggle rows, navigation
  row roles and click labels, warning buttons no longer clip at large font
- Settings top bar and footer copy localized (English + Bengali); footer heart
  removed; main title no longer replays its animation on every return
- Onboarding wizard fully localized (English + Bengali) with live enabled/
  selected status and an accessible step indicator
- IME keyboard UI strings localized (English + Bengali) across keycaps,
  toolbar, clipboard, text-edit, emoji, kaomoji, translator, suggestions,
  language, one-handed, resizer and more-keys panels; shift key now exposes
  one-shot/caps-lock state to TalkBack; tools drawer gained an empty state
- Hardcoded accent-on colors replaced by a shared `onAccent` token; brand
  palette moved to `core/theme` (`BrandColors`)
- IME status polling now stops while the app is paused (was a 300ms loop)
- Orbit's popup label was the same colour as its background; Orbit Retro's
  enter-key gradient now meets 4.5:1 with its label

## [1.5.0] — 2026-12-26

### Added
- Full and Lite signed release APKs, each split by supported device ABI
- NBoard Exclusive themes and theme category
- Shortcut registry and Bengali-aware spacebar typography

### Changed
- Full edition includes ML Kit and Bergamot translation; Lite omits both
- Release and CI workflows build and verify both published editions

## [1.0.4] — 2026-12-25

### Fixed
- Keyboard toolbar icon: replaced broken scaled VectorDrawable with proper
  24dp stroke-based ন mark matching other toolbar icons
- Settings toolbar icon: tintable VectorDrawable matching other icons
- Custom themes now applied immediately when keyboard becomes visible
  (was only refreshing for adaptive themes)
- Theme import: prevents silent overwrites on ID collision via
  ensureUniqueThemeId()
- About screen: Star CTA as card, Maintainer=ilimon, Jayed Ahsan Saad
  moved to Contributor
- All icons replaced with rebuilt v2 pack (launcher, adaptive, in-app,
  notification)

### Changed
- Disabled resource shrinking (was stripping adaptive icon drawables)

## [1.0.3] — 2026-12-25

### Fixed
- Fixed launch crash: Compose `painterResource(R.mipmap.ic_launcher)` resolved
  to adaptive icon XML on API 26+, which does not render reliably in Compose.
  Changed to `R.drawable.ic_launcher_foreground` (plain VectorDrawable).
- Disabled `isShrinkResources` — resource shrinking could strip vector
  drawables referenced only by the adaptive icon XML.

## [1.0.2] — 2026-12-25

### Fixed
- Enabled v1 (JAR) signing alongside v2 for APK compatibility with tools
  that only verify v1 signatures (some file managers reported "Signature:
  Verified failed" on v2-only APKs)
- Release builds now fail loudly in CI if signing env vars are missing
  (previously silently built unsigned APK)
- Removed debug-APK fallback in release workflow
- Added certificate subject (CN=NBoard Plus) check to signature verification

## [1.0.1] — 2026-12-25

### Added
- NBoard Plus branding assets (launcher icons, in-app branding, docs/brand/, store assets)
- Star CTA (AboutScreen + README)

### Changed
- Full de-brand: removed support/donation links, jayed.me URLs, stale Kiebord links
- Repo renamed to `ilimon/NBoard`; all functional URLs repointed
- Disabled upstream CLA workflow (`cla.yml` → `cla.yml.disabled`); GPL-3.0 governs contributions
- Rewrote README Overview/Features to describe NBoard Plus
- Attribution understated: names kept as plain text, personal-site links removed

## [1.0.0] — 2026-12-25

### Added
- CI pipeline (`.github/workflows/ci.yml`) running Kotlin and Rust tests on every push/PR
- Rust criterion benchmarks with recorded baseline (`native/borno-engine/bench/BASELINE.md`)
- Dependabot for Gradle and Cargo dependencies
- Emoji fuzzy search with Levenshtein typo tolerance and category filter
- Clipboard sensitive-data detection (OTP, Luhn card numbers, password-like tokens)
- Quick-action customization: enable/disable/remap long-press actions
- FORK.md documenting attribution chain and fork-specific changes

### Fixed
- Cursor-aware suggestions: rank against word before cursor, not end-of-text
- Number row preference now correctly applied to symbols layouts
- Shift-hold during gesture typing now applies correct casing
- Auto-caps after keyboard reopen respects cursor position (test coverage added)

### Changed
- Rebranded from "KieBoard+" to "NBoard Plus"
- `applicationId`: `io.github.ilimon.nboard` (was `com.codepotro.borno.kiebord.plus`)
- Version: 1.0.0 (versionCode 1)

### Removed
- Dead JNI functions (`ping()`, `transliterateBorno()`, `getDictionaryMetadata()`)
- Duplicate imports in 3 files
- Origin Tech promo badge from README

### Security
- Clipboard history never stores OTPs, card numbers, or password-like tokens
- Signing key stored as GitHub Secret, never committed to repository

## [Upstream] — KieBoard+ 1.0.3

All changes from the upstream KieBoard+ fork (Aapan19/Kiebord) are
incorporated. See the upstream repository for the full upstream changelog.
