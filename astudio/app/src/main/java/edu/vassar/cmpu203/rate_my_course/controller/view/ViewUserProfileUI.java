package edu.vassar.cmpu203.rate_my_course.controller.view;

import androidx.fragment.app.Fragment;

import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;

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
        void onChangeUsername(String username, ViewUserProfileUI ui);

        Map<Course, Review> onGetUserReviews(String username);

    }

}
