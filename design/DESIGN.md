# NBoard Plus design system: "Kagoj"

`tokens.json` is the only source of values. Run `python3 design/build.py` after
editing it; never edit generated files. It writes
`core/theme/.../DesignTokens.kt` (brand colours consumed by `BrandColors`). `--check` verifies contrast and stale
output; CI runs it in `guard.yml`.

## Scope
App settings UI, onboarding, keyboard chrome defaults, README and store art. The landing page (`docs/`) follows its own design in `docs/styles/` and `docs/scripts/`. User-selectable keyboard themes keep their own palettes; their names, previews and containers follow this system. SVG brand art uses the `brand` colours only.

## Principles
- Paper and ink: calm surfaces, hairline borders, no decorative gradients or glow.
- Bangla is first-class: test matras and conjuncts at every type size.
- One primary action per view.

## Colour
- `accent`: primary actions, selection, links. It is coral adjusted for contrast; raw `brand.coral` is for the logo and decoration only.
- `success`, `warning`, `danger`: state only, always with an icon or text.
- `outline` for control borders; `border` for decorative dividers.

## Type, space, shape
- Inter with Noto Sans Bengali. Only the six type roles.
- Only the spacing and radius steps. `lg` cards, `md` controls, `sm` keys, `pill` buttons.

## Components
| Component | Rules | States |
|---|---|---|
| Button | pill, min `size.touch`, `label` type; primary filled, secondary outlined | default, pressed, focus, disabled |
| Row | icon, title, optional current value; same icon style everywhere | pressed, focus, disabled |
| Card group | `surface`, `border`, `lg` radius | |
| Top bar | brand lockup on root, back and title elsewhere | expanded, collapsed |
| Switch, chip | `accent` when selected, never colour alone | on, off, disabled |
| Theme card | real preview, visible name, check mark | selected, pressed |
| Footer | mark, version, credit, tagline; no emoji | |

## Accessibility and motion
WCAG AA, visible focus, TalkBack labels, font scale to 200%, reduced motion. Motion uses the three durations only.

## Writing
Plain, specific, sentence case. Claim only what the code does.
