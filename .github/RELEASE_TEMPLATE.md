# NBoard Plus {{VERSION}}

Bangla-first, privacy-respecting keyboard. No telemetry, no ads, and no network
calls without your explicit opt-in.

## What's new

{{CHANGELOG}}

## Install

Choose the edition and ABI that match your device:

| Edition | Best for |
| --- | --- |
| **Full** | Everything, including on-device translation (ML Kit + Bergamot) |
| **Lite** | Smaller install, no on-device translation |

| ABI | Devices |
| --- | --- |
| **arm64-v8a** | Most modern devices (recommended) |
| **armeabi-v7a** | Older 32-bit devices |

Not sure? Install **Full + arm64-v8a**. If Android reports the APK as
incompatible, try **Lite + armeabi-v7a**.

The debug APK uses the package name `io.github.ilimon.nboard.debug`, so it can
be installed alongside a release build.

## Verify the signature

Every APK is signed with the NBoard Plus release key. Verify with:

```
apksigner verify --print-certs <apk-file>
```

Expected certificate SHA-256:

```
94:31:83:76:1F:A7:0D:F7:9C:67:00:A8:62:6A:F7:62:2C:20:63:7C:E0:92:6F:C4:FA:61:B7:CC:26:CD:4C:BE
```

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
