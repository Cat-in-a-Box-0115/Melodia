# Melodia port (hideable panels · Windows in-place port upgrades · multi-platform CI)

This fork builds on [ShuiGongYU/Melodia](https://github.com/ShuiGongYU/Melodia) (`main`), adding:

- **Hideable side panels:** the fold buttons hide the library and Now Playing completely. An edge tab appears when the pointer nears the window edge.
- **Windows in-place port upgrades:** `setup.exe` tracks the full port display version (`version+ahead-sha`), so newer port builds on the same upstream tag upgrade cleanly instead of reporting "already installed".
- **Signed Android port APK:** installs alongside the official app under `com.lin0721.linmusic.port` and resolves `port-v*` tags for update checks.

Upstream now ships official macOS support, English UI, and borderless Windows fullscreen directly, so those are inherited from `upstream/main`.

## Downloads

See [Releases](../../releases). A workflow runs weekly (and on pushes to `feat/macos-desktop`). It merges the latest upstream `main` in CI, builds Android, macOS (arm64 DMG), and Windows (installer + zip), and publishes a release when anything changed or an asset is missing. If upstream changes conflict with the port, it opens an issue for a manual merge.

## How it stays merge-friendly

- Port UI lives in `desktopApp/src/main/kotlin/com/lin0721/linmusic/desktop/ui/shell/SidePanes.kt` with minimal hooks in upstream shell files.
- CI merges `upstream/main` rather than rebasing so conflict resolutions stay recorded in history.

## Building locally (macOS)

```bash
JAVA_HOME=$(brew --prefix openjdk@21)/libexec/openjdk.jdk/Contents/Home \
  ./gradlew :desktopApp:createReleaseDistributable --configure-on-demand
```
