package edu.vassar.cmpu203.rate_my_course.controller.view;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;

public interface DisplayCourseUI {

    interface Listener {

        // on case where example review button is clicked

        void setListener(final DisplayCourseUI.Listener listener);

    }
}
