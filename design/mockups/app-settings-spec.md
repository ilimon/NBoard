# App settings UI — redesign spec (for approval)

Mockup companion to `landing.html`. Values come from `design/tokens.json` (Kagoj);
components follow `design/DESIGN.md`. No app code changes until approved.

## Design tokens in use
- Colour: `canvas`/`surface`/`surfaceAlt`, `text`/`textMuted`, `accent` for actions and
  selection only, `outline` for control borders, `border` for dividers, `success`/`warning`/`danger`
  for state with an icon or text.
- Space steps only: 4/8/12/16/24/32/48dp. Radius: `sm` 8, `md` 12, `lg` 20, `pill`.
- Type roles only: display 32/700, title 22/600, heading 18/600, body 16/400, label 14/600, caption 12/400.
- Motion durations only: press 120ms, transition 200ms, reveal 300ms. Honour reduced motion.

## 1. Header (top bar)
- Root screen: brand lockup — real `mark.svg` in a rounded `md` chip + "NBoard Plus" wordmark
  (title role) with a one-line tagline (caption role, `textMuted`).
- Sub-screens: circular back button (pill, `surfaceAlt`) + screen title (title role) + optional
  one-line subtitle (caption, `textMuted`).
- Collapses smoothly on scroll: expanded shows lockup + tagline; collapsed keeps only the title
  (transition 200ms). Content scrolls *under* a solid `canvas` top bar — never hard-clipped;
  the list gets top padding equal to the collapsed bar height so nothing hides beneath it.
- TalkBack: back button labelled "Back"; lockup labelled "NBoard Plus home".

## 2. Keyboard status card (root screen, above the groups)
- One compact card (`surface`, `border`, `lg` radius) showing current IME state:
  - Enabled + selected: success icon + "Keyboard enabled" (label role) and one primary action.
  - Disabled or not selected: warning icon + clear state text and one primary action
    ("Enable in Settings" / "Switch input method").
- Exactly one primary action per state (pill, filled `accent`, min 48dp touch).
- TalkBack: state announced as text, not colour alone.

## 3. Sections and rows
- Each `SettingsGroup` gets a short group label (`SettingsCategoryHeader`, label role, `accent`)
  and a one-line summary showing the current value, e.g. under Appearance & Themes:
  "Theme: Paper · Layout: Swadhin" (caption, `textMuted`).
- Rows stay on the unified `SettingsItemContent`: icon 40dp chip with 24dp icon, title label
  role, optional subtitle caption, chevron `textMuted`. Press state: `surfaceAlt` background,
  transition 120ms. Disabled rows dim to 50% and ignore clicks.
- Dividers align with title text (16dp when no icon, 72dp with icon).

## 4. Themes (Appearance & Themes)
- Theme cards show a **real keyboard preview**: 3 rows of keys with legends where the theme
  defines them, key borders and shadows from the theme spec — the preview matches the real theme.
- Visible theme name under each preview (label role). Selected card: `accent` border +
  check mark at top-end (never colour alone).
- Tapping a card opens a **live preview** bottom sheet with the full keyboard rendered in that
  theme and Apply/Cancel actions.
- "Create theme" card matches the other cards' metrics and carries a visible "Create theme"
  label (not just a bare plus icon).

## 5. About page
- Header: logo (mark in `lg` chip), app name (title), version + edition (caption).
- Groups with labels: **About** (version, edition, update check with current state text),
  **Source & licence** (source repo, GPL-3.0 licence, open-source notices),
  **Credits** (maintainer ilimon, fork contributors JayedAhsan and Aapan19),
  **Privacy & security** (no-telemetry statement, signing certificate SHA-256 fingerprint,
  copyable).
- Every row uses the same row component as the rest of the app (icon, title, subtitle, chevron);
  no one-off cards or floating buttons.

## 6. Footer
- Centred: small mark (28dp), "NBoard Plus" (label), version (caption), "Crafted by ilimon"
  (caption, `textMuted`), tagline "Bangla-first · Open source · No telemetry" (caption).
- **No heart/emoji** (per DESIGN.md). Shown at the bottom of settings root and About.

## Quality bar
- WCAG AA contrast on every text/background pair (enforced by `design/build.py --check` for tokens).
- All touch targets ≥ 48dp. Visible focus states. TalkBack labels on all interactive elements.
- Supports font scale to 200% (no fixed heights on text containers).
- Reduced motion: transitions collapse to instant when the system reduces motion.
- New UI text goes in `strings.xml` (app or feature/ime).
- Only claim features the code supports.
