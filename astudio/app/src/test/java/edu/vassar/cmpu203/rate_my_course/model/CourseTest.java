package edu.vassar.cmpu203.rate_my_course.model;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;
import edu.vassar.cmpu203.rate_my_course.controller.model.Review;

public class CourseTest {

    /**
     * Tests adding reviews to a course and verifies the contents of the reviews list.
     */
    @Test
    public void testAddReview() {
        Course course = new Course("CMPU", "203", "Software Design", "MWF", "10:30", "Rui Meireles");
        assertEquals(0, course.getReviews().size());

        Review review1 = course.addReview("user1", "Great", 9, "Excellent", List.of("engaging"));
        assertEquals(1, course.getReviews().size());
        assertEquals("user1", review1.author);
        assertEquals("Great", review1.header);
        assertEquals(9, review1.score);
        assertEquals("Excellent", review1.message);
        assertEquals(List.of("engaging"), review1.tags);

        Review review2 = course.addReview("user2", "Okay", 6, "Decent", List.of("average"));
        assertEquals(2, course.getReviews().size());
        assertEquals("user2", review2.author);
        assertEquals("Okay", review2.header);
        assertEquals(6, review2.score);
        assertEquals("Decent", review2.message);
        assertEquals(List.of("average"), review2.tags);
    }

    /**
     * Tests the calculation of average score for a course, including edge cases.
     */
    @Test
    public void testGetAvgScore() {
        Course course = new Course("CMPU", "203", "Software Design", "MWF", "10:30", "Rui Meireles");
        // No reviews
        assertEquals(-1, course.getAvgScore(), 0.01);
        // One review
        course.addReview("user1", "Great", 10, "Excellent", List.of("engaging"));
        assertEquals(10.0, course.getAvgScore(), 0.01);
        // Multiple reviews
        course.addReview("user2", "Okay", 6, "Decent", List.of("average"));
        assertEquals(8.0, course.getAvgScore(), 0.01);
        // Add a review with 0 score
        course.addReview("user3", "Bad", 0, "Terrible", List.of("boring"));
        assertEquals(5.33, course.getAvgScore(), 0.01);
    }

    /**
     * Tests the getKey method for correct course key formatting.
     */
    @Test
    public void testGetKey() {
        Course course = new Course("CMPU", "203-51", "Software Design", "MWF", "10:30", "Rui Meireles");
        assertEquals("CMPU-203-51", course.getKey());
    }

    /**
     * Tests the string representation of a course.
     */
    @Test
    public void testToString() {
        Course course = new Course("CMPU", "203", "Software Design", "MWF", "10:30", "Rui Meireles");
        String expected = "CMPU-203: Software Design\n" +
                "Instructor: Rui Meireles\n" +
                "Average Score: 0.0\n" +
                "Schedule: MWF 10:30\n";
        assertEquals(expected, course.toString());
    }
}

