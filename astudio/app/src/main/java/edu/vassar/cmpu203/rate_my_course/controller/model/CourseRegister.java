package edu.vassar.cmpu203.rate_my_course.controller.model;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CourseRegister implements Serializable {

    private final Map<String, Course> courses;

    /**
     * Constructs an empty course register.
     */
    public CourseRegister(){ this.courses = new HashMap<>();}

    /**
     * Adds a new course to the course register.
     * @param course the course to be added to the course register.
     */
    public void addCourse(String key,Course course){
        this.courses.put(key, course);
    }

    /**
     * Returns a course for the given key
     * @param key the key given to retrieve a course
     */
    public Course getCourse(String key){
        return this.courses.get(key);
    }

    /**
     * Returns a course for the given department
     */
    public List getDeptCourse(String department){
        List<Course> results = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.department.equalsIgnoreCase(department)) {
                results.add(course);
            }
        }
        return results;
    }

    /**
     * Returns a course for the given department and number
     */
    public List getDeptNumCourse(String department, String number){
        List<Course> results = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.department.equalsIgnoreCase(department) &&
                    course.courseCode.startsWith(number + "-")) {
                results.add(course);
            }
        }
        return results;
    }

    /**
     * A helper function intended to find a course based on its id
     *
     * @param courseid the string courseId used to find the course
     */
    public Course getCourseFromID (String courseid){
        Course course1 = new Course();
        for (Course course : courses.values()) {
            if (course.getId().equals(courseid)) {
                course1 = course;
            }
        }
        return course1;
    }


    /**
     * Converts Map<courseId, reviewId> into a Map<Course, Review> for the user class
     *
     * @param stringUserReviews is a map of string, string representing courseids and reviewids respectively
     */
    public Map<Course, Review> convertToUserReviews (Map<String, String> stringUserReviews) {
        Map<Course, Review> userReviews = new HashMap<>();
        for (Map.Entry<String, String> entry : stringUserReviews.entrySet()) {
            String key = entry.getKey();
            String reviewid = entry.getValue();

            Course course = getCourseFromID(key);
            Review review = course.getReviewFromID(reviewid);


            userReviews.put(course, review);
        }
        return userReviews;
    }

    /**
     * Retrieves reviews for course and puts them into map if made by a certain user
     * @param username designation for the user whose reviews are being searched for
     * @return a map of the UserReviews
     */
    public Map getUserReviews(String username){
        Map<Course, Review> userReviews = new HashMap<>();
        for (Course course : courses.values()) {
            for (Review review : course.getReviews()) {
                if (review.author.equals(username)) {
                    userReviews.put(course, review);
                }
            }
        }
        return userReviews;
    }

    /**
     * Returns a list of courses taught by an instructor whose name matches the query (case-insensitive, partial match)
     */
    public List<Course> getCoursesByInstructor(String instructorQuery) {
        List<Course> results = new ArrayList<>();
        String queryLower = instructorQuery.toLowerCase();
        for (Course course : courses.values()) {
            if (course.instructor != null && course.instructor.toLowerCase().contains(queryLower)) {
                results.add(course);
            }
        }
        return results;
    }

    /**
     * Returns a list of courses with the same department, course number (without section), and instructor
     */
    public List<Course> getCoursesBySharedKey(String department, String courseNum, String instructor) {
        List<Course> results = new ArrayList<>();
        for (Course course : courses.values()) {
            if (course.department.equals(department) &&
                course.courseCode.startsWith(courseNum + "-") &&
                course.instructor.equals(instructor)) {
                results.add(course);
            }
        }
        return results;
    }

    /**
     * Creates and returns a textual representation of the ledger.
     *
     * @return a textual representation of the ledger
     */
    @NonNull
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Course> entry : courses.entrySet()) {
            String key = entry.getKey();
            Course value = entry.getValue();
            sb.append(key).append(value.toString()).append("\n-----------------------\n");
        }
        return sb.toString();
    }
}
