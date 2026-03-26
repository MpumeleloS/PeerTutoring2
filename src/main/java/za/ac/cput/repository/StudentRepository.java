/* StudentRepository.java
 * Repository interface for Student
 Author: Tsebo Moltinate Motsumi
 Student Number: 230074189
 Date: 22 March 2026
 */

package za.ac.cput.repository;
import za.ac.cput.domain.Student;

import java.util.List;

/**
 * Student-specific repository operations
 */
public interface StudentRepository extends IRepository<Student, Long> {
    List<Student> findByLastName(String lastName);
    List<Student> findByEmail(String email);
    List<Student> findActiveStudents();
}

