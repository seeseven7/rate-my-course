package View;

import java.util.List;

import Model.Course;
import Model.Review;

public interface DisplayReviewsUI {

    /**
     * Interface that classes interested in being notified of events happening
     * to the user interface should implement.
     */
    interface Listener {
        /**
         * Called when a review is being liked.
         *
         * @param course is the current course that holds the reviews.
         * @param review is the review being selected.
         */

        void onLikeReview(Course course, Review review);

        /**
         * Called when a review is being flagged.
         *
         * @param course is the current course that holds the reviews.
         * @param review is the review being selected.
         */

        void onFlagReview(Course course, Review review);
    }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    void setListener(final DisplayReviewsUI.Listener listener);

    /**
     * Updates to display reviews for course
     * @param reviews are the list of reviews being displayed.
     */
    void updateReviewDisplay(List<Review> reviews);
    void displayReviewActions(Course course, Review review);
}
