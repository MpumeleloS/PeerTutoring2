package za.ac.cput.repository;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Session;
import za.ac.cput.factory.SessionFactory;
import za.ac.cput.repository.impl.SessionRepositoryImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SessionRepositoryTest {

    private static SessionRepositoryImpl repository;
    private static Session session;
    private static LocalDateTime startTime;
    private static LocalDateTime endTime;

    @BeforeAll
    static void setUp() {
        repository = SessionRepositoryImpl.getRepository();
        startTime = LocalDateTime.of(2026, 3, 30, 10, 0);
        endTime = LocalDateTime.of(2026, 3, 30, 12, 0);

        session = SessionFactory.createSession(
                400L, 300L, startTime, endTime,
                "Lab 3", false, 15, "Database Design");
    }

    @Test
    @Order(1)
    void testCreate() {
        Session created = repository.create(session);
        assertNotNull(created);
        assertEquals(session.getSessionId(), created.getSessionId());
        System.out.println("Created: " + created);
    }

    @Test
    @Order(2)
    void testRead() {
        Optional<Session> read = repository.read(session.getSessionId());
        assertTrue(read.isPresent());
        assertEquals(session.getSessionId(), read.get().getSessionId());
        System.out.println("Read: " + read.get());
    }

    @Test
    @Order(3)
    void testUpdate() {
        Session updated = new Session.Builder()
                .setSessionId(session.getSessionId())
                .setTutorProfileId(session.getTutorProfileId())
                .setStartTime(session.getStartTime())
                .setEndTime(session.getEndTime())
                .setLocation("Updated Lab 5")
                .setOnline(true)
                .setMaxStudents(20)
                .setCurrentStudents(5)
                .setTopic("Advanced Database Design")
                .setStatus(Session.SessionStatus.IN_PROGRESS)
                .build();

        Session result = repository.update(updated);
        assertNotNull(result);
        assertEquals("Updated Lab 5", result.getLocation());
        assertTrue(result.isOnline());
        assertEquals(Session.SessionStatus.IN_PROGRESS, result.getStatus());
        System.out.println("Updated: " + result);
    }

    @Test
    @Order(4)
    void testFindByTutorProfileId() {
        List<Session> found = repository.findByTutorProfileId(300L);
        assertFalse(found.isEmpty());
        System.out.println("Found by tutor profile ID: " + found);
    }

    @Test
    @Order(5)
    void testFindByStatus() {
        List<Session> found = repository.findByStatus(Session.SessionStatus.IN_PROGRESS);
        assertFalse(found.isEmpty());
        System.out.println("Found by status: " + found);
    }

    @Test
    @Order(6)
    void testFindUpcomingSessions() {
        List<Session> found = repository.findUpcomingSessions(LocalDateTime.now());
        assertFalse(found.isEmpty());
        System.out.println("Upcoming sessions: " + found);
    }

    @Test
    @Order(7)
    void testFindByTopicContaining() {
        List<Session> found = repository.findByTopicContaining("Database");
        assertFalse(found.isEmpty());
        System.out.println("Found by topic: " + found);
    }

    @Test
    @Order(8)
    void testGetAll() {
        List<Session> all = repository.getAll();
        assertFalse(all.isEmpty());
        System.out.println("All sessions: " + all);
    }

    @Test
    @Order(9)
    void testDelete() {
        boolean deleted = repository.delete(session.getSessionId());
        assertTrue(deleted);
        Optional<Session> read = repository.read(session.getSessionId());
        assertFalse(read.isPresent());
        System.out.println("Deleted successfully");
    }
}
