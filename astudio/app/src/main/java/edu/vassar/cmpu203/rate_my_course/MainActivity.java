package edu.vassar.cmpu203.rate_my_course;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import java.util.List;

import Controller.Controller;
import Model.Course;
import View.AddReviewFragment;
import View.AddReviewUI;
import View.DisplayCourseFragment;
import View.DisplayCourseUI;
import View.DisplayReviewsFragment;
import View.DisplayReviewsUI;
import View.DisplaySearchFragment;
import View.DisplaySearchUI;
import View.MainUI;

public class MainActivity extends AppCompatActivity implements DisplaySearchUI.Listener {
    private Controller controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        controller = new Controller();

        if (savedInstanceState == null) {
            DisplaySearchFragment searchFragment = new DisplaySearchFragment();
            searchFragment.setListener(this);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragmentContainerView, searchFragment)
                    .commit();
        }
    }

    @Override
    public void onSearchByCourseCode(String courseCode) {
        List<Course> results = controller.searchByCourseCode(courseCode);
        ((DisplaySearchUI)getCurrentFragment()).displaySearchResults(results);
    }

    @Override
    public void onSearchByDepartment(String department) {
        List<Course> results = controller.searchByDepartment(department);
        ((DisplaySearchUI)getCurrentFragment()).displaySearchResults(results);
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
}