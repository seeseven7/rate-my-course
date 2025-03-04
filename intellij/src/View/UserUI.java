package View;

import Model.Review;
import Model.Course;


public interface UserUI {

    interface Listener {

    }

    void setListener(final Listener listener);

    void runMainMenu();

    void updateReviewDisplay(final Review review);

    void updateCourseDisplay(final Course course);
}
