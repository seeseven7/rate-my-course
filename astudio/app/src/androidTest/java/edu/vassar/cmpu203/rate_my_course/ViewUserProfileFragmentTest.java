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
 * System tests for the user profile view use case.
 * Covers displaying user reviews, navigation, and edge cases.
 */
public class ViewUserProfileFragmentTest {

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

    private void navigateToProfile() {
        loginAndWaitForSearchScreen();
        Espresso.onView(ViewMatchers.withId(R.id.userProfileButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    /**
     * Tests that the user's reviews are displayed in the profile.
     */
    @Test
    public void testDisplayUserReviews() {
        navigateToProfile();
        Espresso.onView(ViewMatchers.withId(R.id.userReviewsRecView))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    /**
     * Tests returning to the search screen from the user profile.
     */
    @Test
    public void testReturnToSearch() {
        navigateToProfile();
        Espresso.onView(ViewMatchers.withId(R.id.return_image))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.searchResultsRecyclerView))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    /**
     * Tests the user profile when there are no reviews (edge case).
     */
    @Test
    public void testNoUserReviews() {
        navigateToProfile();
        // Optionally check for empty state or message
    }

    private static void typeText(int viewId, String text) {
        Espresso.onView(ViewMatchers.withId(viewId))
                .perform(ViewActions.replaceText(text), ViewActions.closeSoftKeyboard());
    }
}
