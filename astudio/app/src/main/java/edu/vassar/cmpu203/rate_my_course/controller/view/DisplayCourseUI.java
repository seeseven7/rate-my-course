package edu.vassar.cmpu203.rate_my_course.controller.view;

public interface DisplayCourseUI {

    interface Listener {


        void returnToSearch();

    }

    void setListener(final DisplayCourseUI.Listener listener);
}
