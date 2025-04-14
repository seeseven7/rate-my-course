package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.util.List;

public class User {
    public String username;
    private String school;
    List<Review> userReviews;



    public User(String name, String schoolName){
        this.username = name;
        this.school = schoolName;
    }


    // creates a Review object from the provided header, message, and tags
    public void addUserReview(String header, int score, String message, List<String> tags) {
        Review review = new Review(header, score, message, tags);
        this.userReviews.add(review);
    }

    public String getUsername(){ return "Username: " + this.username;}
    public String setUsername(String newName) {
        this.username = newName;
        return "Username: " + username;
    }
    public String getSchool(){ return "School: " + this.school;}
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
