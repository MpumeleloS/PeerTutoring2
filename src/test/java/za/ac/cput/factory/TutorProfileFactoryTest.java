package za.ac.cput.factory;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.TutorProfile;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class TutorProfileFactoryTest {

    private static TutorProfile profile1;
    private static TutorProfile profile2;

    @BeforeAll
    static void setUp() {
        // Using full 7-parameter method
        profile1 = TutorProfileFactory.createTutorProfile(
                1L,                                           // profileId
                101L,                                         // studentId
                1L,                                           // subjectId
                "Experienced Java tutor with 5 years experience",  // bio
                new BigDecimal("150.00"),                     // hourlyRate
                5,                                            // yearsExperience
                "BSc Computer Science, Oracle Certified"      // qualifications
        );

        // Using minimal 4-parameter method
        profile2 = TutorProfileFactory.createTutorProfile(
                2L,                     // profileId
                102L,                   // studentId
                2L,                     // subjectId
                new BigDecimal("100.00") // hourlyRate
        );
    }

    @Test
    @Order(1)
    @DisplayName("Test creating tutor profile with all attributes")
    void testCreateTutorProfileWithAllAttributes() {
        assertNotNull(profile1);
        assertEquals(1L, profile1.getProfileId());
        assertEquals(101L, profile1.getStudentId());
        assertEquals(1L, profile1.getSubjectId());
        assertEquals("Experienced Java tutor with 5 years experience", profile1.getBio());
        assertEquals(new BigDecimal("150.00"), profile1.getHourlyRate());
        assertTrue(profile1.isAvailable());  // Default true
        assertEquals(5, profile1.getYearsExperience());
        assertEquals("BSc Computer Science, Oracle Certified", profile1.getQualifications());
        assertEquals(0.0, profile1.getAverageRating());  // Default 0.0
        System.out.println("Created tutor profile: " + profile1);
    }

    @Test
    @Order(2)
    @DisplayName("Test creating tutor profile with minimal attributes")
    void testCreateTutorProfileWithMinimalAttributes() {
        assertNotNull(profile2);
        assertEquals(2L, profile2.getProfileId());
        assertEquals(102L, profile2.getStudentId());
        assertEquals(2L, profile2.getSubjectId());
        assertEquals("", profile2.getBio());  // Default empty
        assertEquals(new BigDecimal("100.00"), profile2.getHourlyRate());
        assertTrue(profile2.isAvailable());
        assertEquals(0, profile2.getYearsExperience());  // Default 0
        assertEquals("", profile2.getQualifications());  // Default empty
        assertEquals(0.0, profile2.getAverageRating());
        System.out.println("Created tutor profile: " + profile2);
    }

    @Test
    @Order(3)
    @DisplayName("Test factory fails with negative hourly rate")
    void testCreateTutorProfileNegativeRate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            TutorProfileFactory.createTutorProfile(
                    3L, 103L, 1L, new BigDecimal("-50.00"));
        });
        assertEquals("Valid hourly rate required", exception.getMessage());
    }

    @Test
    @Order(4)
    @DisplayName("Test factory fails with zero hourly rate")
    void testCreateTutorProfileZeroRate() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            TutorProfileFactory.createTutorProfile(
                    3L, 103L, 1L, new BigDecimal("0.00"));
        });
        assertEquals("Valid hourly rate required", exception.getMessage());
    }

    @Test
    @Order(5)
    @DisplayName("Test factory fails with null student ID")
    void testCreateTutorProfileNullStudentId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            TutorProfileFactory.createTutorProfile(
                    3L, null, 1L, new BigDecimal("100.00"));
        });
        assertEquals("Student ID required", exception.getMessage());
    }

    @Test
    @Order(6)
    @DisplayName("Test factory fails with null profile ID")
    void testCreateTutorProfileNullProfileId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            TutorProfileFactory.createTutorProfile(
                    null, 103L, 1L, new BigDecimal("100.00"));
        });
        assertEquals("Profile ID required", exception.getMessage());
    }

    @Test
    @Order(7)
    @DisplayName("Test factory fails with null subject ID")
    void testCreateTutorProfileNullSubjectId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            TutorProfileFactory.createTutorProfile(
                    3L, 103L, null, new BigDecimal("100.00"));
        });
        assertEquals("Subject ID required", exception.getMessage());
    }

    @Test
    @Order(8)
    @DisplayName("Test tutor profile equality based on ID")
    void testTutorProfileEquality() {
        TutorProfile profile3 = TutorProfileFactory.createTutorProfile(
                1L, 999L, 999L, new BigDecimal("999.00"));
        assertEquals(profile1, profile3);  // Same ID = equal
        assertNotSame(profile1, profile3);  // Different objects
    }
}