package edu.vassar.cmpu203.rate_my_course.model;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;

public class UserTest {
    private User user;
    private Course testCourse;

    @Before
    public void setUp() {
        user = new User("testUser", "password123", "Vassar");
        testCourse = new Course("CMPU", "203", "Test Course", "MWF", "10:30", "Professor");
    }

    @Test
    public void testUserCreation() {
        User user = new User("name", "pass", "school");
        assertEquals("name", user.getUsername());
    }

    // getUserReviews is essential for testing here but it's in the controller and I'm not quite sure
    // how to work around that
}