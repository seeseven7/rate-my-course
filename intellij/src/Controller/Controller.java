package Controller;

import Model.Course;
import Model.Review;
import View.CmdLineUI;
import View.UserUI;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class Controller implements UserUI.Listener{

    private final UserUI ui;
    private final Map<String, Course> courses;
    private Course currCourse;
    private Review currReview;

    // bootstraps the program
    public static void main(String[] args){

        final UserUI ui = new CmdLineUI();
        final Controller controller = new Controller(ui);

        ui.setListener(controller); // connect ui to controller
        ui.runMainMenu(); // run top-level ui
    }

    private Controller(UserUI ui) {
        this.ui = ui;
        this.courses = new HashMap<>();
        // sample courses
        this.courses.put("CMPU-240-53", new Course("CMPU", 240, "Theory of Computation", "MWF", "10:30-11:45", "Luke Hunsberger"));
        this.courses.put("ART-106-52", new Course("ART", 106, "Introduction to Art History", "MWF", "12:00-12:50", "Brian Lukacher"));
    }

    // initializes all review objects
    @Override
    public void onWriteReview(String header, String message, List<String> tags) {
        if (this.currCourse == null) {
            System.out.println("No course selected!");
            return;
        }
        this.currReview = new Review();
        this.currCourse.addReview(this.currReview);
        System.out.println("Review added!");
    }

    // on exit
    @Override
    public void onExit() {
        System.out.println("Goodbye!");
    }
}
