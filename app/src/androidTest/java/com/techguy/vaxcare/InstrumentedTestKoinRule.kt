package com.techguy.vaxcare

import androidx.test.platform.app.InstrumentationRegistry
import com.techguy.vaxcare.di.appModule
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.context.unloadKoinModules
import org.koin.core.module.Module

/**
 * [VaxCareApplication] already runs `startKoin`. The stock `KoinTestRule` (koin-test) can close that instance
 * without resetting global state cleanly, and then ViewModel creation blows up with a closed root scope.
 */
class InstrumentedTestKoinRule(private val testModules: List<Module>) : TestWatcher() {

    constructor(vararg modules: Module) : this(modules.toList())

    private var loadedWithLoadKoinModules = false

    override fun starting(description: Description) {
        val context = InstrumentationRegistry.getInstrumentation().targetContext.applicationContext
        if (GlobalContext.getOrNull() == null) {
            startKoin {
                androidContext(context)
                modules(listOf(appModule) + testModules)
            }
            loadedWithLoadKoinModules = false
        } else {
            loadKoinModules(testModules)
            loadedWithLoadKoinModules = true
        }
    }

    override fun finished(description: Description) {
        if (loadedWithLoadKoinModules) {
            runCatching { unloadKoinModules(testModules) }
        } else if (GlobalContext.getOrNull() != null) {
            stopKoin()
        }
    }
}
