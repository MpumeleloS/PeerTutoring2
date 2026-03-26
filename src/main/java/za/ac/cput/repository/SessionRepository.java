package za.ac.cput.repository;

/* SessionRepository.java
 * Repository interface for Session
 * Author: [Ndouvhada Thabang ([240232216])
 * Date: 23 March 2026
 */


import za.ac.cput.domain.Session;

import java.time.LocalDateTime;
import java.util.List;

public interface SessionRepository extends IRepository<Session, Long> {
    List<Session> findByTutorProfileId(Long tutorProfileId);
    List<Session> findByStatus(Session.SessionStatus status);
    List<Session> findUpcomingSessions(LocalDateTime from);
    List<Session> findByTopicContaining(String keyword);
}
