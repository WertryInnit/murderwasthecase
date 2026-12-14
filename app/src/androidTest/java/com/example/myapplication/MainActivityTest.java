package com.example.myapplication;


import androidx.test.espresso.DataInteraction;
import androidx.test.espresso.ViewInteraction;
import androidx.test.filters.LargeTest;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

import static androidx.test.InstrumentationRegistry.getInstrumentation;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.Espresso.openActionBarOverflowOrOptionsMenu;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.*;
import static androidx.test.espresso.matcher.ViewMatchers.*;

import com.example.myapplication.R;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;
import org.hamcrest.core.IsInstanceOf;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.anything;
import static org.hamcrest.Matchers.is;

@LargeTest
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> mActivityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void mainActivityTest() {
    ViewInteraction appCompatSpinner = onView(
allOf(withId(R.id.spinnerFirst),
childAtPosition(
allOf(withId(R.id.main),
childAtPosition(
withId(android.R.id.content),
0)),
1),
isDisplayed()));
    appCompatSpinner.perform(click());
    
    DataInteraction appCompatCheckedTextView = onData(anything())
.inAdapterView(childAtPosition(
withClassName(is("android.widget.PopupWindow$PopupBackgroundView")),
0))
.atPosition(6);
    appCompatCheckedTextView.perform(click());
    
    ViewInteraction appCompatSpinner2 = onView(
allOf(withId(R.id.spinnerSecond),
childAtPosition(
allOf(withId(R.id.main),
childAtPosition(
withId(android.R.id.content),
0)),
3),
isDisplayed()));
    appCompatSpinner2.perform(click());
    
    DataInteraction appCompatCheckedTextView2 = onData(anything())
.inAdapterView(childAtPosition(
withClassName(is("android.widget.PopupWindow$PopupBackgroundView")),
0))
.atPosition(13);
    appCompatCheckedTextView2.perform(click());
    
    ViewInteraction materialButton = onView(
allOf(withId(R.id.btn7), withText("7"),
childAtPosition(
allOf(withId(R.id.hexGrid),
childAtPosition(
withId(R.id.main),
5)),
7),
isDisplayed()));
    materialButton.perform(click());
    
    ViewInteraction materialButton2 = onView(
allOf(withId(R.id.btnConvert), withText("Konwertuj"),
childAtPosition(
allOf(withId(R.id.main),
childAtPosition(
withId(android.R.id.content),
0)),
7),
isDisplayed()));
    materialButton2.perform(click());
    
    ViewInteraction textView = onView(
allOf(withId(R.id.tvDisplay), withText("7"),
withParent(allOf(withId(R.id.main),
withParent(withId(android.R.id.content)))),
isDisplayed()));
    textView.check(matches(withText("7")));
    }

    private static Matcher<View> childAtPosition(
            final Matcher<View> parentMatcher, final int position) {

        return new TypeSafeMatcher<View>() {
            @Override
            public void describeTo(Description description) {
                description.appendText("Child at position " + position + " in parent ");
                parentMatcher.describeTo(description);
            }

            @Override
            public boolean matchesSafely(View view) {
                ViewParent parent = view.getParent();
                return parent instanceof ViewGroup && parentMatcher.matches(parent)
                        && view.equals(((ViewGroup)parent).getChildAt(position));
            }
        };
    }
}
