package edu.vassar.cmpu203.rate_my_course.controller.model;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class User implements Serializable {
    public String username;
    public AuthKey password; // the authentication key associated with the user
    private String school;
    private Map<Course, Review> userReviews;
    public Map<String, String> stringUserReviews;

    /**
     * Empty Constructor
     */
    public User() {}

    /**
     * Creates a user with the provided username and password.
     *
     * @param name the user's username.
     * @param word the user's password.
     * @param schoolName the user's school.
     */
    public User(String schoolName, String name, String word){
        this.username = name;
        this.password = new AuthKey(word);
        this.school = schoolName;
        this.userReviews = new HashMap<>();
        this.stringUserReviews = new HashMap<>();
    }

    /**
     * creates a Review object from the provided header, score, message, and tags
     *
     * @param course a course
     * @param review is the review being added to the course
     *
     */
    public void addUserReview(Course course, Review review) {
        this.userReviews.put(course, review);
    }

    /**
     * Tests whether the provided password matches the user's password.
     *
     * @param password the password to validate against the user's password.
     * @return true if the passwords match, false otherwise.
     */
    public boolean validatePassword(@NonNull String password){
        return this.password.validatePassword(password);
    }

    /**
     * Returns true if the provided school matches the user's school (case-insensitive).
     *
     * @param school the school to validate
     * @return true if the schools match, false otherwise
     */
    public boolean validateSchool(@NonNull String school){
        return this.school.equalsIgnoreCase(school);
    }

    /**
     * Retrieves username of user
     *
     * @return string representing username of user
     */
    public String getUsername(){ return this.username;}

    /**
     * Sets username for user
     *
     * @param newName pass in new username and updates user one
     * @return returns the new username
     */
    public String setUsername(String newName) {
        this.username = newName;
        return username;
    }

    /**
     * Retrieves username of user
     *
     * @return string representing username of user
     */
    public String getAuthKey(){ return this.password.toString();}

    /**
     * Sets Auth Key for user
     *
     * @param password pass in new password and updates user auth key
     * @return returns the new auth key
     */
    public String setAuthKey(String password) {
        AuthKey authKey = new AuthKey(password);
        this.password = authKey;
        return password;
    }

    /**
     * Retrieves school for user
     *
     * @return
     */
    public String getSchool(){ return this.school;}

    /**
     * Updates school information
     *
     * @param newSchool new school
     * @return returns new school
     */
    public String setSchool(String newSchool){
        this.school = newSchool;
        return school;
    }

    /**
     * Retrieves user reviews for user
     *
     * @return
     */
    public Map<Course, Review> getUserReviews(){ return this.userReviews;}

    /**
     * Updates userReviews information
     *
     * @param newUserReviews updates user review information
     */
    public void setUserReviews(Map<Course, Review> newUserReviews){
        this.userReviews = newUserReviews;
    }

    /**
     * Transform user reviews into a map of CourseIds, ReviewIds
     *
     * @return a map of the course, review map, converted to string values
     */
    private Map<String, String> convertToStringReviews () {
        for (Map.Entry<Course, Review> entry : userReviews.entrySet()) {
            Course key = entry.getKey();
            Review review = entry.getValue();
            String reviewid = key.getKey() + ", " + review.getReviewId();

            stringUserReviews.put(key.getId(), reviewid);
        }
        return stringUserReviews;
    }

    /**
     * Retrieves stringUserReviews
     */
    public Map<String, String> getStringUserReviews() { return this.stringUserReviews;}

    /**
     * Get the course Id and review id for a review in userReviews
     *
     * @param review the review within the userReviews being searched for.
     * @return true if the review was removed, false if the review was invalid
     */
    public String getUserReviewId(Review review) {
        String courseid = "";
        for (Map.Entry<Course, Review> entry : userReviews.entrySet()) {
            Course key = entry.getKey();
            Review value = entry.getValue();

            if (value == review){
                courseid = key.getId();
            }
        }

        return courseid;
    }

    /**
     * Removes a review from the userReviews
     *
     * @param review the review within the userReviews to be deleted.
     * @return true if the review was removed, false if the review was invalid
     */
    public boolean deleteUserReview(Review review) {
        for (Map.Entry<Course, Review> entry : userReviews.entrySet()) {
            Course key = entry.getKey();
            Review value = entry.getValue();

            if (value.equals(review)){
                this.userReviews.remove(key, value);
                String reviewid = key.getKey() + ", " + review.getReviewId();
                this.stringUserReviews.remove(key.getId(), reviewid);
                return true;
            }
        }

        return false;
    }


    /**
     * Returns a string representation of the user, including username, authentication key, school, and reviews.
     *
     * @return a formatted string representation of the user
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Username: ").append(username).append("\n");
        sb.append("Authentication Key: ").append(password.toString()).append("\n");
        sb.append("School ").append(school).append("\n");
        if (!userReviews.isEmpty()) {
            sb.append("\n--- User Made Reviews ---\n");
            for (Map.Entry<Course, Review> entry : userReviews.entrySet()) {
                Course key = entry.getKey();
                Review review = entry.getValue();
                sb.append("Course: ").append(key.getKey()).append("\n").append(review.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    // Have course refernce like original. Then when saving to firebase transform them
    // into ids for course and ids for review. So would be Map<String, String>.
    // Then with courseRegister, have get method that takes in an id and returns a course
    // So transformation to ids then back into actual references.


    /**
     * Converts user into key-value map with string keys.
     *
     * @return a map representation of the user.
     */
    @NonNull
    public Map<String, Object> toMap() {
        Map<String,Object> map = new HashMap<>();

        map.put("username", this.username);
        map.put("password", this.password.toMap());
        map.put("school", this.school);
        map.put("user_reviews", convertToStringReviews());

        return map;
    }

    /**
     * Builds and returns a user from a key-value map with string keys.
     *
     * @param map the map containing user data
     * @return a user containing the same information as the map
     */
    @NonNull
    public static User fromMap(@NonNull Map<String,Object> map) {
        final User user = new User();

        user.username = (String)map.get("username");
        user.password = AuthKey.fromMap((Map<String, Object>) Objects.requireNonNull(map.get("password")));
        user.school = (String)map.get("school");
        user.stringUserReviews = (Map<String, String>)map.get("user_reviews");

        return user;
    }
}
