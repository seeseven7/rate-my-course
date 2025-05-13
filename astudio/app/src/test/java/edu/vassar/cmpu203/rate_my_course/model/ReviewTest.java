package edu.vassar.cmpu203.rate_my_course.model;

import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import static org.junit.Assert.*;

import edu.vassar.cmpu203.rate_my_course.controller.model.Review;

public class ReviewTest {

    /**
     * Tests creation of a Review object and its field values.
     */
    @Test
    public void testReviewCreation() {
        List<String> tags = Arrays.asList("challenging", "theoretical");
        Review review = new Review("TestCourse", "TestUser", "Great Course", 9, "Loved the content", tags);

        assertEquals("Great Course", review.header);
        assertEquals(9, review.score);
        assertEquals("Loved the content", review.message);
        assertEquals(2, review.tags.size());
        assertEquals(0, review.likes);
        assertFalse(review.flagged);
    }

    /**
     * Tests toggling likes for a review, including multiple users.
     */
    @Test
    public void testToggleLike() {
        Review review = new Review("TestCourse", "TestUser", "Test", 5, "Test", Arrays.asList("test"));
        String userId1 = "user123";
        String userId2 = "user456";

        // First like
        review.toggleLike(userId1);
        assertEquals(1, review.likes);
        assertTrue(review.likedByUsers.contains(userId1));

        // Second click (unlike)
        review.toggleLike(userId1);
        assertEquals(0, review.likes);
        assertFalse(review.likedByUsers.contains(userId1));

        // Like by two users
        review.toggleLike(userId1);
        review.toggleLike(userId2);
        assertEquals(2, review.likes);
        assertTrue(review.likedByUsers.contains(userId1));
        assertTrue(review.likedByUsers.contains(userId2));
    }

    /**
     * Tests toggling the flagged status of a review.
     */
    @Test
    public void testToggleFlag() {
        Review review = new Review("TestCourse", "TestUser", "Test", 5, "Test", Arrays.asList("test"));

        assertFalse(review.flagged);
        review.toggleFlag();
        assertTrue(review.flagged);
        review.toggleFlag();
        assertFalse(review.flagged);
    }

    /**
     * Tests the toMap and fromMap methods for correct serialization and deserialization.
     */
    @Test
    public void testToMapAndFromMap() {
        List<String> tags = Arrays.asList("fun", "useful");
        Review review = new Review("C203", "alice", "Header", 8, "msg", tags);
        review.toggleLike("bob");
        review.toggleFlag();
        Map<String, Object> map = review.toMap();
        Review restored = Review.fromMap(map);
        assertEquals(review.author, restored.author);
        assertEquals(review.header, restored.header);
        assertEquals(review.score, restored.score);
        assertEquals(review.likes, restored.likes);
        assertEquals(review.flagged, restored.flagged);
        assertEquals(review.message, restored.message);
        assertEquals(review.tags, restored.tags);
        assertEquals(review.likedByUsers, restored.likedByUsers);
        assertEquals(review.getReviewId(), restored.getReviewId());
    }
}
