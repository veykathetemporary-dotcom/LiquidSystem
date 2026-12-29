# Compatibility

| Environment | Status | Notes |
|---|---|---|
| Galaxy S25 / Android 17 / One UI 9 | Primary runtime target; not device-tested | App currently compiles against stable SDK 36 because SDK 37 is not published in the runner's stable package channel |
| Android 15+ Samsung devices | Planned | Requires per-One-UI investigation |
| Android 10–14 | Build minimum only; not validated | No feature compatibility claim |

## Framework

- Modern libxposed API 102.
- Requires a compatible LSPosed v2.x framework that supports API 102.
- The module scope currently includes System UI only.
- Root manager and Zygisk setup must be maintained by the device owner.

## Unknowns

Samsung-specific hook targets, method signatures, process lifecycle, notification presentation internals, and One UI 9 implementation details remain to be verified on the target firmware.
