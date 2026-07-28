package za.ac.cput.controller;

/* BookingControllerTest.java
 * Test class for BookingController
 * Author: Mpumelelo Sithole (230526934)
 */

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Booking;
import za.ac.cput.factory.BookingFactory;
import za.ac.cput.service.impl.BookingServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingControllerTest {

    private static BookingController controller;
    private static Booking booking;

    @BeforeAll
    static void setUp() {
        controller = new BookingController(BookingServiceImpl.getService());
        booking = BookingFactory.createBooking(
                800L, 801L, 802L,
                LocalDateTime.of(2026, 4, 2, 11, 0),
                new BigDecimal("275.00"),
                "Controller test booking"
        );
    }

    @Test
    @Order(1)
    void testCreateBooking() {
        Booking created = controller.createBooking(booking);
        assertNotNull(created);
        assertEquals(booking.getBookingId(), created.getBookingId());
    }

    @Test
    @Order(2)
    void testGetBooking() {
        Optional<Booking> read = controller.getBooking(booking.getBookingId());
        assertTrue(read.isPresent());
        assertEquals(booking.getBookingId(), read.get().getBookingId());
    }

    @Test
    @Order(3)
    void testUpdateBooking() {
        Booking updated = new Booking.Builder()
                .setBookingId(booking.getBookingId())
                .setStudentId(booking.getStudentId())
                .setSessionId(booking.getSessionId())
                .setBookingDate(booking.getBookingDate())
                .setStatus(Booking.BookingStatus.CANCELLED)
                .setTotalAmount(new BigDecimal("0.00"))
                .setNotes("Cancelled by student")
                .setCreatedAt(booking.getCreatedAt())
                .setUpdatedAt(LocalDateTime.now())
                .build();

        Booking result = controller.updateBooking(updated);
        assertNotNull(result);
        assertEquals(Booking.BookingStatus.CANCELLED, result.getStatus());
    }

    @Test
    @Order(4)
    void testFindByStudentId() {
        List<Booking> found = controller.findByStudentId(801L);
        assertFalse(found.isEmpty());
        assertTrue(found.stream().anyMatch(b -> b.getBookingId().equals(booking.getBookingId())));
    }

    @Test
    @Order(5)
    void testGetAllBookings() {
        List<Booking> all = controller.getAllBookings();
        assertFalse(all.isEmpty());
        assertTrue(all.stream().anyMatch(b -> b.getBookingId().equals(booking.getBookingId())));
    }

    @Test
    @Order(6)
    void testDeleteBooking() {
        boolean deleted = controller.deleteBooking(booking.getBookingId());
        assertTrue(deleted);
        assertTrue(controller.getBooking(booking.getBookingId()).isEmpty());
    }
}

