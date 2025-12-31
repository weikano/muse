package com.wkswind.muse

import android.app.Application

/**
 * 自定义Application类，用于提供全局上下文
 */
class MuseApplication : Application() {
    companion object {
        // 全局应用程序上下文
        lateinit var context: Application
            private set
    }

    override fun onCreate() {
        super.onCreate()
        context = this
    }
}