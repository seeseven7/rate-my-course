package edu.vassar.cmpu203.rate_my_course.model;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;
import edu.vassar.cmpu203.rate_my_course.controller.model.User;

public class UserTest {
    private User user;
    private Course testCourse;
    private Review testReview;

    @Before
    public void setUp() {
        user = new User("Vassar", "testUser", "password123");
        testCourse = new Course("CMPU", "203", "Test Course", "MWF", "10:30", "Professor");
        testReview = new Review("CMPU-203", "testUser", "Header", 8, "Message", List.of("tag1"));
    }

    /**
     * Tests user creation and getUsername method.
     */
    @Test
    public void testUserCreation() {
        User user = new User("school", "name", "pass");
        assertEquals("name", user.getUsername());
    }

    /**
     * Tests password validation for correct and incorrect passwords.
     */
    @Test
    public void testValidatePassword() {
        assertTrue(user.validatePassword("password123"));
        assertFalse(user.validatePassword("wrongpass"));
    }

    /**
     * Tests school validation for case-insensitive match.
     */
    @Test
    public void testValidateSchool() {
        assertTrue(user.validateSchool("vassar"));
        assertFalse(user.validateSchool("otherSchool"));
    }

    /**
     * Tests setting and getting the username.
     */
    @Test
    public void testSetUsername() {
        String newName = user.setUsername("newUser");
        assertEquals("newUser", newName);
        assertEquals("newUser", user.getUsername());
    }

    /**
     * Tests setting and getting the school.
     */
    @Test
    public void testSetSchool() {
        String newSchool = user.setSchool("Harvard");
        assertEquals("Harvard", newSchool);
        assertTrue(user.validateSchool("harvard"));
    }

    /**
     * Tests adding and retrieving user reviews.
     */
    @Test
    public void testAddUserReviewAndGetUserReviews() {
        user.addUserReview(testCourse, testReview);
        Map<Course, Review> reviews = user.getUserReviews();
        assertTrue(reviews.containsKey(testCourse));
        assertEquals(testReview, reviews.get(testCourse));
    }

    /**
     * Tests deleting a user review.
     */
    @Test
    public void testDeleteUserReview() {
        user.addUserReview(testCourse, testReview);
        assertTrue(user.deleteUserReview(testReview));
        assertFalse(user.getUserReviews().containsKey(testCourse));
        // Deleting again should return false
        assertFalse(user.deleteUserReview(testReview));
    }

    /**
     * Tests getting the user review ID for a review.
     */
    @Test
    public void testGetUserReviewId() {
        user.addUserReview(testCourse, testReview);
        String id = user.getUserReviewId(testReview);
        assertEquals(testCourse.getId(), id);
    }

    /**
     * Tests getting string user reviews after adding a review.
     */
    @Test
    public void testGetStringUserReviews() {
        user.addUserReview(testCourse, testReview);
        user.toMap(); // will update stringUserReviews
        Map<String, String> stringReviews = user.getStringUserReviews();
        assertNotNull(stringReviews);
        assertFalse(stringReviews.isEmpty());
    }
}