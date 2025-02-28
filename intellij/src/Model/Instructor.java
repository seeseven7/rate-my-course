package Model;

import java.util.List;

public class Instructor {
    String name;
    Course presCourse;
    List<Course> coursesTaught;


    public Instructor(String name) {
        this.name = name;
    }
    
}
