# A_RIL Client ✦

A Minecraft **Fabric 1.21.11** client-side HUD mod source project, ready to upload to GitHub.

## Features
- Bento-grid dashboard (Right Shift)
- Glass-inspired translucent panels, layered shadows and pseudo-3D depth
- Spring-easing opening animation
- Live keystrokes (WASD, space, LMB, RMB)
- FPS counter and XYZ coordinates
- Draggable HUD editor (Right Ctrl)
- In-game toast notifications
- Toggle modules in dashboard

## Build
Requires **JDK 21**, **Gradle 9.x**, internet, Fabric Loader and Fabric API.

```bash
gradle build
```

Find compiled `.jar` under `build/libs/`. Install the jar and compatible Fabric API in Minecraft's `mods` folder.

**Note:** This ZIP contains the editable **source project**, not a precompiled `.jar`. It has not been compiled/tested in this environment. HUD layout and toggle choices currently reset after restarting the game. "Glassmorphism" is a translucent visual approximation, not real-time background blur. "3D" is a layered depth effect, not a 3D rendering engine.

## GitHub
Create a new repository, then upload the contents of this ZIP (not the ZIP itself if you want source browsing).

## License
MIT. See LICENSE.

## 1.21.11 compatibility
Dependencies and HUD registration were updated for 1.21.11. This migration is **not compile-verified**. The Minecraft 1.21.11 rendering pipeline changed significantly; further source adjustments may be needed before `gradle build` succeeds.
