AURELIA — EMBEDDED PYTHON MIGRATION PACKAGE

WHAT THIS PACKAGE DOES
- Preserves the uploaded Kotlin/Compose UI and portrait resources.
- Adds a Gradle build alongside the original module.toml (kept as module.toml.original).
- Embeds the existing four-mode Python brain using Chaquopy.
- Starts the Python loopback API automatically when the Android app process opens.
- Stores the SQLite memory database under the app-private files directory.
- Keeps the existing Qwen OpenAI-compatible server endpoint at 127.0.0.1:8080.
- Uses the model identifier `default Light`, matching the working Pydroid configuration reported by the user.

IMPORTANT LIMITATIONS
- This is a migration source package, NOT a verified APK. No Android/Gradle build was run in this environment.
- Your uploaded project used CodeAssist module.toml. This package adds standard Gradle files because Chaquopy is a Gradle plugin. Open this as a Gradle Android project in an environment which supports Gradle sync and Chaquopy; CodeAssist may or may not support this migration.
- The embedded Python brain removes Pydroid from daily startup. It does NOT embed the Qwen GGUF inference runtime. Your separate LLM AI Server app must still load the GGUF model and expose port 8080. Android may stop that server if its app is killed; automatic Qwen-runner startup is a separate integration.
- Python starts in the app process and serves 127.0.0.1:8765. If Android kills AURELIA's process, the brain stops and restarts the next time AURELIA opens. This package does not claim an always-on background service.
- Only arm64-v8a is configured, matching the Motorola Edge 60 Fusion target.

INSTALL SAFELY
1. Keep your original project and installed APK. Do not delete them.
2. Extract this package to a NEW folder. Do not overwrite the working project.
3. Open the new folder as a Gradle Android project in a compatible IDE.
4. Allow Gradle sync to download the Android and Chaquopy plugins.
5. Build a debug APK. If sync/build fails, send the complete first error; do not replace your original app.
6. After installing, keep the LLM AI Server app running with the model loaded. Open AURELIA and test chat.

EDITING THE BRAIN
Python files are in app/src/main/python/aurelia_brain/. Edit personality.py, trinity.py,
model.py, memory.py or config.py, then rebuild the APK to package your changes.

PRIVACY
- The Python server binds only to 127.0.0.1.
- No online API key or cloud fallback is configured.
- Existing chat/memory DB is created in app-private storage; no old Pydroid DB is automatically migrated.
- The original uploaded project is not modified by this package.
