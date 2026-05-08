package com.example.recyclerviewesspresso

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.base.IdlingResourceRegistry
import androidx.test.espresso.idling.CountingIdlingResource
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class IdlingResourceTest {
    var TEXT_TOBE_TESTED = "Hello World is just a text string"

    @get:Rule
    val activityRule = ActivityScenarioRule<MainActivity2>(MainActivity2::class.java)

    private lateinit var idlingResource: CountingIdlingResource

    @Before
    fun registerIdlingResource(){
        activityRule.scenario.onActivity {
            idlingResource = it.idlingResource
            IdlingRegistry.getInstance().register(idlingResource)
        }
    }

    @After
    fun unregisterIdlingResource(){
        IdlingRegistry.getInstance().unregister(idlingResource)
    }

    @Test
    fun TestIdlingWrong(){
        onView(withId(R.id.edit_text_id)).perform(typeText(TEXT_TOBE_TESTED),closeSoftKeyboard())

        onView(withId(R.id.button)).perform(click())

        onView(withId(R.id.textView2)).check(matches(withText(TEXT_TOBE_TESTED)))

    }


}