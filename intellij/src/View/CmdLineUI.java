package View;

import Model.Review;
import Model.Course;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class CmdLineUI implements UserUI {
    private final Scanner iscanner = new Scanner(System.in);
    private final PrintStream ostream = System.out;
    private Listener listener;

    // connects the CmdLineUI to the Controller via the Listener interface
    @Override
    public void setListener(Listener listener) {
        this.listener = listener;
    }

    // run the main menu user interface and handles navigation. split into helper functions for visiblity
    @Override
    public void runMainMenu() {
        ostream.println("Welcome to Rate my Course!");

        boolean running = true;
        while (running) {
            ostream.println("Select a Search Option: Course Code, Department, Exit");
            final String cmd = readInputString();

            switch (cmd.toLowerCase()) {
                case "course code":
                    handleCourseCodeSearch();
                    break;
                case "department":
                    handleDepartmentSearch();
                    break;
                case "exit":
                    if (listener != null) listener.onExit();
                    running = false;
                    break;
                default:
                    ostream.println("Invalid command! Please try again.");
            }
        }
    }

    // handles course code search and navigation
    private void handleCourseCodeSearch() {
        ostream.print("Enter Course Code (e.g., CMPU-240-51): ");
        String code = readInputString();
        if (listener != null) listener.onSearchByCourseCode(code);
    }

    // handles dept search and navigation
    private void handleDepartmentSearch() {
        ostream.print("Enter Department Code (e.g., CMPU): ");
        String dept = readInputString().toUpperCase();
        if (listener != null) listener.onSearchByDepartment(dept);
    }

    // displays the review menu after a course is selected
    @Override
    public void runReviewMenu(Course course) {
        boolean reviewing = true;
        while (reviewing) {
            ostream.println("\nCourse: " + course.getKey() + ", Instructor: " + course.instructor);
            ostream.println("Options:");
            ostream.println("1. See existing reviews");
            ostream.println("2. Write new review");
            ostream.println("3. Back to main menu");

            String choice = readInputString();
            switch (choice) {
                case "1":
                    displayReviews(course);
                    break;
                case "2":
                    writeReview();
                    break;
                case "3":
                    reviewing = false;
                    break;
                default:
                    ostream.println("Invalid choice!");
            }
        }
    }

    // collects review details from the user
    public void writeReview() {
        ostream.print("\nInsert a Header for the Review: ");
        String header = readInputString();

        ostream.print("\nHow would you rate the class out of 10? ");
        int score = readInputInteger();

        ostream.print("What is your Review? ");
        String message = readInputString();

        List<String> tags = new ArrayList<>();
        ostream.print("Insert Tags (comma separated, or 'skip' for no tags): ");
        String tagsInput = readInputString();
        if (!tagsInput.equalsIgnoreCase("skip")) {
            for (String tag : tagsInput.split(",")) {
                tags.add(tag.trim());
            }
        }

        if (listener != null) {
            listener.onAddReview(header, score, message, tags);
            displayStatus("Review added successfully!");  // UI now controls confirmation message
        }
    }

    // handles printing for error messages
    @Override
    public void displayError(String errorMsg) {
        ostream.println("[!] " + errorMsg);
    }

    // handles printing for success messages
    @Override
    public void displayStatus(String statusMsg) {
        ostream.println(statusMsg);
    }

    // displays review for a specific course with review actions
    public void displayReviews(Course course) {
        ostream.println("\n--- Reviews for " + course.getKey() + " ---");
        for (Review review : course.getReviews()) {
            updateReviewDisplay(review);
            displayReviewActions(course, review);
        }
        updateCourseDisplay(course);
    }

    // displays review actions, in this case for likes
    @Override
    public void displayReviewActions(Course course, Review review) {
        ostream.println("Actions: [Like] [Back]");
        String action = readInputString();
        if (action.equalsIgnoreCase("like")) {
            if (listener != null) listener.onLikeReview(course, review);
        }
        // "Back" is handled by loop exit
    }

    // displays courses in selected department
    @Override
    public void displayDepartmentCourses(String department, List<Course> courses) {
        ostream.println("\n--- Courses in " + department + " ---");
        courses.forEach(c -> ostream.println(c.getKey() + ": " + c.title + " - " + c.instructor));

        ostream.print("\nSelect a course to view details (or 'back'): ");
        String choice = readInputString();

        if (!choice.equalsIgnoreCase("back")) {
            if (listener != null) listener.onSearchByCourseCode(choice);
        }
    }

    // displays a single review
    @Override
    public void updateReviewDisplay(Review review) {
        ostream.println(review.toString());
    }

    // displays course details after a review
    @Override
    public void updateCourseDisplay(final Course course) {
        this.ostream.println("~~~ Current Courses ~~~");
        this.ostream.println(course.toString());
    }

    // reads a string from the user (case sensitive)
    private String readInputString() {
        return iscanner.nextLine();
    }

    private int readInputInteger() {
        int retval = 0;
        while (retval <= 0) {
            try {
                retval = Integer.parseInt(this.iscanner.nextLine());
            } catch (NumberFormatException _) { }

            if (retval <= 0 || retval > 10) this.ostream.println("The score must be between the minimum score of 0 and the maximum score of 10. Please try again.");
        }
        return retval;
    }

}
