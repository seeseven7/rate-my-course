package edu.vassar.cmpu203.rate_my_course;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;

public class DisplayCourseFragmentTest {

    @Rule
    public ActivityScenarioRule<Controller> activityRule =
            new ActivityScenarioRule<>(Controller.class);

    private void navigateToCourse() {
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.typeText("CMPU-203-51"));
    }

    @Test
    public void testDisplayCourseInfo() {
        navigateToCourse();

        // verify course information displays correctly
        Espresso.onView(ViewMatchers.withText("Software Design"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    @Test
    public void testNavigateToAddReview() {
        navigateToCourse();

        // this isn't working for some peculiar reason
        Espresso.onView(ViewMatchers.withId(R.id.createReviewButton))
                .perform(ViewActions.click());

        Espresso.onView(ViewMatchers.withId(R.id.reviewHeader))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}
