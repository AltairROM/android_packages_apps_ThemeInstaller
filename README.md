Theme Installer
=========
The Altair ROM Theme Installer brings system styles together in one place, built with
Material 3 Expressive. It is a pared-down fork of the crDroid Android Theme Store.

Most styles come from the [Altair ROM Theme Repository][1], so new ones arrive without a system
update. Each can be installed right away, or downloaded first and installed later without a
connection.

Style pickers show what's applied, what's installed and what's available online, and an
installed style can be removed by touching and holding it.

Building
---------
Theme Installer is built as part of Altair ROM with `Android.bp`. It is a privileged system app
(`com.altair.themeinstaller`) and is opened from Altair Settings. It installs styles as runtime
resource overlays and needs Altair ROM's framework support to apply them.

License
---------
This work is licensed under the Apache 2.0 License.

[1]: https://github.com/AltairROM/android_altair_themes
