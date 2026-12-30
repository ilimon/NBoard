#!/usr/bin/env python3
"""Compose the GitHub release body for a tag.

Reads .github/RELEASE_TEMPLATE.md and injects the tag's section from
CHANGELOG.md. Usage: make_release_notes.py <tag>  (writes to stdout)
"""
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def extract_section(changelog: str, version: str) -> str:
    """Return the body of the '## [version]' changelog section, without its heading."""
    pattern = re.compile(
        r"^## \[" + re.escape(version) + r"\][^\n]*\n(.*?)(?=^## \[|\Z)",
        re.MULTILINE | re.DOTALL,
    )
    match = pattern.search(changelog)
    if not match:
        raise SystemExit(f"CHANGELOG.md has no section for [{version}]")
    return match.group(1).strip()


def render(template: str, changelog: str, version: str) -> str:
    body = template.replace("{{VERSION}}", version)
    body = body.replace("{{CHANGELOG}}", extract_section(changelog, version))
    return body


def main() -> None:
    if len(sys.argv) != 2:
        raise SystemExit("usage: make_release_notes.py <tag>")
    tag = sys.argv[1]
    version = tag[1:] if tag.startswith("v") else tag
    template = (ROOT / ".github" / "RELEASE_TEMPLATE.md").read_text(encoding="utf-8")
    changelog = (ROOT / "CHANGELOG.md").read_text(encoding="utf-8")
    sys.stdout.write(render(template, changelog, version))


if __name__ == "__main__":
    main()
