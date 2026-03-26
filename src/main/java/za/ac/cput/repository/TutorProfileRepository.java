package za.ac.cput.repository;

/* TutorProfileRepository.java
 * Repository interface for TutorProfile
 * Author: Rose Molakeng (231173164)
 * Date: 23 March 2026
 */


import za.ac.cput.domain.TutorProfile;

import java.math.BigDecimal;
import java.util.List;

public interface TutorProfileRepository extends IRepository<TutorProfile, Long> {
    List<TutorProfile> findBySubjectId(Long subjectId);

    List<TutorProfile> findByStudentId(Long studentId);

    List<TutorProfile> findAvailableTutors();

    List<TutorProfile> findByHourlyRateLessThan(BigDecimal maxRate);
}
