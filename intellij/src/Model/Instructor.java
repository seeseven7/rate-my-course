package Model;

import java.util.List;

public class Instructor {
    String name;
    List<Course> presCourses;
    List<Course> pastCourses;


    public Instructor(String name) {
        this.name = name;
    }

}
