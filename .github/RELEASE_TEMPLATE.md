# NBoard Plus {{VERSION}}

Bangla-first, privacy-respecting keyboard. No telemetry, no ads, and no network
calls without your explicit opt-in.

## What's new

{{CHANGELOG}}

## Downloads

| File | Edition | ABI | Best for |
| --- | --- | --- | --- |
| `NBoard-Plus-v{{VERSION}}-full-arm64-v8a.apk` | Full | arm64-v8a | Modern 64-bit devices, on-device translation |
| `NBoard-Plus-v{{VERSION}}-full-armeabi-v7a.apk` | Full | armeabi-v7a | Older 32-bit devices, on-device translation |
| `NBoard-Plus-v{{VERSION}}-lite-arm64-v8a.apk` | Lite | arm64-v8a | Smallest install, online translation only |
| `NBoard-Plus-v{{VERSION}}-lite-armeabi-v7a.apk` | Lite | armeabi-v7a | Smallest install, older 32-bit devices |

File sizes are listed with each asset on the release page. Pick **arm64-v8a**
unless your device is older 32-bit hardware. Pick **Lite** for the smallest
APK; pick **Full** for on-device translation engines.

## Upgrade notes

- Package: `io.github.ilimon.nboard` — installs alongside upstream Kiebord /
  KieBoard+.
- Upgrading: install over the existing app; your settings persist.
- Fresh install: download, allow "install unknown apps", install, then enable
  NBoard Plus in Android keyboard settings and select it.
- The debug APK uses `io.github.ilimon.nboard.debug` and can be installed
  alongside a release build.

## Verify the signature

Every APK is signed with the NBoard Plus release key (alias `nboard`, v1 + v2
signatures). Verify with:

```
apksigner verify --print-certs <apk-file>
```

Expected output contains:

```
Signer #1 certificate DN: CN=NBoard Plus
SHA-256 digest: 943183761fa70df79c6700a8626af7622c20637ce0926fc4fa61b7cc26cd4cbe
```

If the fingerprint does not match, do not install — report it at
https://github.com/ilimon/NBoard/issues.

## Known issues / limitations

- Lite APK is ~11 MB; resource shrinking is planned for a future release.
- The landing page is English-only for now; a Bangla version is planned.
- Real device screenshots for the landing page are pending.

## Privacy and open source

- No telemetry, no analytics, no ads.
- Clipboard history stays on-device; OTPs and card numbers are never stored.
- GPL-3.0 open source: https://github.com/ilimon/NBoard
- Fork of KieBoard+ (Aapan19/Kiebord, originally JayedAhsan/Kiebord).
  See `FORK.md` in the repository for the full attribution chain.

## Issues

CI verifies tests and APK signatures before every release. If something is
broken on your device, please [open an issue](https://github.com/ilimon/NBoard/issues)
with your Android version and the APK edition you installed.

Enjoying NBoard Plus? ⭐ [Star on GitHub](https://github.com/ilimon/NBoard)
