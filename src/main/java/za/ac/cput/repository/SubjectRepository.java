package za.ac.cput.repository;

/* SubjectRepository.java
 * Repository interface for Subject
 * Author: Zamabhele Mtshali (230590845)
 * Date: 23 March 2026
 */


import za.ac.cput.domain.Subject;

import java.util.List;

public interface SubjectRepository extends IRepository<Subject, Long> {
    List<Subject> findByDepartment(String department);
    Subject findByCode(String code);
    List<Subject> findByNameContaining(String keyword);
}

