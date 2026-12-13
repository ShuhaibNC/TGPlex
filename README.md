# TGPlex

A simple, fast, phone-only Telegram video player for Android. Sign in with your
own Telegram account, pick a chat, and play its videos while they are still
downloading. No messages, no server, no account except yours.

TGPlex is a lean fork of [TMPlayer](https://github.com/dracu-lah/TMPlayer) by
dracu-lah, reworked for one job on one device: watching the videos already in
your Telegram chats on an Android phone.

## What it keeps

- Telegram login by QR code or phone number, with two-step verification
- Your chats and channels, showing only playable videos (including `.mkv`
  files sent as documents)
- Streaming playback that starts before the download finishes, with seeking
  that re-aims the download
- Continue watching and resume positions, favourites, search
- Player controls: seek, double-tap skip, playback speed, audio and subtitle
  track switching, next/previous episode, picture-in-picture
- Downloads with pause and cancel, plus a self-clearing one-video cache
- One minimalist theme: pure AMOLED black, flat surfaces, small corners,
  short motion, Material You accent on
  Android 12 and later

## What was dropped

TMPlayer also runs on Android TV, Windows, macOS, Linux, iOS and the web.
TGPlex is Android phones only (arm64, Android 8 and later), and the extras went
with the other platforms: no Chromecast/DLNA casting, no libVLC engine, no
in-app updater, no supporter purchases or donation links, no online poster,
metadata or subtitle fetching, no voice search, no home-screen widget, and no
crash-report or log-upload endpoints baked into the build.

## Build it yourself

You need JDK 21, the Android SDK (platform 37), and your own free Telegram API
credentials from [my.telegram.org](https://my.telegram.org) in
`local.properties` at the repository root:

```
sdk.dir=/path/to/Android/Sdk
TG_API_ID=1234567
TG_API_HASH=your_api_hash
```

Without credentials the app still builds, but Telegram login will not work.
In CI, set `TG_API_ID` and `TG_API_HASH` as repository secrets instead; the
workflow writes them into `local.properties` without echoing them.

```
./gradlew :app:assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/`. Debug builds are signed
with the fixed public debug keystore at `app/debug.keystore`, so every CI build
shares one certificate and updates install over previous versions. It is a
debug key only — a release build must use a separate private key.

The CI debug variant is R8-minified, resource-shrunk and non-debuggable (same
ProGuard files as release), so the test build ships release-style shrinking
while keeping the fixed debug certificate. A private release keystore remains
the route for any public release.

## Legal

Unofficial client. Not affiliated with, endorsed by, or connected to
Telegram FZ-LLC. It uses the official Telegram API through TDLib with your own
Telegram account. TGPlex does not provide media, recommend channels, or bypass
access controls; use it only with content you own or are authorized to access.

## License

GNU GPL-3.0-or-later, the same license as upstream TMPlayer, with the
additional OpenSSL permission in `LICENSE-OPENSSL-EXCEPTION.md`. Copyright
notices are kept in `COPYRIGHT` and bundled library notices in
`THIRD_PARTY_NOTICES.md`.
