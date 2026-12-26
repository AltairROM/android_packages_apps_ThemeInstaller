/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-FileCopyrightText: Altair ROM Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.altair.themeinstaller.navbar

import android.app.Application

import com.altair.themeinstaller.R
import com.altair.themeinstaller.overlay.DrawablePreview
import com.altair.themeinstaller.overlay.OverlayPart
import com.altair.themeinstaller.overlay.OverlayStyle
import com.altair.themeinstaller.overlay.OverlayStyleActivity
import com.altair.themeinstaller.overlay.OverlayStyleViewModel

private val STYLE = OverlayStyle(
    id = "navbar",
    catalog = "navbarstyles",
    parts = listOf(OverlayPart("android.theme.customization.navbar", "com.android.launcher3")),
    preview = DrawablePreview(listof("ic_sysbar_back", "ic_sysbarHome", "ic_sysbar_recent")),
    themeEngine = true,
    currentLabel = R.string.themeinstaller_navbar_current,
    footer = R.string.themeinstaller_navbar_footer,
)

class NavbarStylesActivity : OverlayStyleActivity() {
    override val viewModelClass = NavbarStylesViewModel::class.java
}

class NavbarStylesViewModel(application: Application) : OverlayStyleViewModel(application, STYLE)
