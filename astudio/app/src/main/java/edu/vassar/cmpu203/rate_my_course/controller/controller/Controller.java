package edu.vassar.cmpu203.rate_my_course.controller.controller;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.R;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplayCourseFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplayCourseUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplaySearchFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplaySearchUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.MainUI;

public class Controller extends AppCompatActivity implements DisplaySearchUI.Listener {

    public MainUI mainUI;
    private final Map<String, Course> courses;
    private Course currCourse;

    // initializes first screen when opening app
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        this.mainUI = new MainUI(this);

        DisplaySearchFragment fragment = new DisplaySearchFragment();
        fragment.setListener(this);
        mainUI.displayFragment(fragment);

        setContentView(this.mainUI.getRootView());
    }

    public Controller() {
        this.courses = new HashMap<>();

        // sample courses with reviews
        Course cmpu240 = new Course("CMPU", "240-51", "Theory of Computation", "MWF", "10:30-11:45", "Luke Hunsberger");
        cmpu240.addReview("Challenging but rewarding", 9, "The automata theory section was tough but eye-opening.", List.of("theoretical", "proof-heavy"));
        cmpu240.addReview("Great professor", 8, "Dr. Hunsberger makes complex topics approachable.", List.of("engaging", "clear-lectures"));

        Course cmpu24052 = new Course("CMPU", "240-52", "Theory of Computation", "MWF", "9:00-10:15", "Thomas Wood");
        cmpu24052.addReview("He does not know how to teach!", 3, "The tests were very convoluted and the lectures were incredibly confusing. I learned more from the textbook then I did from the class.", List.of("theoretical", "proof-heavy", "textbook", "bad tests"));
        cmpu24052.addReview("Nice Professor", 6, "The teacher is very nice and is always willing to help students in office hours. He clearly has a passion for the subject, but the lectures are a bit boring.", List.of("office hours necessary", "disconnected lectures"));

        Course cmpu20351 = new Course("CMPU", "203-51", "Software Design", "MWF", "10:30-11:45", "Rui Meireles");
        cmpu20351.addReview("A lot of work but transformational", 9, "Learned so much about Java development you have no idea", List.of("hands-on", "awesomesauce"));
        cmpu20351.addReview("Great professor", 8, "Prof. Meireles makes complex topics approachable.", List.of("engaging", "clear-lectures"));

        Course cmpu24151 = new Course("CMPU", "241-51", "Analysis of Algorithms", "MWF", "9:00-10:15", "Someone Else");
        cmpu24151.addReview("He does not know how to teach!", 3, "The tests were very convoluted and the lectures were incredibly confusing. I learned more from the textbook then I did from the class.", List.of("theoretical", "proof-heavy", "textbook", "bad tests"));
        cmpu24151.addReview("Nice Professor", 6, "The teacher is very nice and is always willing to help students in office hours. He clearly has a passion for the subject, but the lectures are a bit boring.", List.of("office hours necessary", "disconnected lectures"));

        Course cmpu10151 = new Course("CMPU", "101-51", "Intro to Computer Science", "MWF", "9:00-10:15", "Marc Smith");
        cmpu10151.addReview("Changed my life", 9, "I didn't know Computer Science could be so fun!", List.of("theoretical", "proofs", "easy tests"));
        cmpu10151.addReview("Too hard", 6, "Yeah I took this for my quantitative req and I really can't get python", List.of("not-a-cs-major", "wrong-place"));

        Course art106 = new Course("ART", "106-51", "Introduction to Art History", "MWF", "12:00-12:50", "Brian Lukacher");
        art106.addReview("Fantastic overview", 10, "Loved the Rococo art deep dive!", List.of("visual-learning", "historical"));
        art106.addReview("Too much reading", 5, "Interesting content but workload was heavy.", List.of("reading-intensive", "time-consuming"));

        this.courses.put(cmpu240.getKey(), cmpu240);
        this.courses.put(cmpu24052.getKey(), cmpu24052);
        this.courses.put(cmpu20351.getKey(), cmpu20351);
        this.courses.put(cmpu24151.getKey(), cmpu24151);
        this.courses.put(art106.getKey(), art106);
        this.courses.put(cmpu10151.getKey(), cmpu10151);
    }

/*
    // adds a new review to the current course and delegates review creation to addReview
    @Override
    public void onAddReview(String header, int score, String message, List<String> tags, AddReviewUI ui) {
        if (currCourse != null) {
            currCourse.addReview(header, score, message, tags);
            ui.updateCourseDisplay(currCourse);
        }
    }


    @Override
    public void onGoBackFromAddReview() {
        DisplayReviewsFragment drfrag = new DisplayReviewsFragment();
        drfrag.setListener((DisplayReviewsUI.Listener) this);
        this.mainUI.displayFragment(drfrag);
    }
*/

    private void returnToSearch() {
        DisplayCourseFragment drfrag = new DisplayCourseFragment();
        drfrag.setListener((DisplayCourseUI.Listener) this);
        this.mainUI.displayFragment(drfrag);
    }

    // handles exact code searches
    @Override
    public void onSearchByCourseCode(String courseCode) {
        // normalize input
        String normalizedCode = courseCode.trim().toUpperCase();

        // check if course exists
        Course course = courses.get(normalizedCode);
        if (course != null) {
            navigateToCourseDetails(course);
        } else {
            // safely show error in fragment
            runOnUiThread(() -> {
                Fragment current = getCurrentFragment();
                if (current instanceof DisplaySearchUI) {
                    ((DisplaySearchUI) current).displayError("Course not found: " + normalizedCode);
                }
            });
        }
    }

    // handles department searches
    @Override
    public void onSearchByDepartment(String department) {
        List<Course> results = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.department.equalsIgnoreCase(department)) {
                results.add(course);
            }
        }
        ((DisplaySearchFragment) getCurrentFragment()).displaySearchResults(results);
    }

    // handles middle ground
    @Override
    public void onSearchByDepartmentAndNumber(String deptAndNumber) {
        try {
            String[] parts = deptAndNumber.split("-");
            String dept = parts[0];
            String number = parts[1];

            List<Course> results = new ArrayList<>();
            for (Course course : courses.values()) {
                if (course.department.equalsIgnoreCase(dept) &&
                        course.courseCode.startsWith(number + "-")) {
                    results.add(course);
                }
            }

            runOnUiThread(() -> {
                Fragment current = getCurrentFragment();
                if (current instanceof DisplaySearchUI) {
                    ((DisplaySearchUI) current).displaySearchResults(results);
                }
            });
        } catch (Exception e) {
            runOnUiThread(() -> {
                Fragment current = getCurrentFragment();
                if (current instanceof DisplaySearchUI) {
                    ((DisplaySearchUI) current).displayError("Invalid department/number format");
                }
            });
        }
    }

    // receives course selection from search results
    @Override
    public void onCourseClickedExample(Course course) {
        this.currCourse = course;
        DisplayCourseFragment fragment = new DisplayCourseFragment();
        Bundle args = new Bundle();
        args.putSerializable("course", course);
        fragment.setArguments(args);
        mainUI.displayFragment(fragment);
    }

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragmentContainerView);
    }

    // helper method for transition to Course Page, handles navigation
    private void navigateToCourseDetails(Course course) {
        this.currCourse = course;
        DisplayCourseFragment fragment = new DisplayCourseFragment();
        Bundle args = new Bundle();
        args.putSerializable("course", course);
        fragment.setArguments(args);
        mainUI.displayFragment(fragment);
    }
}