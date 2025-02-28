package Model;

import java.util.ArrayList;
import java.util.List;

public class Review {
    int likes;
    boolean flagged;
    String message;
    List<String> tags = new ArrayList<>(20);

    public Review() {
        this.likes = 0;
        this.flagged = false;
        this.message = "";
    }


    public void addLikes() {this.likes++;}

    public void setFlagged(boolean flag) {
        this.flagged = flag;
    }

    public void addTag(String tag){
        if (tags.size() < 20) {
            tags.add(tag);
        }
        else{
            System.out.println("A Review cannot have more than 20 tags");
        }
    }

    public void setMessage(String m){message = m;}

    @Override
    public String toString() {
        return message + "\n\n Tags:" + tags;
    }
}
