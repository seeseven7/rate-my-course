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


    public CmdLineUI() { }

    @Override
    public void setListener(Listener listener) { this.listener = listener; }

    // Runs the main menu User Interface.
    @Override
    public void runMainMenu() {
        this.ostream.println("Welcome to Rate my Course!");

        boolean running = true;
        while (running) {
            this.ostream.println("Select a Search Options: Department, Course Code, Exit");
            final String cmd = this.readInputString();

            switch (cmd) {
                case "Department":
                    break;
                case "CourseCode":
                    break;
                case "Exit":
                    running = false;
                    break;
                default:
                    this.ostream.println("Invalid command! Please try again.");
            }
        }
        this.ostream.println("Goodbye!");
    }

    // Updates display to reflect contents of the review as an argument.
    @Override
    public void updateReviewDisplay(final Review review) {
        this.ostream.println("~~~ Current Reviews ~~~");
        this.ostream.println(review.toString());
    }

    @Override
    public void updateCourseDisplay(final Course course) {
        this.ostream.println("~~~ Current Courses ~~~");
        this.ostream.println(course.toString());
    }

    /**
     * Reads a string from the user.
     *
     * @return the string read
     */
    private String readInputString() { return this.iscanner.nextLine().toLowerCase(Locale.ROOT); }

    public void writeReview() {
        this.ostream.println();
        final String reviewHead = this.readInputString();

        this.ostream.println();
        final String reviewMessage = this.readInputString();

        List<String> tags = new ArrayList<>(20);
        while (tags.size() <= 20) {
            this.ostream.println();
            final String reviewTags = this.readInputString();
            tags.add(reviewTags);
            if (reviewTags.isEmpty()){
                break;
            }
        }
        if (listener != null) this.listener.onAddReview(reviewHead, reviewMessage, tags);
    }


}
