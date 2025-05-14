package edu.vassar.cmpu203.rate_my_course;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import com.google.firebase.FirebaseApp;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;

/**
 * System tests for the course display use case.
 * Covers displaying course info, navigating to add review, and edge cases.
 */
public class DisplayCourseFragmentTest {

    @Rule
    public ActivityScenarioRule<Controller> activityRule =
            new ActivityScenarioRule<>(Controller.class);

    @Before
    public void setUp() {
        FirebaseApp.initializeApp(ApplicationProvider.getApplicationContext());
    }

    private void loginAndWaitForSearchScreen() {
        typeText(R.id.schoolEditText, "Vassar");
        typeText(R.id.usernameEditText, "frankieballa");
        typeText(R.id.passwordEditText, "govassar");
        Espresso.onView(ViewMatchers.withId(R.id.signinButton))
                .perform(ViewActions.click());
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    private void navigateToCourse() {
        loginAndWaitForSearchScreen();
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.replaceText("CMPU-203"), ViewActions.closeSoftKeyboard());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(new RecyclerViewMatcher(R.id.searchResultsRecyclerView)
                .atPosition(0))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    /**
     * Tests that course information is displayed correctly.
     */
    @Test
    public void testDisplayCourseInfo() {
        navigateToCourse();
        Espresso.onView(ViewMatchers.withId(R.id.courseName))
                .check(ViewAssertions.matches(ViewMatchers.withText("Software Design")));
        Espresso.onView(ViewMatchers.withId(R.id.courseCode))
                .check(ViewAssertions.matches(ViewMatchers.withText("CMPU-203-51")));
    }

    /**
     * Tests navigation to the add review screen from the course display.
     */
    @Test
    public void testNavigateToAddReview() {
        navigateToCourse();
        Espresso.onView(ViewMatchers.withId(R.id.createReviewButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.review_header))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    /**
     * Tests navigating back to search from the course display.
     */
    @Test
    public void testBackToSearch() {
        navigateToCourse();
        Espresso.onView(ViewMatchers.withId(R.id.backToSearchButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.searchResultsRecyclerView))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    private static void typeText(int viewId, String text) {
        Espresso.onView(ViewMatchers.withId(viewId))
                .perform(ViewActions.replaceText(text), ViewActions.closeSoftKeyboard());
    }
}
