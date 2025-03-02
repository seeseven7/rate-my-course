package Model;

import java.util.List;

public class Course {
    String department;
    int courseCode;
    String title;
    String days;
    String time;
    String instructor;

    public Course(String department, int courseCode, String title, String days, String time, String instructor) {
        this.department = department;
        this.courseCode = courseCode;
        this.title = title;
        this.days = days;
        this.time = time;
        this.instructor = instructor;
    }

    public String getKey (){ return department + "-" + courseCode; }

    public String toString (){
        return getKey() + ": " + title + "\n" + instructor + "\n" + days + ": " + time;
    }
}
