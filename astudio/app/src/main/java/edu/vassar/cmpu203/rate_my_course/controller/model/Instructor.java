package edu.vassar.cmpu203.rate_my_course.controller.model;

import java.io.Serializable;
import java.util.List;

public class Instructor implements Serializable {
    String name;
    List<Course> presCourses;
    List<Course> pastCourses;

    public Instructor(String name) {
        this.name = name;
    }
}
