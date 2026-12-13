# Android builds

The web app lives in `www/`. Deploy only the contents of that folder to your web host. Keep the version in `www/index.html` and `package.json` in sync when updating the web release. Android builds inject the selected version into their own copy.

## Preview

A push to main or a manual run with **Publish** unchecked builds **Vydin-preview**. Download the artifact from Actions and unzip it. The preview uses `com.vydin.app.preview` and a temporary debug key. A later preview may need a reinstall. Use test data and export anything you want to keep.

## Signing

Create the release key once on a trusted computer with a JDK installed. Skip this step if you already have a release key. Run outside the repository.

```sh
keytool -genkeypair -keystore vydin.p12 -storetype PKCS12 -alias vydin -keyalg RSA -keysize 3072 -validity 12000 -dname "CN=Vydin"
keytool -list -v -keystore vydin.p12 -alias vydin
```

Keep encrypted backups of this file and its password. In [Actions secrets](https://github.com/Vydin-Group/Vydin/settings/secrets/actions), add the following repository secrets. Never put these values in a commit or issue.

| Secret | Value |
| --- | --- |
| VYDIN_KEYSTORE_B64 | Base64 of the entire binary key file |
| VYDIN_KEYSTORE_PASSWORD | Store password |
| VYDIN_KEY_PASSWORD | Only needed if different from the store password |
| VYDIN_CERT_SHA256 | Required SHA-256 fingerprint of the signing certificate |

Use a PKCS12 file with one private key. The signing tool selects it automatically and checks the certificate fingerprint before publication. The workflow ignores any existing `VYDIN_KEY_ALIAS` secret.

On Windows, copy the encoded file locally in PowerShell with the following command. Clear your clipboard after saving the secret.

```powershell
[Convert]::ToBase64String([IO.File]::ReadAllBytes((Resolve-Path ./vydin.p12).Path)) | Set-Clipboard
```

## Release

From **Actions → Vydin Android → Run workflow**, select main, specify a new version and check **Publish**. A push to main with the exact commit message `Release vX.Y.Z` matching the package version also signs and publishes. Alternatively, push a new tag such as `v1.0.0`. Running on a version tag always publishes. Use increasing versions with minor and patch fields below 100. Version 1.0.0 maps to Android versionCode 10000.

The signing job runs separately from Gradle. A successful release includes a signed APK and a SHA-256 checksum. Test installation and an in-place upgrade with the same signing key before announcing the release.
