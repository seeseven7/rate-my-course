package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    public String department;
    public String courseCode;
    public String title;
    String days;
    String time;
    public String instructor;
    List<Review> reviews;
    float avgScore;

    /**
     * Initializes a new course object
     *
     * @param department
     * @param courseCode
     * @param title
     * @param days
     * @param time
     * @param instructor
     */
    public Course(String department, String courseCode, String title, String days, String time, String instructor) {
        this.department = department;
        this.courseCode = courseCode;
        this.title = title;
        this.days = days;
        this.time = time;
        this.instructor = instructor;
        this.reviews = new ArrayList<>();
    }

    /**
     * Generates a unique identifier for the course
     *
     * @return
     */
    public String getKey (){ return department + "-" + courseCode; }

    /**
     * Creates a Review object from the provided header, message, and tags
     *
     * @param author
     * @param header
     * @param score
     * @param message
     * @param tags
     */
    public Review addReview(String author, String header, int score, String message, List<String> tags) {
        Review review = new Review(getKey(), author, header, score, message, tags);
        this.reviews.add(review);
        setAvgScore();
        return review;
    }

    /**
     * Returns the list of reviews for the course
     * 
     * @return
     */
    public List<Review> getReviews() { return this.reviews; }

    public String getTitle() {
        return this.title;
    }

    public String getInstructor() {
        return this.instructor;
    }

    public float getAvgScore() {
        return this.avgScore;
    }

    /**
     * Updates the Average Score attribute of the course
     */
    public void setAvgScore (){
        double total = 0;
        double numberReviews = 0;
        for (Review review : reviews){
            total += review.score;
            numberReviews ++;
        }
        this.avgScore = (float) (total / numberReviews);
    }

    /**
     * Generates a formatted string representation of the course
     * @return
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey()).append(": ").append(title).append("\n");
        sb.append("Instructor: ").append(instructor).append("\n");
        sb.append("Average Score: ").append(avgScore).append("\n");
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
