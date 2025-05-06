package edu.vassar.cmpu203.rate_my_course.controller.model;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class User implements Serializable {
    public String username;
    public AuthKey password; // the authentication key associated with the user
    private String school;
    Map<Course, Review> userReviews;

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
     * Tests whether the provided school matches the user's school.
     *
     * @param school the school to validate against the user's school.
     * @return true if the passwords match, false otherwise.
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
     * Retrieves the password for the user
     *
     * @return
     */
    public String getPassword(){ return this.password.getPassword();}

    /**
     * Updates the password of user
     *
     * @param newPassword new password
     * @return returns new password
     */
    public String setPassword(String newPassword) {
        this.password = new AuthKey(newPassword);
        return password.getPassword();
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
     * Retrieves school for user
     *
     * @return
     */
    public Map<Course, Review> getUserReviews(){ return this.userReviews;}


    /**
     * Generates a formatted string representation of the user
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Username: ").append(username).append("\n");
        sb.append("Password: ").append(password.getPassword()).append("\n");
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
        map.put("user_reviews", this.userReviews);

        return map;
    }

    /**
     * Builds and returns a user from a key-value map with string keys.
     *
     * @return a user containing the same information as the map.
     */
    @NonNull
    public static User fromMap(@NonNull Map<String,Object> map) {
        final User user = new User();

        user.username = (String)map.get("username");
        user.password = AuthKey.fromMap((Map<String, Object>) Objects.requireNonNull(map.get("password")));
        user.school = (String)map.get("school");
        user.userReviews = (Map<Course, Review>)map.get("user_reviews");

        return user;
    }
}
