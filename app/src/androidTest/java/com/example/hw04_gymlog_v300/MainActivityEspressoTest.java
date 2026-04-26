package com.example.hw04_gymlog_v300;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class MainActivityEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testMainActivityLayout() {
        onView(withId(R.id.userNameLoginEditText))
                .perform(typeText("admin1"), closeSoftKeyboard());

        onView(withId(R.id.passwordLoginEditText))
                .perform(typeText("admin1"), closeSoftKeyboard());

        onView(withId(R.id.loginButton)).perform(click());

        onView(withId(R.id.exerciseEditText))
                .perform(typeText("Bench Press"), closeSoftKeyboard());

        onView(withId(R.id.weightEditText))
                .perform(typeText("200"), closeSoftKeyboard());

        onView(withId(R.id.repEditText))
                .perform(typeText("5"), closeSoftKeyboard());
        onView(withId(R.id.logButton)).perform(click());

    }
}
