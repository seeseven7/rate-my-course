package edu.vassar.cmpu203.rate_my_course.model;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

import edu.vassar.cmpu203.rate_my_course.controller.model.Course;

public class CourseTest {

    @Test
    public void testAddReview() {
        Course course = new Course("CMPU", "203", "Software Design", "MWF", "10:30", "Rui Meireles");
        assertEquals(0, course.getReviews().size());

        course.addReview("user1", "Great", 9, "Excellent", List.of("engaging"));
        assertEquals(1, course.getReviews().size());

        // Verify average score calculation
        assertEquals(9.0, course.getAvgScore(), 0.01);

        course.addReview("user2", "Okay", 6, "Decent", List.of("average"));
        assertEquals(7.5, course.getAvgScore(), 0.01);
    }

    @Test
    public void testGetKey() {
        Course course = new Course("CMPU", "203-51", "Software Design", "MWF", "10:30", "Rui Meireles");
        assertEquals("CMPU-203-51", course.getKey());
    }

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

