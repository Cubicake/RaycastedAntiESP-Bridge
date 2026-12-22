# RaycastedAntiESP-Bridge

Build with Java 21. Clone with `--recurse-submodules` or run `git submodule update --init --recursive` in Bridge to restore the versions recorded in Git.

```powershell
.\gradlew.bat shadowJar
```

## Updating RaycastedAntiESP

In IntelliJ, open the Bridge Gradle tool window and run **Tasks → bridge → updateRaycastedAntiESP**.
The command-line equivalent is `.\gradlew.bat updateRaycastedAntiESP`. Run it separately from the build.

This advances the submodule inside Bridge to the latest published `main` and checks out the nested dependencies pinned by that revision.
Reload the Gradle project, verify the build, then commit the changed `RaycastedAntiESP` reference in Bridge to share the update.
Ordinary builds never advance the pin.

## Local development

To compile against a sibling checkout, create an ignored `local.properties` in Bridge containing the following line.

```properties
raycastedAntiEspDir=../RaycastedAntiESP
```

Gradle includes uncommitted edits from that checkout. The update task always targets the submodule inside Bridge.
To verify the pinned source even with an override, run `.\gradlew.bat -PraycastedAntiEspDir=RaycastedAntiESP shadowJar`.

Install the Bridge jar from `build/libs` alongside the matching RaycastedAntiESP snapshot and PacketEvents.
RaycastedAntiESP and the optional plugin APIs are compile-only dependencies.
Bridge compiles against Paper 1.21.4 with Canvas 1.21.11 on the compile classpath.
Canvas tracking activates only when all three post events are available. Paper, CoordinateOffset and Fancy integrations work independently of Canvas.

FancyNpcs and FancyHolograms work independently. Bridge exempts their NPCs and holograms from entity filtering.

## Player locations

Leave `location-source.key` set to `auto` in RaycastedAntiESP to use the first available option below.
To force a source, use its full key and restart the server. An unavailable explicit key prevents RaycastedAntiESP from starting.

| Key | Behaviour |
| --- | --- |
| `games.cubi.raycastedantiesp.bridge.Bridge:coordinate-offset` | Applies CoordinateOffset to Paper samples and includes Canvas events when available. Compiled against API 6.1.7. |
| `games.cubi.raycastedantiesp.bridge.Bridge:canvas-api` | Adds Canvas post-teleport, post-portal and post-respawn updates to Paper tracking. |
| `games.cubi.raycastedantiesp.paper.RaycastedAntiESP:paper-api` | Uses the built-in Paper source. |
