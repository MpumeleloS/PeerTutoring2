package za.ac.cput.repository;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Subject;
import za.ac.cput.factory.SubjectFactory;
import za.ac.cput.repository.impl.SubjectRepositoryImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SubjectRepositoryTest {

    private static SubjectRepositoryImpl repository;
    private static Subject subject;

    @BeforeAll
    static void setUp() {
        repository = SubjectRepositoryImpl.getRepository();
        subject = SubjectFactory.createSubject(
                "MAT281S",
                "Mathematics 2",
                "Calculus and Linear Algebra",
                20,
                "Mathematics"
        );
    }

    @Test
    @Order(1)
    void testCreate() {
        Subject created = repository.create(subject);
        assertNotNull(created);
        assertEquals(subject.getSubjectId(), created.getSubjectId());
        System.out.println("Created: " + created);
    }

    @Test
    @Order(2)
    void testRead() {
        Optional<Subject> read = repository.read(subject.getSubjectId());
        assertTrue(read.isPresent());
        assertEquals(subject.getSubjectId(), read.get().getSubjectId());
        System.out.println("Read: " + read.get());
    }

    @Test
    @Order(3)
    void testUpdate() {
        Subject updated = new Subject.Builder()
                .setSubjectId(subject.getSubjectId())
                .setCode("MAT281S")
                .setName("Advanced Mathematics 2")
                .setDescription("Updated description")
                .setCreditHours(25)
                .setDepartment("Mathematics")
                .build();

        Subject result = repository.update(updated);
        assertNotNull(result);
        assertEquals("Advanced Mathematics 2", result.getName());
        assertEquals(25, result.getCreditHours());
        System.out.println("Updated: " + result);
    }

    @Test
    @Order(4)
    void testFindByDepartment() {
        List<Subject> found = repository.findByDepartment("Mathematics");
        assertFalse(found.isEmpty());
        System.out.println("Found by department: " + found);
    }

    @Test
    @Order(5)
    void testFindByCode() {
        Subject found = repository.findByCode("MAT281S");
        assertNotNull(found);
        assertEquals(subject.getSubjectId(), found.getSubjectId());
        System.out.println("Found by code: " + found);
    }

    @Test
    @Order(6)
    void testGetAll() {
        List<Subject> all = repository.getAll();
        assertFalse(all.isEmpty());
        System.out.println("All subjects: " + all);
    }

    @Test
    @Order(7)
    void testDelete() {
        boolean deleted = repository.delete(subject.getSubjectId());
        assertTrue(deleted);
        Optional<Subject> read = repository.read(subject.getSubjectId());
        assertFalse(read.isPresent());
        System.out.println("Deleted successfully");
    }
}