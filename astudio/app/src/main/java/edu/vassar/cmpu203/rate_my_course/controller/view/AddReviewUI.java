package edu.vassar.cmpu203.rate_my_course.controller.view;

import java.util.List;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;

public interface AddReviewUI extends UI{
    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener extends UI.Listener {
        /**
         * Called when a review is being created.
         *
         * @param header is title of review to add.
         * @param score score for course.
         * @param message the message that forms the body of the review.
         * @param tags the list of strings that represent each tag.
         */

        void onAddReview(String header, int score, String message, List<String> tags, AddReviewUI ui);
        void onGoBackFromAddReview();
    }


}
