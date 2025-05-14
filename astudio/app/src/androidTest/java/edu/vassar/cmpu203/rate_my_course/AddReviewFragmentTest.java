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
 * System tests for the add review use case, with authentication and delay logic.
 */
public class AddReviewFragmentTest {

    @Rule
    public ActivityScenarioRule<Controller> activityRule =
            new ActivityScenarioRule<>(Controller.class);

    @Before
    public void setUp() {
        FirebaseApp.initializeApp(ApplicationProvider.getApplicationContext());
    }

    /**
     * Logs in as frankieballa and waits for the search screen.
     */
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

    /**
     * Navigates to the add review screen for a known course.
     */
    private void navigateToAddReview() {
        loginAndWaitForSearchScreen();
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.replaceText("CMPU-203"), ViewActions.closeSoftKeyboard());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(new RecyclerViewMatcher(R.id.searchResultsRecyclerView)
                .atPosition(0))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.createReviewButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    @Test
    public void testLoginShowsSearchScreen() {
        loginAndWaitForSearchScreen();
    }

    /**
     * Tests submitting a valid review and verifying it appears in the course reviews.
     */
    @Test
    public void testSubmitReview() {
        navigateToAddReview();
        typeText(R.id.review_header, "Great course");
        typeText(R.id.review_score, "9");
        typeText(R.id.review_body, "Learned a lot!");
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        // Check that the review appears anywhere in the reviews list
        Espresso.onView(ViewMatchers.withText("Great course"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    /**
     * Tests submitting a review with an invalid score (e.g., out of range).
     */
    @Test
    public void testSubmitInvalidScore() {
        navigateToAddReview();
        typeText(R.id.review_header, "Bad score");
        typeText(R.id.review_score, "15"); // Out of 10
        typeText(R.id.review_body, "Should not accept this score");
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    /**
     * Tests submitting a review with empty required fields.
     */
    @Test
    public void testSubmitEmptyFields() {
        navigateToAddReview();
        Espresso.onView(ViewMatchers.withId(R.id.createButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }

    /**
     * Helper method to type in text and close the keyboard.
     */
    private static void typeText(int viewId, String text) {
        Espresso.onView(ViewMatchers.withId(viewId))
                .perform(ViewActions.replaceText(text), ViewActions.closeSoftKeyboard());
    }
}
