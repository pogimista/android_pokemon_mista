package com.mista.template.project.base

import android.app.Application
import com.mista.template.project.session.CacheSession
import com.mista.template.project.session.TransientSession
import com.squareup.moshi.Moshi

data class BaseViewModelDeps(
    val application: Application,
    val cacheSession: CacheSession,
    val transientSession: TransientSession,
    val moshi: Moshi,
    val screenResultBus: ScreenResultBus,
)
