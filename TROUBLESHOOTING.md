# Troubleshooting

## Module does not appear in LSPosed

- Confirm the APK installed successfully.
- Confirm the installed framework supports modern libxposed API 102.
- Reopen LSPosed Manager and refresh its module list.
- Check the module metadata packaged in the APK.

## Module appears inactive

- Enable Liquid System for System UI (`com.android.systemui`) in LSPosed.
- Perform a soft reboot.
- Check LSPosed logs for the `LiquidSystem` tag.
- The dashboard deliberately says NOT VERIFIED until a reliable status bridge is implemented.

## Root shows NOT GRANTED

- Confirm a root manager is installed and functioning.
- Approve the harmless root availability prompt if shown.
- The current build executes only `su -c id`; it does not modify the device.

## Recovery

If System UI becomes unstable, disable Liquid System in LSPosed and perform a soft reboot. The 1.0.0 module registers no behavior-changing hooks.
