# Contributing to NBoard Plus

Thank you for your interest in contributing to **NBoard Plus** — a Bangla-first,
privacy-respecting Android keyboard. This is a community fork of
[KieBoard+](https://github.com/Aapan19/Kiebord) by Aapan19, itself a fork of
[Kiebord](https://github.com/JayedAhsan/Kiebord) by Jayed Ahsan Saad (Codepotro).

## 1. License & contributions

- NBoard Plus is free and open source under **GPL-3.0** (`LICENSE`).
- **No CLA is required.** By submitting a pull request, you agree that your
  contribution is licensed under GPL-3.0.
- The upstream Codepotro CLA workflow is disabled
  (`.github/workflows/cla.yml.disabled`) and does not apply to this fork.
  See [FORK.md](FORK.md) for the fork's history and policies.

## 2. Code guidelines

- Contributions must be your original work. Do not submit decompiled or
  reverse-engineered code from third-party applications.
- If you reuse permissively licensed open-source code (MIT / Apache-2.0 / BSD),
  disclose it in the PR description, keep the original copyright notices, and
  include the license text.
- **Privacy rules (hard requirements):**
  - No telemetry or analytics of any kind.
  - No network calls without explicit user opt-in.
  - Never log clipboard contents, keystrokes, or user text.

## 3. Development setup

- **JDK 17**, Android SDK (compileSdk 36), Android Studio
- NDK 26.2.11394342 only if you rebuild the Rust engine for Android

## 4. Build & test

```bash
# Kotlin unit tests (both editions)
./gradlew -Pedition=full testDebugUnitTest
./gradlew -Pedition=lite testDebugUnitTest

# Rust engine tests
cargo test --manifest-path native/borno-engine/Cargo.toml

# Fast quality guard (no Android SDK needed)
scripts/verify.sh --guard-only
```

## 5. Pull requests

- Work on a `vibe/<short-slug>` branch from `main`; one logical change per commit.
- Keep diffs minimal and match the surrounding style.
- Tests: JUnit 4 for Kotlin, `#[cfg(test)]` for Rust.
- New UI text needs entries in **both** `values/strings.xml` and
  `values-bn/strings.xml` (Bangla).
- CI runs Kotlin tests (full + lite), Rust tests, and the guard — all must pass.
- Maintainers squash-merge after review and green CI.
