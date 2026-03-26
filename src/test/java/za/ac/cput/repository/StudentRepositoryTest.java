/* StudentRepositoryTest.java
 Repository test interface for Student
 Author: Tsebo Moltinate Motsumi
 Student Number: 230074189
 Date: 25 March 2026
 */

package za.ac.cput.repository;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Student;
import za.ac.cput.factory.StudentFactory;
import za.ac.cput.repository.impl.StudentRepositoryImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class StudentRepositoryTest {
    private static StudentRepositoryImpl repository;
    private static Student student;

    @BeforeAll
    static void setUp() {
        repository = StudentRepositoryImpl.getRepository();
        student = StudentFactory.createStudent(
                "Test",
                "Student",
                "test@cput.ac.za",
                "0823456789",
                LocalDate.of(1999, 8, 20)
        );
    }

    @Test
    @Order(1)
    void testCreate() {
        Student created = repository.create(student);
        assertNotNull(created);
        assertEquals(student.getStudentId(), created.getStudentId());
        System.out.println("Created: " + created);
    }

    @Test
    @Order(2)
    void testRead() {
        Optional<Student> read = repository.read(student.getStudentId());
        assertTrue(read.isPresent());
        assertEquals(student.getStudentId(), read.get().getStudentId());
        System.out.println("Read: " + read.get());
    }

    @Test
    @Order(3)
    void testUpdate() {
        Student updated = new Student.Builder()
                .setStudentId(student.getStudentId())
                .setFirstName("Updated")
                .setLastName("Name")
                .setEmail("updated@cput.ac.za")
                .setPhoneNumber(student.getPhoneNumber())
                .setDateOfBirth(student.getDateOfBirth())
                .setRegistrationDate(student.getRegistrationDate())
                .setActive(false)
                .build();

        Student result = repository.update(updated);
        assertNotNull(result);
        assertEquals("Updated", result.getFirstName());
        assertFalse(result.isActive());
        System.out.println("Updated: " + result);
    }

    @Test
    @Order(4)
    void testGetAll() {
        List<Student> all = repository.getAll();
        assertFalse(all.isEmpty());
        System.out.println("All students: " + all);
    }

    @Test
    @Order(5)
    void testFindByLastName() {
        List<Student> found = repository.findByLastName("Name");
        assertFalse(found.isEmpty());
        System.out.println("Found by last name: " + found);
    }

    @Test
    @Order(6)
    void testDelete() {
        boolean deleted = repository.delete(student.getStudentId());
        assertTrue(deleted);
        Optional<Student> read = repository.read(student.getStudentId());
        assertFalse(read.isPresent());
        System.out.println("Deleted successfully");
    }
}