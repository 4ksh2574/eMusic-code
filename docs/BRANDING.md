# eMusic brand assets

- **In-app identity:** the rounded-square eMusic logo at `composeApp/src/commonMain/composeResources/drawable/emusic_app.png`.
- **Android launcher identity:** the same rounded-square artwork is copied to `androidApp/src/main/res/drawable/emusic_launcher_square.png` and used only by the adaptive launcher icon.
- Both Android adaptive launcher resources (`ic_launcher.xml` and `ic_launcher_round.xml`) use the square artwork with a solid white background and a 12dp inset to preserve the glass edges inside launcher masks.
- The original `androidApp/src/main/res/drawable/emusic_launcher.png` remains unchanged because the Android Automotive attribution metadata also references it.
- Android ships one fixed launcher icon; obsolete alternate icon choices and their assets are not included.
