package za.ac.cput.factory;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Review;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ReviewFactoryTest {

    private static Review review1;
    private static Review review2;

    @BeforeAll
    static void setUp() {
        // Full parameters including isAnonymous
        review1 = ReviewFactory.createReview(
                1L,                                           // reviewId
                101L,                                         // studentId
                1L,                                           // sessionId
                1L,                                           // tutorProfileId
                5,                                            // rating
                "Excellent tutor! Very knowledgeable and patient.",  // comment
                false                                         // isAnonymous
        );

        // Minimal parameters (isAnonymous defaults to false)
        review2 = ReviewFactory.createReview(
                2L,                                           // reviewId
                102L,                                         // studentId
                2L,                                           // sessionId
                2L,                                           // tutorProfileId
                4,                                            // rating
                "Good session, learned a lot"                 // comment
        );
    }

    @Test
    @Order(1)
    @DisplayName("Test creating review with all attributes")
    void testCreateReviewWithAllAttributes() {
        assertNotNull(review1);
        assertEquals(1L, review1.getReviewId());
        assertEquals(101L, review1.getStudentId());
        assertEquals(1L, review1.getSessionId());
        assertEquals(1L, review1.getTutorProfileId());
        assertEquals(5, review1.getRating());
        assertEquals("Excellent tutor! Very knowledgeable and patient.", review1.getComment());
        assertFalse(review1.isAnonymous());
        assertNotNull(review1.getReviewDate());  // Auto-set
        System.out.println("Created review: " + review1);
    }

    @Test
    @Order(2)
    @DisplayName("Test creating review with minimal attributes (default not anonymous)")
    void testCreateReviewDefaultNotAnonymous() {
        assertNotNull(review2);
        assertEquals(2L, review2.getReviewId());
        assertEquals(4, review2.getRating());
        assertFalse(review2.isAnonymous());  // Default false
        assertNotNull(review2.getReviewDate());
        System.out.println("Created review: " + review2);
    }

    @Test
    @Order(3)
    @DisplayName("Test factory fails with rating too high")
    void testCreateReviewInvalidRatingTooHigh() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ReviewFactory.createReview(
                    3L, 103L, 1L, 1L, 6, "Invalid rating");
        });
        assertEquals("Rating must be between 1 and 5", exception.getMessage());
    }

    @Test
    @Order(4)
    @DisplayName("Test factory fails with rating too low")
    void testCreateReviewInvalidRatingTooLow() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ReviewFactory.createReview(
                    3L, 103L, 1L, 1L, 0, "Invalid rating");
        });
        assertEquals("Rating must be between 1 and 5", exception.getMessage());
    }

    @Test
    @Order(5)
    @DisplayName("Test factory fails with null tutor profile ID")
    void testCreateReviewNullTutorProfileId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ReviewFactory.createReview(
                    3L, 103L, 1L, null, 3, "Test");
        });
        assertEquals("Tutor Profile ID required", exception.getMessage());
    }

    @Test
    @Order(6)
    @DisplayName("Test factory fails with null review ID")
    void testCreateReviewNullReviewId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            ReviewFactory.createReview(
                    null, 103L, 1L, 1L, 3, "Test");
        });
        assertEquals("Review ID required", exception.getMessage());
    }

    @Test
    @Order(7)
    @DisplayName("Test review equality based on ID")
    void testReviewEquality() {
        Review review3 = ReviewFactory.createReview(
                1L, 999L, 999L, 999L, 1, "Different", true);
        assertEquals(review1, review3);  // Same ID = equal
    }
}