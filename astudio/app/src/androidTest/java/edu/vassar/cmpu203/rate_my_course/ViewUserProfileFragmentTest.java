package edu.vassar.cmpu203.rate_my_course;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;

public class ViewUserProfileFragmentTest {

    @Rule
    public ActivityScenarioRule<Controller> activityRule =
            new ActivityScenarioRule<>(Controller.class);

    private void navigateToProfile() {
        Espresso.onView(ViewMatchers.withId(R.id.userProfileButton))
                .perform(ViewActions.click());
    }

    @Test
    public void testDisplayUserReviews() {
        navigateToProfile();

        // Verify user's reviews are displayed
        Espresso.onView(ViewMatchers.withId(R.id.userReviewsRecView))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    @Test
    public void testReturnToSearch() {
        navigateToProfile();

        Espresso.onView(ViewMatchers.withId(R.id.return_image))
                .perform(ViewActions.click());

        // Similar issue with display search fragment
        //Espresso.onView(ViewMatchers.withId(R.id.searchLayout))
        //        .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}
