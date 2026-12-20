/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-FileCopyrightText: Altair ROM Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.altair.themeinstaller.wifi

import android.app.Application

import com.altair.themeinstaller.R
import com.altair.themeinstaller.overlay.DrawablePreview
import com.altair.themeinstaller.overlay.OverlayPart
import com.altair.themeinstaller.overlay.OverlayStyle
import com.altair.themeinstaller.overlay.OverlayStyleActivity
import com.altair.themeinstaller.overlay.OverlayStyleViewModel

private val STYLE = OverlayStyle(
    id = "wifi",
    catalog = "wifiicons",
    parts = listOf(OverlayPart("android.theme.customization.wifi_icon", "android")),
    preview = DrawablePreview((0..4).map { "ic_wifi_signal_$it" }),
    themeEngine = true,
    currentLabel = R.string.themeinstaller_wifi_current,
    footer = R.string.themeinstaller_wifi_footer,
)

class WifiIconsActivity : OverlayStyleActivity() {
    override val viewModelClass = WifiIconsViewModel::class.java
}

class WifiIconsViewModel(application: Application) : OverlayStyleViewModel(application, STYLE)
