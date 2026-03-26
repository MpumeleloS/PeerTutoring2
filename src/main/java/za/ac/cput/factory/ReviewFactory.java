package za.ac.cput.factory;
/* ReviewRepository.java
 * Repository interface for Review
 * Author: Ncebakazi Ndiza 231097379
 * Date: 22 March 2026
 */
import za.ac.cput.domain.Review;

import java.time.LocalDateTime;

public class ReviewFactory {

    public static Review createReview(Long reviewId, Long studentId, Long sessionId,
                                      Long tutorProfileId, int rating, String comment,
                                      boolean isAnonymous) {
        return new Review.Builder()
                .setReviewId(reviewId)
                .setStudentId(studentId)
                .setSessionId(sessionId)
                .setTutorProfileId(tutorProfileId)
                .setRating(rating)
                .setComment(comment)
                .setReviewDate(LocalDateTime.now())
                .setAnonymous(isAnonymous)
                .build();
    }

    public static Review createReview(Long reviewId, Long studentId, Long sessionId,
                                      Long tutorProfileId, int rating, String comment) {
        return createReview(reviewId, studentId, sessionId, tutorProfileId, rating, comment, false);
    }
}