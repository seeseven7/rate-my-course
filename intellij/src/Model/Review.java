package Model;

import java.util.ArrayList;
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

    public void addLike() {
        this.likes++;
    }

    public void flagReview() {this.flagged = true;}

    public void addTag(String tag){
        if (tags.size() < 20) {
            tags.add(tag);
        }
        else{
            System.out.println("A Review cannot have more than 20 tags");
        }
    }

    public void setMessage(String m){message = m;}

    public void setHeader(String h){header = h;}

    @Override
    public String toString() {
        return "-----------------------\n"
                + header + "\n"
                + message + "\n\n " +
                "Tags:" + tags + "Likes: " + likes
                + "-----------------------\n";
    }
}
