package za.ac.cput.factory;

/* BookingRepository.java
 * Repository interface for Booking
 * Author: Mpumelelo Sithole (230526934)
 */

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingFactoryTest {

    private static Booking booking1;
    private static Booking booking2;
    private static LocalDateTime bookingDate;

    @BeforeAll
    static void setUp() {
        bookingDate = LocalDateTime.of(2026, 3, 23, 15, 30);

        // Full parameters
        booking1 = BookingFactory.createBooking(
                1L,                                           // bookingId
                101L,                                         // studentId
                1L,                                           // sessionId
                bookingDate,                                  // bookingDate
                new BigDecimal("300.00"),                     // totalAmount
                "Please bring laptop"                         // notes
        );

        // Minimal parameters (uses current time for bookingDate, empty notes)
        booking2 = BookingFactory.createBooking(
                2L,                                           // bookingId
                102L,                                         // studentId
                2L,                                           // sessionId
                new BigDecimal("150.00")                      // totalAmount
        );
    }

    @Test
    @Order(1)
    @DisplayName("Test creating booking with all attributes")
    void testCreateBookingWithAllAttributes() {
        assertNotNull(booking1);
        assertEquals(1L, booking1.getBookingId());
        assertEquals(101L, booking1.getStudentId());
        assertEquals(1L, booking1.getSessionId());
        assertEquals(bookingDate, booking1.getBookingDate());
        assertEquals(new BigDecimal("300.00"), booking1.getTotalAmount());
        assertEquals(Booking.BookingStatus.PENDING, booking1.getStatus());  // Default
        assertEquals("Please bring laptop", booking1.getNotes());
        assertNotNull(booking1.getCreatedAt());  // Auto-set
        assertNotNull(booking1.getUpdatedAt());  // Auto-set
        System.out.println("Created booking: " + booking1);
    }

    @Test
    @Order(2)
    @DisplayName("Test creating booking with minimal attributes")
    void testCreateBookingWithMinimalAttributes() {
        assertNotNull(booking2);
        assertEquals(2L, booking2.getBookingId());
        assertEquals(102L, booking2.getStudentId());
        assertEquals(2L, booking2.getSessionId());
        assertNotNull(booking2.getBookingDate());  // Current time
        assertEquals(new BigDecimal("150.00"), booking2.getTotalAmount());
        assertEquals("", booking2.getNotes());  // Default empty
        assertNotNull(booking2.getCreatedAt());
        System.out.println("Created booking: " + booking2);
    }

    @Test
    @Order(3)
    @DisplayName("Test factory fails with negative amount")
    void testCreateBookingNegativeAmount() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            BookingFactory.createBooking(
                    3L, 103L, 1L, new BigDecimal("-100.00"));
        });
        assertEquals("Valid total amount required", exception.getMessage());
    }

    @Test
    @Order(4)
    @DisplayName("Test factory fails with null session ID")
    void testCreateBookingNullSessionId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            BookingFactory.createBooking(
                    3L, 103L, null, new BigDecimal("100.00"));
        });
        assertEquals("Session ID required", exception.getMessage());
    }

    @Test
    @Order(5)
    @DisplayName("Test factory fails with null student ID")
    void testCreateBookingNullStudentId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            BookingFactory.createBooking(
                    3L, null, 1L, new BigDecimal("100.00"));
        });
        assertEquals("Student ID required", exception.getMessage());
    }

    @Test
    @Order(6)
    @DisplayName("Test factory fails with null booking ID")
    void testCreateBookingNullBookingId() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            BookingFactory.createBooking(
                    null, 103L, 1L, new BigDecimal("100.00"));
        });
        assertEquals("Booking ID required", exception.getMessage());
    }

    @Test
    @Order(7)
    @DisplayName("Test booking equality based on ID")
    void testBookingEquality() {
        Booking booking3 = BookingFactory.createBooking(
                1L, 999L, 999L, LocalDateTime.now(),
                new BigDecimal("999.00"), "Different");
        assertEquals(booking1, booking3);  // Same ID = equal
    }
}