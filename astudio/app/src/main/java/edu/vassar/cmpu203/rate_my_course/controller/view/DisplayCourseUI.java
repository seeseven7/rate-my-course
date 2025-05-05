package edu.vassar.cmpu203.rate_my_course.controller.view;

public interface DisplayCourseUI extends UI {

    interface Listener extends UI.Listener{

        /**
         * Called to create review fragment
         */
        void onCreateReview();

        /**
         * Called to return to search fragment
         */
        void returnToSearch();

    }

}
