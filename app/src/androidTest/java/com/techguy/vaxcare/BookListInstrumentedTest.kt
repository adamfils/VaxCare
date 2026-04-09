package com.techguy.vaxcare

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.clearText
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withParent
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.allOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BookListInstrumentedTest {

    @get:Rule(order = 0)
    val koinTestRule = InstrumentedTestKoinRule(uiTestModule)

    @get:Rule(order = 1)
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun mainScreenShowsToolbarAndNavHost() {
        onView(withId(R.id.toolbar)).check(matches(isDisplayed()))
        onView(allOf(withId(R.id.nav_host), withParent(withId(R.id.main))))
            .check(matches(isDisplayed()))
    }

    @Test
    fun listLoadsBooksAfterRefreshFromFakeApi() {
        waitForRecyclerViewItemCount(R.id.recycler, minCount = 1)

        onView(withText("The C Programming Language")).check(matches(isDisplayed()))
        onView(withText("Design Patterns")).check(matches(isDisplayed()))
    }

    @Test
    fun searchFiltersBooksByTitle() {
        waitForRecyclerViewItemCount(R.id.recycler, minCount = 1)

        onView(withId(R.id.search_input)).perform(clearText(), typeText("Design"), closeSoftKeyboard())

        onView(withText("Design Patterns")).check(matches(isDisplayed()))
        onView(withText("The C Programming Language")).check(doesNotExist())
    }

    @Test
    fun searchFiltersBooksByAuthorToken() {
        waitForRecyclerViewItemCount(R.id.recycler, minCount = 1)

        onView(withId(R.id.search_input)).perform(clearText(), typeText("TheNewBoston"), closeSoftKeyboard())

        onView(withText("Hello World!")).check(matches(isDisplayed()))
        onView(withText("Design Patterns")).check(doesNotExist())
    }
}
