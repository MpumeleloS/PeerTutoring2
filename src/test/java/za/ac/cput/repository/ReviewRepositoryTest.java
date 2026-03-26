package za.ac.cput.repository;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Review;
import za.ac.cput.factory.ReviewFactory;
import za.ac.cput.repository.impl.ReviewRepositoryImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ReviewRepositoryTest {

    private static ReviewRepositoryImpl repository;
    private static Review review;

    @BeforeAll
    static void setUp() {
        repository = ReviewRepositoryImpl.getRepository();
        review = ReviewFactory.createReview(
                600L, 501L, 500L, 300L,
                5, "Outstanding tutor!", false);
    }

    @Test
    @Order(1)
    void testCreate() {
        Review created = repository.create(review);
        assertNotNull(created);
        assertEquals(review.getReviewId(), created.getReviewId());
        System.out.println("Created: " + created);
    }

    @Test
    @Order(2)
    void testRead() {
        Optional<Review> read = repository.read(review.getReviewId());
        assertTrue(read.isPresent());
        assertEquals(review.getReviewId(), read.get().getReviewId());
        System.out.println("Read: " + read.get());
    }

    @Test
    @Order(3)
    void testUpdate() {
        Review updated = new Review.Builder()
                .setReviewId(review.getReviewId())
                .setStudentId(review.getStudentId())
                .setSessionId(review.getSessionId())
                .setTutorProfileId(review.getTutorProfileId())
                .setRating(4)
                .setComment("Updated comment")
                .setReviewDate(review.getReviewDate())
                .setAnonymous(true)
                .build();

        Review result = repository.update(updated);
        assertNotNull(result);
        assertEquals(4, result.getRating());
        assertTrue(result.isAnonymous());
        System.out.println("Updated: " + result);
    }

    @Test
    @Order(4)
    void testFindByTutorProfileId() {
        Review review2 = ReviewFactory.createReview(
                601L, 502L, 501L, 300L, 3, "Average", false);
        repository.create(review2);

        List<Review> found = repository.findByTutorProfileId(300L);
        assertTrue(found.size() >= 2);
        System.out.println("Found by tutor profile ID: " + found);
    }

    @Test
    @Order(5)
    void testFindByStudentId() {
        List<Review> found = repository.findByStudentId(501L);
        assertFalse(found.isEmpty());
        System.out.println("Found by student ID: " + found);
    }

    @Test
    @Order(6)
    void testFindByRating() {
        List<Review> found = repository.findByRating(4);
        assertFalse(found.isEmpty());
        System.out.println("Found by rating: " + found);
    }

    @Test
    @Order(7)
    void testGetAverageRatingForTutor() {
        double avg = repository.getAverageRatingForTutor(300L);
        assertTrue(avg >= 0.0);
        System.out.println("Average rating for tutor 300: " + avg);
    }

    @Test
    @Order(8)
    void testGetAll() {
        List<Review> all = repository.getAll();
        assertTrue(all.size() >= 2);
        System.out.println("All reviews: " + all);
    }

    @Test
    @Order(9)
    void testDelete() {
        boolean deleted = repository.delete(review.getReviewId());
        assertTrue(deleted);
        Optional<Review> read = repository.read(review.getReviewId());
        assertFalse(read.isPresent());
        System.out.println("Deleted successfully");
    }
}