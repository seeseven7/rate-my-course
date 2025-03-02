package View;

import Model.Review;
import Model.Course;


public interface UserUI {

    interface Listener {

    }

    void setListener(final Listener listener);

    void updateReviewDisplay(final Review review);

}
