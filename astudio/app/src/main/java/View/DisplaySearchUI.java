package View;

import java.util.List;
import Model.Course;

public interface DisplaySearchUI {
    interface Listener {
        void onSearchByCourseCode(String courseCode);
        void onSearchByDepartment(String department);
    }

    void displaySearchResults(List<Course> results);
    void displayError(String message);
}
