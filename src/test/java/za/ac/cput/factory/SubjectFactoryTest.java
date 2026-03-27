package za.ac.cput.factory;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Subject;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SubjectFactoryTest {

    private static Subject subject1;
    private static Subject subject2;

    @BeforeAll
    static void setUp() {
        // FIXED: Removed Long ID - factory generates it automatically
        // Using 5-parameter method with department
        subject1 = SubjectFactory.createSubject(
                "ADP372S",                                    // code
                "Applications Development Practice 3",          // name
                "Advanced Java programming and software engineering",  // description
                15,                                           // creditHours
                "ICT"                                         // department
        );

        // Using 4-parameter method without department
        subject2 = SubjectFactory.createSubject(
                "PRT362S",                        // code
                "Project 3",                      // name
                "Capstone project development",    // description
                20                                // creditHours
        );
    }

    @Test
    @Order(1)
    @DisplayName("Test creating subject with all attributes including department")
    void testCreateSubjectWithAllAttributes() {
        assertNotNull(subject1);
        assertNotNull(subject1.getSubjectId());  // Auto-generated
        assertEquals("ADP372S", subject1.getCode());
        assertEquals("Applications Development Practice 3", subject1.getName());
        assertEquals("Advanced Java programming and software engineering", subject1.getDescription());
        assertEquals(15, subject1.getCreditHours());
        assertEquals("ICT", subject1.getDepartment());
        System.out.println("Created subject: " + subject1);
    }

    @Test
    @Order(2)
    @DisplayName("Test creating subject without department")
    void testCreateSubjectWithoutDepartment() {
        assertNotNull(subject2);
        assertNotNull(subject2.getSubjectId());
        assertEquals("PRT362S", subject2.getCode());
        assertEquals("Project 3", subject2.getName());
        assertNull(subject2.getDepartment());  // Department not set
        System.out.println("Created subject: " + subject2);
    }

    @Test
    @Order(3)
    @DisplayName("Test factory fails with invalid credit hours")
    void testCreateSubjectInvalidCreditHours() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SubjectFactory.createSubject("INVALID", "Test", "Desc", -5);
        });
        assertEquals("Credit hours must be positive", exception.getMessage());
    }

    @Test
    @Order(4)
    @DisplayName("Test factory fails with zero credit hours")
    void testCreateSubjectZeroCreditHours() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SubjectFactory.createSubject("INVALID", "Test", "Desc", 0);
        });
        assertEquals("Credit hours must be positive", exception.getMessage());
    }

    @Test
    @Order(5)
    @DisplayName("Test factory fails with null code")
    void testCreateSubjectNullCode() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SubjectFactory.createSubject(null, "Test", "Desc", 10);
        });
        assertEquals("Subject code required", exception.getMessage());
    }

    @Test
    @Order(6)
    @DisplayName("Test factory fails with empty code")
    void testCreateSubjectEmptyCode() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SubjectFactory.createSubject("   ", "Test", "Desc", 10);
        });
        assertEquals("Subject code required", exception.getMessage());
    }

    @Test
    @Order(7)
    @DisplayName("Test subject ID is unique")
    void testSubjectIdIsUnique() {
        assertNotEquals(subject1.getSubjectId(), subject2.getSubjectId());
    }

    @Test
    @Order(8)
    @DisplayName("Test code is converted to uppercase")
    void testCodeConvertedToUppercase() {
        Subject subject3 = SubjectFactory.createSubject(
                "mat281s", "Math", "Description", 20, "Mathematics"
        );
        assertEquals("MAT281S", subject3.getCode());
    }
}