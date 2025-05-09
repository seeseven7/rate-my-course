package edu.vassar.cmpu203.rate_my_course.controller.view;

import java.util.List;
import edu.vassar.cmpu203.rate_my_course.controller.model.Course;

public interface DisplaySearchUI extends UI{
    interface Listener extends UI.Listener{
        /**
         * Called when searching by course code, passing on String to the controller
         *
         * @param courseCode
         */
        void onSearchByCourseCode(String courseCode);

        /**
         * Called when searching for classes in department, passing on a string to the controller
         *
         * @param department
         */
        void onSearchByDepartment(String department);

        /**
         * Called when searching for a department and a number, passing on a string to the controller
         *
         * @param deptAndNumber
         */
        void onSearchByDepartmentAndNumber(String deptAndNumber);

        /**
         * Called when clicking on the course items in the recycler view, passing on the course to the controller
         *
         * @param course
         */
        void onCourseClickedExample(Course course);

        /**
         * Called when clicking on the UserProfile button, allowing for transition to the ViewUserProfileFragment
         */
        void onUserProfileClicked();

        /**
         * Called when searching for courses by instructor name, passing on a string to the controller
         *
         * @param instructorQuery
         */
        void onSearchByInstructor(String instructorQuery);
    }

    /**
     * Used to update the display with the list of courses
     *
     * @param results
     */
    void displaySearchResults(List<Course> results);

    /**
     * Used to display an error
     *
     * @param message
     */
    void displayError(String message);
}
