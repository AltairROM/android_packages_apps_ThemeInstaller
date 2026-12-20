/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-FileCopyrightText: Altair ROM Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.altair.themeinstaller.signal

import android.app.Application

import com.altair.themeinstaller.R
import com.altair.themeinstaller.overlay.DrawablePreview
import com.altair.themeinstaller.overlay.OverlayPart
import com.altair.themeinstaller.overlay.OverlayStyle
import com.altair.themeinstaller.overlay.OverlayStyleActivity
import com.altair.themeinstaller.overlay.OverlayStyleViewModel

private val STYLE = OverlayStyle(
    id = "signal",
    catalog = "signalicons",
    parts = listOf(OverlayPart("android.theme.customization.signal_icon", "android")),
    preview = DrawablePreview((0..4).map { "ic_signal_cellular_${it}_4_bar" }),
    themeEngine = true,
    currentLabel = R.string.themeinstaller_signal_current,
    footer = R.string.themeinstaller_signal_footer,
)

class SignalIconsActivity : OverlayStyleActivity() {
    override val viewModelClass = SignalIconsViewModel::class.java
}

class SignalIconsViewModel(application: Application) : OverlayStyleViewModel(application, STYLE)
