package edu.vassar.cmpu203.rate_my_course;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;

public class DisplaySearchFragmentTest {

    @Rule
    public ActivityScenarioRule<Controller> activityRule =
            new ActivityScenarioRule<>(Controller.class);

    @Test
    public void testSearchByDepartment() {
        // type search query
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.typeText("CMPU"));

        // verify results contain expected courses
        Espresso.onView(ViewMatchers.withText("CMPU-203-51"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    @Test
    public void testSearchByCourseCode() {
        // type exact course code
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.typeText("CMPU-203-51"));

        // verify course details appear
        Espresso.onView(ViewMatchers.withText("Software Design"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    @Test
    public void testNavigateToUserProfile() {
        Espresso.onView(ViewMatchers.withId(R.id.userProfileButton))
                .perform(ViewActions.click());

        // Espresso.onView(ViewMatchers.withId(R.id.fragment_view_user_profile))
           //     .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}
