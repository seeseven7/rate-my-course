package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.util.HashMap;
import java.util.List;

public class User {
    public String username;
    public String password;
    private String school;
    List<Review> userReviews;
    HashMap<Course, Review> reviews;



    public User(String name, String word, String schoolName){
        this.username = name;
        this.password = word;
        this.school = schoolName;
    }


    /**
     * creates a Review object from the provided header, score, message, and tags
     *
     * @param author string representing the author
     * @param header string representing review title
     * @param score int representing score given to course
     * @param message string representing body of review
     * @param tags list of strings representing tags
     */
    public void addUserReview(String author, String header, int score, String message, List<String> tags) {
        Review review = new Review(author, header, score, message, tags);
        this.userReviews.add(review);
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
        return "Username: " + username;
    }

    /**
     * Retrieves the password for the user
     *
     * @return
     */
    public String getPassword(){ return "Password: " + this.password;}

    /**
     * Updates the password of user
     *
     * @param newPassword new password
     * @return returns new password
     */
    public String setPassword(String newPassword) {
        this.password = newPassword;
        return "Password: " + password;
    }

    /**
     * Retrieves school for user
     *
     * @return
     */
    public String getSchool(){ return "School: " + this.school;}

    /**
     * Updates school information
     *
     * @param newSchool new school
     * @return returns new school
     */
    public String setSchool(String newSchool){
        this.school = newSchool;
        return "Username: " + school;
    }
    public String getUserReviews(){
        StringBuilder sb = new StringBuilder();
        if (!userReviews.isEmpty()) {
            sb.append("\n--- User Made Reviews ---\n");
            for (Review review : userReviews) {
                sb.append(review.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    // generates a formatted string representation of the user
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Username: ").append(username).append("\n");
        sb.append("School ").append(school).append("\n");
        if (!userReviews.isEmpty()) {
            sb.append("\n--- User Made Reviews ---\n");
            for (Review review : userReviews) {
                sb.append(review.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}
