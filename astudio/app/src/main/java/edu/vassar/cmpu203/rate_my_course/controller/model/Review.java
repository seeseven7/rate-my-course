package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.io.Serializable;
import java.util.List;

public class Review implements Serializable {
    private static final long serialVersionUID = 1L;
    public String author;
    public String header;
    public int score;
    public int likes;
    boolean flagged;
    public String message;
    public List<String> tags;

    public Review(String author, String header, int score, String message, List<String> tags) {
        this.author = author;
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
