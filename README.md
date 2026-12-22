# AutopotsV17 KeyGenerator Android (Kotlin, minSdk 24)

Exact 1-to-1 Android port of the Windows AutoHotkey **AutopotsV17 KeyGenerator** script. Generates `APU17-XXXX-XXXX` license keys from any client Hardware ID (HWID), copies the result to the clipboard automatically, and shows the matching Input Error and Key Generated dialogs.

## How to Build & Install on Your Phone (No Android Studio Needed)

1. Create a **new** repository on **GitHub** (public or private).
2. Extract **`AutopotsV17-KeyGenerator-Android.zip`**, open the extracted folder, and make sure hidden files are visible so the **`.github`** folder is included (Windows: View → Show → Hidden items; Mac: `Cmd + Shift + .`).
3. Upload **all files and folders** inside that folder into the GitHub repository root (`.github/`, `app/`, `build.gradle.kts`, `gradle.properties`, `settings.gradle.kts`, `README.md`).
4. On GitHub, open the **Actions** tab and wait ~1–2 minutes for **Build AutopotsV17 KeyGenerator APK** to finish with a green check mark.
5. Click the finished workflow run, scroll down to **Artifacts**, download **`AutopotsV17-KeyGenerator-APK`**, extract **`AutopotsV17-KeyGenerator.apk`**, and tap it on your Android phone to install.

## Exact Script Parity

- **Salt**: `LEMON_APU_V17_2026`
- **Input Validation**: Checks empty string before trimming and shows `Input Error` / `Please paste a valid HWID!`
- **Trimming**: Strips leading and trailing spaces and tabs (`' '`, `'\t'`), matching AHK `Trim(ClientHWID)`
- **Hash**: 64-bit `Long` rolling hash `hashVal = (hashVal * 31L + codePoint) % 4294967295L`
- **Format**: `String.format(Locale.US, "%08X", hashVal)` split into `APU17-XXXX-XXXX`
- **Clipboard & Dialog**: Automatically copies the generated key to the Android clipboard and displays `Key Generated` / `License Key generated and copied to clipboard!\n\nKey: APU17-XXXX-XXXX`

## Permissions

None. Works 100% offline with zero network, storage, or accessibility permissions required.
