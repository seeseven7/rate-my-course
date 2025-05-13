package edu.vassar.cmpu203.rate_my_course.model;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.CourseRegister;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import java.util.Map;
import static org.junit.Assert.*;

public class CourseRegisterTest {
    private CourseRegister register;
    private Course course1, course2, course3;

    @Before
    public void setUp() {
        register = new CourseRegister();
        course1 = new Course("CMPU", "203-51", "Software Design", "MWF", "10:30-11:45", "Rui Meireles");
        course2 = new Course("CMPU", "240-51", "Theory of Computation", "TR", "13:00-14:15", "John Doe");
        course3 = new Course("MATH", "125-51", "Calculus 1", "MWF", "09:00-09:50", "Jane Smith");
        register.addCourse(course1.getKey(), course1);
        register.addCourse(course2.getKey(), course2);
        register.addCourse(course3.getKey(), course3);
    }

    /**
     * Tests adding and retrieving a course by key.
     */
    @Test
    public void testAddAndGetCourse() {
        assertEquals(course1, register.getCourse(course1.getKey()));
        assertEquals(course2, register.getCourse(course2.getKey()));
    }

    /**
     * Tests retrieving courses by department.
     */
    @Test
    public void testGetDeptCourse() {
        List<Course> cmpuCourses = register.getDeptCourse("CMPU");
        assertTrue(cmpuCourses.contains(course1));
        assertTrue(cmpuCourses.contains(course2));
        assertFalse(cmpuCourses.contains(course3));
    }

    /**
     * Tests retrieving courses by department and number.
     */
    @Test
    public void testGetDeptNumCourse() {
        List<Course> cmpu203 = register.getDeptNumCourse("CMPU", "203");
        assertTrue(cmpu203.contains(course1));
        assertFalse(cmpu203.contains(course2));
    }

    /**
     * Tests finding a course by its ID.
     */
    @Test
    public void testGetCourseFromID() {
        String id = course1.getId();
        Course found = register.getCourseFromID(id);
        assertEquals(course1, found);
    }

    /**
     * Tests converting string user reviews to a map of Course to Review.
     */
    @Test
    public void testConvertToUserReviews() {
        Review review = course1.addReview("user", "header", 8, "msg", List.of("tag"));
        Map<String, String> stringReviews = Map.of(course1.getId(), review.getCourseAndReviewId());
        Map<Course, Review> userReviews = register.convertToUserReviews(stringReviews);
        assertTrue(userReviews.containsKey(course1));
        assertEquals(review, userReviews.get(course1));
    }

    /**
     * Tests retrieving user reviews for a specific username.
     */
    @Test
    public void testGetUserReviews() {
        Review review = course2.addReview("alice", "header", 7, "msg", List.of("tag"));
        Map<Course, Review> userReviews = register.getUserReviews("alice");
        assertTrue(userReviews.containsKey(course2));
        assertEquals(review, userReviews.get(course2));
    }

    /**
     * Tests retrieving courses by instructor name (case-insensitive, partial match).
     */
    @Test
    public void testGetCoursesByInstructor() {
        List<Course> results = register.getCoursesByInstructor("rui");
        assertTrue(results.contains(course1));
        assertFalse(results.contains(course2));
    }

    /**
     * Tests retrieving courses by shared key (department, course number, instructor).
     */
    @Test
    public void testGetCoursesBySharedKey() {
        List<Course> results = register.getCoursesBySharedKey("CMPU", "203", "Rui Meireles");
        assertTrue(results.contains(course1));
        assertFalse(results.contains(course2));
    }

    /**
     * Tests the string representation of the course register.
     */
    @Test
    public void testToString() {
        String str = register.toString();
        assertTrue(str.contains("CMPU-203-51"));
        assertTrue(str.contains("Software Design"));
        assertTrue(str.contains("MATH-125-51"));
    }
} 