package edu.vassar.cmpu203.rate_my_course.controller.view;

import androidx.fragment.app.Fragment;

import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;

public interface ViewUserProfileUI {
    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener {
        /**
         * Used when clicking on return button to return to search fragment
         */
        void onReturn();
        void onChangeUsername(String username, ViewUserProfileUI ui);

        Map<Course, Review> onGetUserReviews(String username);

    }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    void setListener(final ViewUserProfileUI.Listener listener);

}
