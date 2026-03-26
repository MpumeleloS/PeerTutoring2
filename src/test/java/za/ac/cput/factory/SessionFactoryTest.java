package za.ac.cput.factory;

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Session;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SessionFactoryTest {

    private static Session session1;
    private static Session session2;
    private static LocalDateTime startTime;
    private static LocalDateTime endTime;

    @BeforeAll
    static void setUp() {
        startTime = LocalDateTime.of(2026, 3, 25, 10, 0);
        endTime = LocalDateTime.of(2026, 3, 25, 12, 0);

        // In-person session
        session1 = SessionFactory.createSession(
                1L,                                           // sessionId
                1L,                                           // tutorProfileId
                startTime,                                    // startTime
                endTime,                                      // endTime
                "Room 2.5, Engineering Building",             // location
                false,                                        // isOnline
                10,                                           // maxStudents
                "Java Collections Framework"                  // topic
        );

        // Online session
        session2 = SessionFactory.createOnlineSession(
                2L,                                           // sessionId
                2L,                                           // tutorProfileId
                startTime.plusDays(1),                        // startTime
                endTime.plusDays(1),                          // endTime
                "https://meet.google.com/abc-defg-hij",       // meetingLink
                20,                                           // maxStudents
                "Spring Boot Introduction"                    // topic
        );
    }

    @Test
    @Order(1)
    @DisplayName("Test creating in-person session")
    void testCreateInPersonSession() {
        assertNotNull(session1);
        assertEquals(1L, session1.getSessionId());
        assertEquals(1L, session1.getTutorProfileId());
        assertEquals(startTime, session1.getStartTime());
        assertEquals(endTime, session1.getEndTime());
        assertEquals("Room 2.5, Engineering Building", session1.getLocation());
        assertFalse(session1.isOnline());
        assertEquals(10, session1.getMaxStudents());
        assertEquals(0, session1.getCurrentStudents());  // Default 0
        assertEquals("Java Collections Framework", session1.getTopic());
        assertEquals(Session.SessionStatus.SCHEDULED, session1.getStatus());  // Default
        System.out.println("Created session: " + session1);
    }

    @Test
    @Order(2)
    @DisplayName("Test creating online session")
    void testCreateOnlineSession() {
        assertNotNull(session2);
        assertEquals(2L, session2.getSessionId());
        assertEquals(2L, session2.getTutorProfileId());
        assertTrue(session2.isOnline());
        assertEquals("Online", session2.getLocation());  // Set automatically
        assertEquals("https://meet.google.com/abc-defg-hij", session2.getMeetingLink());
        assertEquals(20, session2.getMaxStudents());
        assertEquals(Session.SessionStatus.SCHEDULED, session2.getStatus());
        System.out.println("Created online session: " + session2);
    }

    @Test
    @Order(3)
    @DisplayName("Test factory fails when end time before start time")
    void testCreateSessionInvalidTime() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SessionFactory.createSession(
                    3L, 1L, endTime, startTime, "Room 1", false, 5, "Test");
        });
        assertEquals("End time must be after start time", exception.getMessage());
    }

    @Test
    @Order(4)
    @DisplayName("Test factory fails with null tutor profile ID")
    void testCreateSessionNullTutorProfileId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SessionFactory.createSession(
                    3L, null, startTime, endTime, "Room 1", false, 5, "Test");
        });
        assertEquals("Tutor Profile ID required", exception.getMessage());
    }

    @Test
    @Order(5)
    @DisplayName("Test factory fails with zero max students")
    void testCreateSessionZeroMaxStudents() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SessionFactory.createSession(
                    3L, 1L, startTime, endTime, "Room 1", false, 0, "Test");
        });
        assertEquals("Max students must be positive", exception.getMessage());
    }

    @Test
    @Order(6)
    @DisplayName("Test factory fails with negative max students")
    void testCreateSessionNegativeMaxStudents() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            SessionFactory.createSession(
                    3L, 1L, startTime, endTime, "Room 1", false, -5, "Test");
        });
        assertEquals("Max students must be positive", exception.getMessage());
    }

    @Test
    @Order(7)
    @DisplayName("Test session equality based on ID")
    void testSessionEquality() {
        Session session3 = SessionFactory.createSession(
                1L, 999L, startTime.plusDays(5), endTime.plusDays(5),
                "Different", true, 50, "Different");
        assertEquals(session1, session3);  // Same ID = equal
    }
}