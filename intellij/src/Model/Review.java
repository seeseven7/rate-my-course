package Model;

import java.util.ArrayList;
import java.util.List;

public class Review {
    int likes;
    boolean flagged;
    String message;
    List<String> tags = new ArrayList<>(10);

    public Review() {
        this.likes = 0;
        this.flagged = false;
        this.message = "";
    }


}
