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
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.view.AddReviewUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplayCourseFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplayReviewsFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplayReviewsUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplaySearchFragment;
import edu.vassar.cmpu203.rate_my_course.controller.view.DisplaySearchUI;
import edu.vassar.cmpu203.rate_my_course.controller.view.MainUI;

public class Controller extends AppCompatActivity implements AddReviewUI.Listener{

    private MainUI mainUI;
    private final Map<String, Course> courses;
    private Course currCourse;

    public Controller() {
        this.courses = new HashMap<>();


        // sample courses with reviews
        Course cmpu240 = new Course("CMPU", "240-51", "Theory of Computation", "MWF", "10:30-11:45", "Luke Hunsberger");
        cmpu240.addReview("Challenging but rewarding", 9, "The automata theory section was tough but eye-opening.", List.of("theoretical", "proof-heavy"));
        cmpu240.addReview("Great professor", 8, "Dr. Hunsberger makes complex topics approachable.", List.of("engaging", "clear-lectures"));

        Course cmpu24052 = new Course("CMPU", "240-52", "Theory of Computation", "MWF", "9:00-10:15", "Thomas Wood");
        cmpu24052.addReview("He does not know how to teach!", 3, "The tests were very convoluted and the lectures were incredibly confusing. I learned more from the textbook then I did from the class.", List.of("theoretical", "proof-heavy", "textbook", "bad tests"));
        cmpu24052.addReview("Nice Professor", 6, "The teacher is very nice and is always willing to help students in office hours. He clearly has a passion for the subject, but the lectures are a bit boring.", List.of("office hours necessary", "disconnected lectures"));


        Course art106 = new Course("ART", "106-51", "Introduction to Art History", "MWF", "12:00-12:50", "Brian Lukacher");
        art106.addReview("Fantastic overview", 10,"Loved the Rococo art deep dive!", List.of("visual-learning", "historical"));
        art106.addReview("Too much reading", 5,"Interesting content but workload was heavy.", List.of("reading-intensive", "time-consuming"));

        this.courses.put(cmpu240.getKey(), cmpu240);
        this.courses.put(cmpu24052.getKey(), cmpu24052);
        this.courses.put(art106.getKey(), art106);
    }


    public void navigateToCourseDetails(Course course) {
        DisplayCourseFragment fragment = DisplayCourseFragment.newInstance(course);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainerView, fragment)
                .addToBackStack(null)
                .commit();
    }

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragmentContainerView);
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        this.mainUI = new MainUI(this);

        setContentView(this.mainUI.getRootView());

        if (savedInstanceState == null) {
            DisplaySearchFragment searchFragment = new DisplaySearchFragment();
            searchFragment.setListener((DisplaySearchUI.Listener) this);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainerView, searchFragment)
                    .commit();
        }

    }

    public List<Course> searchByCourseCode(String courseCode) {
        List<Course> results = new ArrayList<>();
        Course course = courses.get(courseCode);
        if (course != null) {
            results.add(course);
        }
        return results;
    }

    public List<Course> searchByDepartment(String department) {
        List<Course> results = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.department.equalsIgnoreCase(department)) {
                results.add(course);
            }
        }
        return results;
    }


    // adds a new review to the current course and delegates review creation to addReview
    @Override
    public void onAddReview(String header, int score, String message, List<String> tags, AddReviewUI ui) {
        if (currCourse != null) {
            currCourse.addReview(header, score, message, tags);
            onGoBackFromAddReview();
        }
    }

    @Override
    public void onGoBackFromAddReview() {
        DisplayReviewsFragment drfrag = new DisplayReviewsFragment();
        drfrag.setListener((DisplayReviewsUI.Listener) this);
        this.mainUI.displayFragment(drfrag);
    }

    public void onLikeReview(Course course, Review review){

    }


    public void onFlagReview(Course course, Review review){

    }

    public void onGoToReviewCreate(){

    }
    public void onReturnToMenu(){

    }
}
