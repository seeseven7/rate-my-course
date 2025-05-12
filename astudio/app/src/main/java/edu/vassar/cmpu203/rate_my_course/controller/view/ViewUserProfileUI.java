package edu.vassar.cmpu203.rate_my_course.controller.view;

import androidx.fragment.app.Fragment;

import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;

public interface ViewUserProfileUI extends UI {
    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener extends UI.Listener{
        /**
         * Used when clicking on return button to return to search fragment
         */
        void onReturn();

        /**
         * Used when updating the values in the user class
         *
         * @param username
         * @param ui
         */
        void onChangeUsername(String username, ViewUserProfileUI ui);
        /**
         * Used when updating the password in the user class
         *
         * @param password
         * @param ui
         */
        void onChangePassword(String password, ViewUserProfileUI ui);
        /**
         * Used when updating the school in the user class
         *
         * @param school
         * @param ui
         */
        void onChangeSchool(String school, ViewUserProfileUI ui);

        void onDeleteReview(Review review, ViewUserProfileUI ui);

    }

    /**
     * Updates display to reflect contents of the user passed as an argument.
     *
     * @param user the user to be displayed.
     */
    void updateUserDisplay(final User user);

}
