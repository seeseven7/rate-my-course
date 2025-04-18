package edu.vassar.cmpu203.rate_my_course.controller.view;

import java.util.List;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;

public interface DisplaySearchUI {
    interface Listener {
        void onSearchByCourseCode(String courseCode);
        void onSearchByDepartment(String department);
        void onSearchByDepartmentAndNumber(String deptAndNumber);
        void onCourseClickedExample(Course course);
        void onUserProfileClicked();
    }

    void displaySearchResults(List<Course> results);

    void displayError(String message);
}
