#!/usr/bin/env python3
"""Unit tests for scripts/make_release_notes.py. Run: python3 -m unittest discover -s scripts/tests"""
import importlib.util
import unittest
from pathlib import Path

MODULE_PATH = Path(__file__).resolve().parent.parent / "make_release_notes.py"
SPEC = importlib.util.spec_from_file_location("make_release_notes", MODULE_PATH)
mrn = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(mrn)

CHANGELOG = """# Changelog

## [Unreleased]

### Added
- Not yet released

## [2.0.0] — 2026-12-30

### Added
- Signature themes

### Fixed
- Orbit popup label contrast

## [1.5.0] — 2026-12-26

### Added
- Signed release APKs
"""

TEMPLATE = "# NBoard Plus {{VERSION}}\n\n## What's new\n\n{{CHANGELOG}}\n"


class ExtractSectionTest(unittest.TestCase):
    def test_extracts_version_section_without_heading(self):
        section = mrn.extract_section(CHANGELOG, "2.0.0")
        self.assertIn("Signature themes", section)
        self.assertIn("Orbit popup label contrast", section)
        self.assertNotIn("Signed release APKs", section)
        self.assertNotIn("## [2.0.0]", section)
        self.assertNotIn("Not yet released", section)

    def test_missing_version_fails(self):
        with self.assertRaises(SystemExit):
            mrn.extract_section(CHANGELOG, "9.9.9")


class RenderTest(unittest.TestCase):
    def test_replaces_all_placeholders(self):
        body = mrn.render(TEMPLATE, CHANGELOG, "2.0.0")
        self.assertIn("# NBoard Plus 2.0.0", body)
        self.assertIn("### Added", body)
        self.assertNotIn("{{VERSION}}", body)
        self.assertNotIn("{{CHANGELOG}}", body)


if __name__ == "__main__":
    unittest.main()
