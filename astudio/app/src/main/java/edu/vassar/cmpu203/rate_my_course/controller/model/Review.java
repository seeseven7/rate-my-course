package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.util.List;

public class Review {
    String header;
    int score;
    int likes;
    boolean flagged;
    String message;
    List<String> tags;

    public Review(String header, int score, String message, List<String> tags) {
        this.likes = 0;
        this.score = score;
        this.flagged = false;
        this.header = header;
        this.message = message;
        this.tags = tags;
    }

    // increments like count of the review
    public void addLike() {
        this.likes++;
    }

    public void flagReview() {this.flagged = true;}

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
