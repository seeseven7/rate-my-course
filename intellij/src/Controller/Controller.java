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

    // bootstraps the program. connects View to the Controller by setting the Listener
    public static void main(String[] args){
        final UserUI ui = new CmdLineUI();
        final Controller controller = new Controller(ui);
        ui.setListener(controller); // connect ui to controller
        ui.runMainMenu(); // run top-level ui
    }

    // initializes the controller with dependencies and sample data
    private Controller(UserUI ui) {
        this.ui = ui;
        this.courses = new HashMap<>();

        // sample courses with reviews
        Course cmpu240 = new Course("CMPU", "240-51", "Theory of Computation", "MWF", "10:30-11:45", "Luke Hunsberger");
        cmpu240.addReview("Challenging but rewarding", 9, "The automata theory section was tough but eye-opening.", List.of("theoretical", "proof-heavy"));
        cmpu240.addReview("Great professor", 8, "Dr. Hunsberger makes complex topics approachable.", List.of("engaging", "clear-lectures"));

        Course cmpu24052 = new Course("CMPU", "240-52", "Theory of Computation", "MWF", "9:00-10:15", "Thomas Wood");
        cmpu24052.addReview("He does not know how to teach!", 3, "The tests were very convoluted and the lectures were incredibly confusing. I learned more from the textbook then I did from the class.", List.of("theoretical", "proof-heavy", "textbook", "bad tests"));
        cmpu24052.addReview("Nice Professor", 6, "The teacher is very nice and is always willing to help students in office hours. He clearly has a passion for the subject, but the lectures are a bit boring.", List.of("office hours necessary", "disconnected lectures"));


        Course art106 = new Course("ART", "106-51", "Introduction to Art History", "MWF", "12:00-12:50", "Brian Lukacher");
        art106.addReview("Fantastic overview", 10,"Loved the Rococo art deep dive!", List.of("visual-learning", "historical"));
        art106.addReview("Too much reading", 5,"Interesting content but workload was heavy.", List.of("reading-intensive", "time-consuming"));

        this.courses.put(cmpu240.getKey(), cmpu240);
        this.courses.put(cmpu24052.getKey(), cmpu24052);
        this.courses.put(art106.getKey(), art106);
    }

    // looks up the course in the courses map using the provided key
    @Override
    public void onSearchByCourseCode(String courseCode) {
        this.currCourse = courses.get(courseCode);
        if (currCourse != null) {
            ui.updateCourseDisplay(currCourse);
            ui.runReviewMenu(currCourse);
        } else {
            ui.displayError("Course not found: " + courseCode);
        }
    }

    // looks up the course by department
    @Override
    public void onSearchByDepartment(String department) {
        List<Course> deptCourses = courses.values().stream()
                .filter(c -> c.department.equalsIgnoreCase(department))
                .toList();

        if (deptCourses.isEmpty()) {
            ui.displayError("No courses found in " + department + "!");
        } else {
            ui.displayDepartmentCourses(department, deptCourses);
        }
    }

    // adds a new review to the current course and delegates review creation to addReview
    @Override
    public void onAddReview(String header, int score, String message, List<String> tags) {
        if (currCourse != null) {
            currCourse.addReview(header, score, message, tags);
            ui.updateCourseDisplay(currCourse);
        }
    }

    // delegates like addition to addLike and calls to update UI
    @Override
    public void onLikeReview(Course course, Review review) {
        review.addLike();
        // ui.updateCourseDisplay(course); // this might change something : fix later
    }

    // handles application exit
    @Override
    public void onExit() {}
}
