package za.ac.cput.repository;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.TutorProfile;
import za.ac.cput.factory.TutorProfileFactory;
import za.ac.cput.repository.impl.TutorProfileRepositoryImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class TutorProfileRepositoryTest {

    private static TutorProfileRepositoryImpl repository;
    private static TutorProfile profile;

    @BeforeAll
    static void setUp() {
        repository = TutorProfileRepositoryImpl.getRepository();
        profile = TutorProfileFactory.createTutorProfile(
                300L, 201L, 200L,
                "Math tutor with 3 years experience",
                new BigDecimal("120.00"), 3, "BSc Mathematics");
    }

    @Test
    @Order(1)
    void testCreate() {
        TutorProfile created = repository.create(profile);
        assertNotNull(created);
        assertEquals(profile.getProfileId(), created.getProfileId());
        System.out.println("Created: " + created);
    }

    @Test
    @Order(2)
    void testRead() {
        Optional<TutorProfile> read = repository.read(profile.getProfileId());
        assertTrue(read.isPresent());
        assertEquals(profile.getProfileId(), read.get().getProfileId());
        System.out.println("Read: " + read.get());
    }

    @Test
    @Order(3)
    void testUpdate() {
        TutorProfile updated = new TutorProfile.Builder()
                .setProfileId(profile.getProfileId())
                .setStudentId(profile.getStudentId())
                .setSubjectId(profile.getSubjectId())
                .setBio("Updated bio")
                .setHourlyRate(new BigDecimal("150.00"))
                .setAvailable(false)
                .setYearsExperience(4)
                .setQualifications("MSc Mathematics")
                .setAverageRating(4.5)
                .build();

        TutorProfile result = repository.update(updated);
        assertNotNull(result);
        assertEquals(new BigDecimal("150.00"), result.getHourlyRate());
        assertFalse(result.isAvailable());
        System.out.println("Updated: " + result);
    }

    @Test
    @Order(4)
    void testFindBySubjectId() {
        List<TutorProfile> found = repository.findBySubjectId(200L);
        assertFalse(found.isEmpty());
        System.out.println("Found by subject ID: " + found);
    }

    @Test
    @Order(5)
    void testFindAvailableTutors() {
        TutorProfile available = TutorProfileFactory.createTutorProfile(
                301L, 202L, 200L, new BigDecimal("100.00"));
        repository.create(available);

        List<TutorProfile> found = repository.findAvailableTutors();
        assertFalse(found.isEmpty());
        System.out.println("Available tutors: " + found);
    }

    @Test
    @Order(6)
    void testFindByHourlyRateLessThan() {
        List<TutorProfile> found = repository.findByHourlyRateLessThan(new BigDecimal("200.00"));
        assertFalse(found.isEmpty());
        System.out.println("Tutors under R200: " + found);
    }

    @Test
    @Order(7)
    void testGetAll() {
        List<TutorProfile> all = repository.getAll();
        assertTrue(all.size() >= 1);
        System.out.println("All profiles: " + all);
    }

    @Test
    @Order(8)
    void testDelete() {
        boolean deleted = repository.delete(profile.getProfileId());
        assertTrue(deleted);
        Optional<TutorProfile> read = repository.read(profile.getProfileId());
        assertFalse(read.isPresent());
        System.out.println("Deleted successfully");
    }
}