/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-FileCopyrightText: Altair ROM Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.altair.themeinstaller

import android.os.Bundle

import androidx.compose.runtime.Composable

import com.altair.themeinstaller.ui.settingsComposeView
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarBaseActivity
import com.android.settingslib.spa.framework.theme.SettingsTheme

abstract class ThemeInstallerActivity : CollapsingToolbarBaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(
            settingsComposeView(this).apply {
                setContent { SettingsTheme { Screen() } }
            }
        )
    }

    @Composable
    protected abstract fun Screen()
}
