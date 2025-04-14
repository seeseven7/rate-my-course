package edu.vassar.cmpu203.rate_my_course.controller.view;

import java.util.List;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;

public interface AddReviewUI {
    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener {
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

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    void setListener(final AddReviewUI.Listener listener);

    /**
     * Updates display to reflect contents of the course passed as an argument.
     *
     * @param course the course information that is displayed
     */
    void updateCourseDisplay(Course course);

}
