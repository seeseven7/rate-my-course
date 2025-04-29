package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Review implements Serializable {
    private static final long serialVersionUID = 1L;
    public String author;
    public String header;
    public String course;
    public int score;
    public int likes;
    public boolean flagged;
    public String message;
    public List<String> tags;
    public Set<String> likedByUsers;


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
}
