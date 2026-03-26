package za.ac.cput.repository;

/* ReviewRepository.java
 * Repository interface for Review
 * Author: Ncebakazi Ndiza 231097379
 * Date: 22 March 2026
 */


import za.ac.cput.domain.Review;

import java.util.List;

public interface ReviewRepository extends IRepository<Review, Long> {
    List<Review> findByTutorProfileId(Long tutorProfileId);
    List<Review> findByStudentId(Long studentId);
    List<Review> findBySessionId(Long sessionId);
    List<Review> findByRating(int rating);
    double getAverageRatingForTutor(Long tutorProfileId);
}
