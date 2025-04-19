package edu.vassar.cmpu203.rate_my_course.controller.view;

public interface DisplayCourseUI {

    interface Listener {

        /**
         * Called to create review fragment
         */
        void onCreateReview();

        /**
         * Called to return to search fragment
         */
        void returnToSearch();

    }

    /**
     * Sets the listener object to be notified of events of interest originating in the user interface.
     *
     * @param listener the listener object.
     */
    void setListener(final DisplayCourseUI.Listener listener);
}
