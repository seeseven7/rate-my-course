package View;

import Model.Review;
import Model.Course;

import java.util.List;


public interface UserUI {

    interface Listener {
        void onAddReview(final String header, final String message, final List<String> tags);
    }

    void setListener(final Listener listener);

    void runMainMenu();

    void writeReview();

    void updateReviewDisplay(final Review review);

    void updateCourseDisplay(final Course course);
}
