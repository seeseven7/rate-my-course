package edu.vassar.cmpu203.rate_my_course.controller.model;


import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class Review implements Serializable {
    private static final long serialVersionUID = 1L;
    public String author;
    private UUID reviewId;
    public String header;
    public String course;
    public int score;
    public int likes;
    public boolean flagged;
    public String message;
    public List<String> tags;
    public Set<String> likedByUsers;

    /**
     * Empty Constructor
     */
    public Review() {}

    /**
     * Initialize a new review object
     * @param courseid string id for course
     * @param author is the author of the post
     * @param header is the headline for post
     * @param score is the rating for the course and professor combination
     * @param message is the body of the post
     * @param tags is a list of strings representing tags
     */
    public Review(String courseid, String author, String header, int score, String message, List<String> tags) {
        this.author = author;
        this.likes = 0;
        this.score = score;
        this.flagged = false;
        this.likedByUsers = new HashSet<>();
        this.header = header;
        this.message = message;
        this.tags = tags;
        this.course = courseid;
        this.reviewId = UUID.randomUUID();
    }

    /**
     * Returns the reviewId
     */
    public String getReviewId () {
        return String.valueOf(this.reviewId);
    }

    /**
     * Returns the reviewId combined with the courseID
     */
    public String getCourseAndReviewId () {
        return this.course + ", " + this.reviewId;
    }

    /**
     * Returns the reviewId combined with the courseID
     */
    public String getAuthor () {
        return this.author;
    }

    /**
     * Increments like count of the review; also a toggle
     * @param userId
     */
    public void toggleLike(String userId) {
        if (likedByUsers.contains(userId)) {
            likes--;
            likedByUsers.remove(userId);
        } else {
            likes++;
            likedByUsers.add(userId);
        }
    }

    /**
     * Toggles flag of the review
     */
    public void toggleFlag() {
        flagged = !flagged;
    }

    @Override
    public String toString() {
        return "-----------------------\n"
                + header + "\n"
                + score + "\n"
                + message + "\n\n " +
                "Tags:" + tags + "Likes: " + likes
                + "-----------------------\n";
    }

    /**
     * Converts the review into key-value map with string keys.
     *
     * @return a map representation of the review.
     */
    @NonNull
    public Map<String, Object> toMap() {
        Map<String,Object> map = new HashMap<>();

        map.put("author", this.author);
        map.put("course", this.course);
        map.put("header", this.header);
        map.put("score", this.score);
        map.put("likes", this.likes);
        map.put("flagged", this.flagged);
        map.put("message", this.message);
        map.put("tags", this.tags);
        map.put("liked_by_users", new ArrayList<>(this.likedByUsers));
        map.put("reviewId", this.reviewId != null ? this.reviewId.toString() : null);

        return map;
    }

    /**
     * Builds and returns a return from a key-value map with string keys.
     *
     * @return a review containing the same information as the map.
     */
    @NonNull
    public static Review fromMap(Map<String,Object> map) {
        String author = (String) map.get("author");
        String header = (String) map.get("header");
        String course = (String) map.get("course");
        int score = ((Number) map.get("score")).intValue();
        int likes = ((Number) map.get("likes")).intValue();
        boolean flagged = (boolean) map.get("flagged");
        String message = (String) map.get("message");
        List<String> tags = (List<String>) map.get("tags");
        List<String> likedByUsersList = (List<String>) map.get("liked_by_users");
        Set<String> likedByUsers = likedByUsersList != null ? new HashSet<>(likedByUsersList) : new HashSet<>();
        String reviewIdStr = (String) map.get("reviewId");
        Review review = new Review(course, author, header, score, message, tags);
        review.likes = likes;
        review.flagged = flagged;
        review.likedByUsers = likedByUsers;
        // reviewId is now stored in firestore correctly!!
        if (reviewIdStr != null) {
            review.reviewId = java.util.UUID.fromString(reviewIdStr);
        }
        return review;
    }

}
