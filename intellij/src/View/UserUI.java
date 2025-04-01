package View;

import Model.Review;
import Model.Course;
import java.util.List;

public interface UserUI {
    interface Listener {
        void onSearchByCourseCode(String courseCode);
        void onSearchByDepartment(String department);
        void onAddReview(String header, int score, String message, List<String> tags);
        void onLikeReview(Course course, Review review);
        void onExit();
    }

    void setListener(Listener listener); // connects the controller
    void runMainMenu(); // starts the main menu loop
    void runReviewMenu(Course course); // handles review-related interactions
    void updateCourseDisplay(Course course); // shows course details
    void updateReviewDisplay(Review review); // shows a single review
    void displayReviewActions(Course course, Review review);  // New method
    void displayDepartmentCourses(String department, List<Course> courses);  // displays courses by dept

    // Messages
    void displayError(String errorMsg);  // For errors
    void displayStatus(String statusMsg);  // For success/status

}
