/*
 * SPDX-FileCopyrightText: crDroid Android Project
 * SPDX-FileCopyrightText: Altair ROM Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.altair.themeinstaller.util

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.widget.Toast

import com.altair.themeinstaller.R
import com.android.internal.util.custom.Utils

object SystemUtils {
    fun restartSystemUI(context: Context) {
        Toast.makeText(context, R.string.generic_systemui_restarting, Toast.LENGTH_LONG).show()
        Handler(Looper.getMainLooper()).postDelayed({ Utils.restartSystemUI() }, 2000)
    }
}
