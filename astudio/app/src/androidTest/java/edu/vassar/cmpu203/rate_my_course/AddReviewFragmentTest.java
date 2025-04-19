package edu.vassar.cmpu203.rate_my_course;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;

public class AddReviewFragmentTest {

    @Rule
    public ActivityScenarioRule<Controller> activityRule =
            new ActivityScenarioRule<>(Controller.class);

    private void navigateToAddReview() {
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.typeText("CMPU-203-51"));

        Espresso.onView(ViewMatchers.withId(R.id.createReviewButton))
                .perform(ViewActions.click());
    }

    @Test
    public void testSubmitReview() {
        navigateToAddReview();

        Espresso.onView(ViewMatchers.withId(R.id.reviewHeader))
                .perform(ViewActions.typeText("Great course"));

        Espresso.onView(ViewMatchers.withId(R.id.reviewScore))
                .perform(ViewActions.typeText("9"));

        Espresso.onView(ViewMatchers.withId(R.id.reviewBody))
                .perform(ViewActions.typeText("Learned a lot!"));

        // submit
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .perform(ViewActions.click());

        // verify review appears in course
        Espresso.onView(ViewMatchers.withText("Great course"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}
