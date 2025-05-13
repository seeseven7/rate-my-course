package edu.vassar.cmpu203.rate_my_course.controller.model;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    public String department;
    public String courseCode;
    public String title;
    public String days;
    public String time;
    public String instructor;
    public List<Review> reviews = new ArrayList<>();
    double avgScore;

    /**
     * Empty Constructor
     */
    public Course() {}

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
        this.avgScore = 0;
    }

    /**
     * Generates a unique identifier for the course
     *
     * @return
     */
    public String getKey (){ return department + "-" + courseCode; }

    /**
     * Gets course key and the instructor
     *
     * @return
     */
    public String getId (){ return getKey() + ", " + instructor; }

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
     * Deletes a review from the reviews list
     *
     * @param review is the review to be deleted
     * @return
     */
    public boolean deleteCourseReview (Review review){
        for (Review r : reviews){
            if (r == review) {
                this.reviews.remove(r);
                if (reviews == null)
                    this.reviews = new ArrayList<>();
                return true;
            }
        }
        return false;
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

    public double getAvgScore() {
        if (this.reviews == null || this.reviews.isEmpty()) {
            return -1;
        }
        return this.avgScore;
    }

    /**
     * Updates the Average Score attribute of the course
     */
    public void setAvgScore (){
        double total = 0;
        double numberReviews = 0;
        if (reviews.isEmpty()){
            this.avgScore = 0;
        }
        else{
            for (Review review : reviews){
                total += review.score;
                numberReviews ++;
            }
            this.avgScore = (double) (total / numberReviews);
        }

    }

    /**
     * A helper function intended to find a review based on its id
     *
     * @param reviewid the string reviewid used to find the course
     */
    public Review getReviewFromID (String reviewid){
        Review review1 = new Review();
        for (Review review : reviews) {
            if (review.getCourseAndReviewId().equals(reviewid)) {
                review1 = review;
            }
        }
        return review1;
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

    /**
     * Converts sale into key-value map with string keys.
     *
     * @return a map representation of the sale.
     */
    @NonNull
    public Map<String, Object> toMap() {
        Map<String,Object> map = new HashMap<>();

        map.put("department", this. department);
        map.put("courseCode", this.courseCode);
        map.put("title", this.title);
        map.put("days", this.days);
        map.put("time", this.time);
        map.put("instructor", this.instructor);
        map.put("average_score", this.avgScore);

        List<Map<String,Object>> courseReviews = new LinkedList<>();
        for (Review r: this.reviews)
            courseReviews.add(r.toMap());
        map.put("reviews", courseReviews);

        return map;
    }

    /**
     * Builds and returns a sale from a key-value map with string keys.
     *
     * @return a sale containing the same information as the map.
     */
    @NonNull
    public static Course fromMap(@NonNull Map<String,Object> map) {
        final Course course = new Course();

        course.department = (String)map.get("department");
        course.courseCode = (String)map.get("courseCode");
        course.title = (String)map.get("title");
        course.days = (String)map.get("days");
        course.time = (String)map.get("time");
        course.instructor = (String)map.get("instructor");
        course.avgScore = ((Number) Objects.requireNonNull(map.get("average_score"))).doubleValue();
        Object reviewsObj = map.get("reviews");
        // defensive check, ensures every item in reviews is a map
        if (reviewsObj instanceof List<?>) {
            for (Object r : (List<?>) reviewsObj) {
                if (r instanceof Map) {
                    // noinspection unchecked
                    course.reviews.add(Review.fromMap((Map<String, Object>) r));
                } else {
                    // could log or handle the error
                }
            }
        }
        return course;
    }

    public String getSharedKey() {
        String courseNum = courseCode.split("-")[0];
        return department + "-" + courseNum + "," + instructor;
    }
}
