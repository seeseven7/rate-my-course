package edu.vassar.cmpu203.rate_my_course;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.recyclerview.widget.RecyclerView;

import org.hamcrest.Matchers;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;

import edu.vassar.cmpu203.rate_my_course.controller.controller.Controller;
import com.google.firebase.FirebaseApp;

/**
 * System tests for the course search use case.
 * Covers searching by department, course code, and edge cases (empty results).
 */
public class DisplaySearchFragmentTest {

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

    /**
     * Tests searching by department returns multiple results.
     */
    @Test
    public void testSearchByDepartmentMultipleResults() {
        loginAndWaitForSearchScreen();
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.replaceText("CMPU"), ViewActions.closeSoftKeyboard());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.searchResultsRecyclerView))
                .check(ViewAssertions.matches(ViewMatchers.hasMinimumChildCount(2)));
        Espresso.onView(new RecyclerViewMatcher(R.id.searchResultsRecyclerView)
                .atPositionOnView(0, R.id.courseCodeText))
                .check(ViewAssertions.matches(ViewMatchers.withText(Matchers.containsString("CMPU"))));
    }

    /**
     * Tests searching for a nonsense string returns an empty result set.
     */
    @Test
    public void testSearchEmptyResults() {
        loginAndWaitForSearchScreen();
        Espresso.onView(ViewMatchers.withId(R.id.courseCodeSearch))
                .perform(ViewActions.replaceText("ZZZZZZZ"), ViewActions.closeSoftKeyboard());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.searchResultsRecyclerView))
                .check(ViewAssertions.matches(ViewMatchers.hasChildCount(0)));
    }

    /**
     * Tests navigation to the user profile from the search screen.
     */
    @Test
    public void testNavigateToUserProfile() {
        loginAndWaitForSearchScreen();
        Espresso.onView(ViewMatchers.withId(R.id.userProfileButton))
                .perform(ViewActions.click());
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        Espresso.onView(ViewMatchers.withId(R.id.userReviewsRecView))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }

    private static void typeText(int viewId, String text) {
        Espresso.onView(ViewMatchers.withId(viewId))
                .perform(ViewActions.replaceText(text), ViewActions.closeSoftKeyboard());
    }
}
