# shed-clockin-kiosk — kiosk mode for workers

A full-screen kiosk for the packing shed that resets itself after every worker and has an operator fallback.

Still being filled in. The roadmap below is what I intend to do next.

## Recipes

### 1. Run it

- **SDK:** `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- **Build:** Sync Gradle in Android Studio (JDK 17).
- **Device:** Plug in an arm64 phone and run the `app` configuration.
- **Try it:** Tap the screen to start a check. Long-press anywhere to open the operator PIN prompt.

### 2. Change the threshold

Edit `Policy.kt`. The match limit is 0.78 and liveness is 0.50. Move them in small steps and re-test with the same photos each time.

### 3. Adapt it to your own worker flow

Records seasonal workers at a packing shed so payroll matches who actually turned up. Change the strings and the decision callback; the engine calls stay the same. Connectivity is poor and the handset is shared. Everything here is built to work offline.

### 4. Hook it up to something

The decision comes back as plain Kotlin, so wiring it to a door, a server or another screen is a few lines. For a complete verification service with documents, see https://github.com/faceonlive/idv-agent.

## Credit

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
