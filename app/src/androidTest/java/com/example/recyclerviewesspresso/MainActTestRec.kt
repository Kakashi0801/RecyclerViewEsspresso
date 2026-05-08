package com.example.recyclerviewesspresso

import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.PerformException
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.contrib.RecyclerViewActions.scrollTo
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.lang.Exception


@RunWith(AndroidJUnit4::class)
class MainActTestRec {

    // launch activity

    @get:Rule
    val scenarioRule = ActivityScenarioRule<MainActivity>(MainActivity::class.java)
//    @Before
//    fun setUp() {
//        activityRule.scenario.onActivity { activity ->
//            activity.supportFragmentManager.beginTransaction()
//                .replace(R.id.fragmentContainer, MyFragment())
//                .commitNow() // Important for immediate execution
//        }
//    }

    //alternative aunchFragmentInContainer<MyFragment>()
    // launching fragment directly

    @Test
    fun testRecyclerCroll(){

        onView(withId(R.id.recyclerView)).perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(25)).check(matches(isDisplayed()))
    }


    @Test(expected = PerformException::class)
    fun testNotFound(){
        onView(withId(R.id.recyclerView)).perform(RecyclerViewActions.scrollTo<RecyclerView.ViewHolder>(hasDescendant(withText("not found"))))
    }
}