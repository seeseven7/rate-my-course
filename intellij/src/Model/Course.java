package Model;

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

    public String getKey (String department, int courseCode){ return department + "_" + courseCode; }

    


}
