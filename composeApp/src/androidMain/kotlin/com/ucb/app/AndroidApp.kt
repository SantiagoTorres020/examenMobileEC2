package com.ucb.app

import android.app.Activity
import android.app.Application
import android.os.Bundle
import com.ucb.app.di.androidConfigModule
import com.ucb.app.di.getModules
import com.ucb.app.worker.AppEventScheduler
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class AndroidApp : Application() {

    private var activityReferences = 0
    private var isChangingConfigurations = false

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@AndroidApp)
            modules(getModules() + androidConfigModule)
        }

        registerActivityLifecycleCallbacks(object : ActivityLifecycleCallbacks {

            override fun onActivityStarted(activity: Activity) {
                activityReferences++
            }

            override fun onActivityStopped(activity: Activity) {
                isChangingConfigurations = activity.isChangingConfigurations
                activityReferences--

                if (activityReferences == 0 && !isChangingConfigurations) {
                    AppEventScheduler(this@AndroidApp).schedule("APP_CLOSED")
                }
            }

            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {
            }

            override fun onActivityResumed(activity: Activity) {
            }

            override fun onActivityPaused(activity: Activity) {
            }

            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {
            }

            override fun onActivityDestroyed(activity: Activity) {
            }
        })
    }
}