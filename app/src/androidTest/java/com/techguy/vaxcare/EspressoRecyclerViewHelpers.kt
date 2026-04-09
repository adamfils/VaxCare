package com.techguy.vaxcare

import android.view.View
import androidx.annotation.IdRes
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.TypeSafeMatcher

private fun recyclerViewHasAtLeastItemCount(minCount: Int): Matcher<View> {
    return object : TypeSafeMatcher<View>() {
        override fun describeTo(description: Description) {
            description.appendText("RecyclerView should have at least $minCount items")
        }

        override fun matchesSafely(view: View): Boolean {
            if (view !is RecyclerView) return false
            return (view.adapter?.itemCount ?: 0) >= minCount
        }
    }
}

/** Spins until the list has enough rows (or times out). No IdlingResource in app code. */
fun waitForRecyclerViewItemCount(@IdRes recyclerViewId: Int, minCount: Int, timeoutMs: Long = 15_000L) {
    val deadline = System.currentTimeMillis() + timeoutMs
    var lastError: Throwable? = null
    while (System.currentTimeMillis() < deadline) {
        try {
            onView(withId(recyclerViewId)).check(matches(recyclerViewHasAtLeastItemCount(minCount)))
            return
        } catch (t: Throwable) {
            lastError = t
            Thread.sleep(50)
        }
    }
    throw AssertionError("Timed out waiting for RecyclerView item count >= $minCount", lastError)
}
