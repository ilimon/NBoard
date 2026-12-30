#!/usr/bin/env bash
# Quality gate. Checks only lines added since BASE, so existing debt does not block work.
# Usage: scripts/verify.sh [--guard-only]   Exit: 0 pass, 1 fail, 2 some tests skipped
set -euo pipefail
cd "$(git rev-parse --show-toplevel)"
base=$(git merge-base "${BASE:-origin/main}" HEAD)
fail=0

added() { git diff -U0 "$base" -- "$@" | grep -E '^\+' | grep -vE '^\+\+\+ ' || true; }
deny() {
  local msg=$1 re=$2; shift 2
  # Matches are counted, not printed, so a leaked secret is never echoed into logs.
  local n; n=$(added "$@" | grep -cE -- "$re" || true)
  if [ "$n" -gt 0 ]; then echo "FAIL: $msg ($n line(s))"; fail=1; fi
}

if git ls-files | grep -qiE '\.(jks|keystore|p12|pfx|b64)$|(^|/)\.keys/|keystore\.properties$'; then
  echo "FAIL: signing material is tracked"; fail=1
fi
deny "possible secret" 'MIIR[A-Za-z0-9+/]{100,}|gh[pousr]_[A-Za-z0-9]{30,}|github_pat_[A-Za-z0-9_]{20,}|BEGIN [A-Z ]*PRIVATE KEY|(KEYSTORE_B64|KEYSTORE_PASSWORD|KEY_PASSWORD)[[:space:]]*[:=][[:space:]]*["'\'']?[A-Za-z0-9+/]{20,}' .
deny "telemetry dependency" '(firebase|crashlytics|sentry|amplitude|mixpanel|appcenter|analytics)' '*.kts' '*.toml'
deny "new Android permission" '<uses-permission' '*AndroidManifest.xml'

main=(':(glob)**/src/main/**/*.kt')
deny "new !! assertion" '!!' "${main[@]}"
deny "new debug logging" 'Log\.[vdi]\(|println\(' "${main[@]}"
deny "hardcoded UI text" 'Text\([[:space:]]*(text[[:space:]]*=[[:space:]]*)?"[A-Za-z]' "${main[@]}"
deny "hardcoded colour outside core/theme and studio palette" 'Color\(0x[0-9A-Fa-f]{6,8}\)' \
  ':(glob)**/src/main/**/*.kt' ':(exclude,glob)**/core/theme/**' ':(exclude,glob)**/ThemeDesignerPalette.kt'
deny "hardcoded UI text in ui/" '(text|contentDescription)[[:space:]]*=[[:space:]]*"[A-Za-z]' \
  ':(glob)**/src/main/**/ui/**/*.kt'

# Every app/IME string must have a Bengali entry (values-bn parity).
for f in app/src/main/res/values/strings.xml feature/ime/src/main/res/values/strings.xml; do
  [ -f "$f" ] || continue
  bn=$(echo "$f" | sed 's|/values/|/values-bn/|')
  if [ ! -f "$bn" ]; then echo "FAIL: $bn missing"; fail=1; continue; fi
  missing=$(comm -23 <(grep -oE 'name="[^"]+"' "$f" | sort -u) <(grep -oE 'name="[^"]+"' "$bn" | sort -u))
  [ -z "$missing" ] || { echo "FAIL: strings missing Bengali translation in $bn: $missing"; fail=1; }
done

# Theme assets must parse and the bundled-theme quality gate must exist.
if command -v python3 >/dev/null; then
  python3 - <<'PYEOF' || { echo "FAIL: theme assets do not parse"; fail=1; }
import json
from pathlib import Path
for f in ["core/theme/src/main/assets/themes/borno_themes.json",
          "core/theme/src/main/assets/themes/nboard_exclusive_themes.json",
          "core/theme/src/main/assets/themes/catalog.json"]:
    json.loads(Path(f).read_text())
print("theme assets: parse ok")
PYEOF
fi
[ -f core/theme/src/test/java/com/codepotro/borno/theme/BundledThemeQualityTest.kt ] || { echo "FAIL: BundledThemeQualityTest missing"; fail=1; }

git diff --check "$base" -- '*.kt' '*.rs' '*.kts' || { echo "FAIL: whitespace errors"; fail=1; }
untracked=$(git ls-files --others --exclude-standard)
[ -z "$untracked" ] || { echo "FAIL: untracked files are not checked; stage or remove them"; fail=1; }

[ "$fail" -eq 0 ] || exit 1
echo "guard: pass"
[ "${1:-}" != "--guard-only" ] || exit 0

skipped=0
if command -v cargo >/dev/null; then
  cargo test --manifest-path native/borno-engine/Cargo.toml
else
  echo "SKIPPED: Rust tests (no cargo)"; skipped=1
fi
if command -v java >/dev/null && [ -n "${ANDROID_HOME:-}" ]; then
  for edition in full lite; do ./gradlew "-Pedition=$edition" testDebugUnitTest; done
else
  echo "SKIPPED: Kotlin tests (need Java and ANDROID_HOME)"; skipped=1
fi
[ "$skipped" -eq 0 ] || exit 2
