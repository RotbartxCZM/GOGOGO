<p align="center">
<img src="./docs/images/LOGO.png" height="80"/>
</p>

# Yingsuo-Mod

Customized build of [ZCShou/GoGoGo](https://github.com/ZCShou/GoGoGo) **v1.12.3** (source tag `ReleaseV1.12.3`), licensed under GPL-3.0.

Repository: <https://github.com/RotbartxCZM/GOGOGO>

## Changes from upstream

- Package renamed to `com.rotbartxczm.gogogo` (applicationId, namespace and Java package).
- Removed the author's hardcoded Baidu Map API key / safecode and keystore. The app now asks for your own Baidu Map Android SDK AK at first launch and in Settings; the SDK is initialized only after privacy consent and a key is available.
- Removed the in-app update check/download, author/contact links and the dead offline registration dialog.
- History is stored locally only (no Baidu Web reverse-geocoding call).
- Reduced unnecessary permissions; removed markwon (kept okhttp because Baidu Location SDK uses it internally).
- Fixed coordinate input order, lifecycle null-pointer guards, and empty-intent crash in the location service; the mock location service keeps running after the UI exits.
- Build config: `compileSdk 34`, `buildToolsVersion 35.0.0`; signing and optional default AK come from the local `local.properties` (not committed).

All original map picking, search, history, floating joystick and mock-location features are retained.

For setup, building and AK instructions, see the Chinese [README.md](./README.md).

## License

GPL-3.0-only. Original project © ZCShou.
