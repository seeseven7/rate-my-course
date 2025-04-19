package edu.vassar.cmpu203.rate_my_course.model;

import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;

import edu.vassar.cmpu203.rate_my_course.controller.model.Review;

public class ReviewTest {

    @Test
    public void testReviewCreation() {
        List<String> tags = Arrays.asList("challenging", "theoretical");
        Review review = new Review("Test", "Great Course", 9, "Loved the content", tags);

        assertEquals("Great Course", review.header);
        assertEquals(9, review.score);
        assertEquals("Loved the content", review.message);
        assertEquals(2, review.tags.size());
        assertEquals(0, review.likes);
        assertFalse(review.flagged);
    }

    @Test
    public void testToggleLike() {
        Review review = new Review("Test", "Test", 5, "Test", Arrays.asList("test"));
        String userId = "user123";

        // First like
        review.toggleLike(userId);
        assertEquals(1, review.likes);
        assertTrue(review.likedByUsers.contains(userId));

        // Second click (unlike)
        review.toggleLike(userId);
        assertEquals(0, review.likes);
        assertFalse(review.likedByUsers.contains(userId));
    }

    @Test
    public void testToggleFlag() {
        Review review = new Review("Test", "Test", 5, "Test", Arrays.asList("test"));

        assertFalse(review.flagged);
        review.toggleFlag();
        assertTrue(review.flagged);
        review.toggleFlag();
        assertFalse(review.flagged);
    }
}
