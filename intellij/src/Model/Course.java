package Model;

import java.util.ArrayList;
import java.util.List;

public class Course {
    String department;
    int courseCode;
    String title;
    String days;
    String time;
    String instructor;
    List<Review> reviews;

    public Course(String department, int courseCode, String title, String days, String time, String instructor) {
        this.department = department;
        this.courseCode = courseCode;
        this.title = title;
        this.days = days;
        this.time = time;
        this.instructor = instructor;
        this.reviews = new ArrayList<>();
    }

    public String getKey (){ return department + "-" + courseCode; }

    public void addReview(String header, String message, List<String> tags) {
        Review review = new Review(header, message, tags);
        this.reviews.add(review);
    }

    public List<Review> getReviews() { return this.reviews; }

    @Override
    public String toString (){
        StringBuilder sb = new StringBuilder();
        sb.append(getKey()).append(": ").append(title).append("\n");
        sb.append("Instructor: ").append(instructor).append("\n");
        sb.append("Schedule: ").append(days).append(" ").append(time).append("\n");
        sb.append("Reviews:\n");
        for (Review review : reviews) {
            sb.append(review.toString()).append("\n");
        }
        return sb.toString();
    }
}
