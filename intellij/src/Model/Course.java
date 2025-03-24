package Model;

import java.util.ArrayList;
import java.util.List;

public class Course {
    public String department;
    int courseCode;
    public String title;
    String days;
    String time;
    public String instructor;
    List<Review> reviews;

    // initializes a new course object
    public Course(String department, int courseCode, String title, String days, String time, String instructor) {
        this.department = department;
        this.courseCode = courseCode;
        this.title = title;
        this.days = days;
        this.time = time;
        this.instructor = instructor;
        this.reviews = new ArrayList<>();
    }

    // generates a unique identifier for the course
    public String getKey (){ return department + "-" + courseCode; }

    // creates a Review object from the provided header, message, and tags
    public void addReview(String header, String message, List<String> tags) {
        Review review = new Review(header, message, tags);
        this.reviews.add(review);
    }

    // returns the list of reviews for the course
    public List<Review> getReviews() { return this.reviews; }

    // generates a formatted string representation of the course
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey()).append(": ").append(title).append("\n");
        sb.append("Instructor: ").append(instructor).append("\n");
        sb.append("Schedule: ").append(days).append(" ").append(time).append("\n");
        if (!reviews.isEmpty()) {
            sb.append("\n--- Reviews ---\n");
            for (Review review : reviews) {
                sb.append(review.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}
