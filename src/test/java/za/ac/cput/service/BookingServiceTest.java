package za.ac.cput.service;

/* BookingServiceTest.java
 * Test class for BookingService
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
class BookingServiceTest {

    private static BookingServiceImpl service;
    private static Booking booking;
    private static LocalDateTime bookingDate;

    @BeforeAll
    static void setUp() {
        service = BookingServiceImpl.getService();
        bookingDate = LocalDateTime.of(2026, 4, 1, 9, 0);
        booking = BookingFactory.createBooking(
                700L, 701L, 702L, bookingDate,
                new BigDecimal("450.00"), "Bring previous notes"
        );
    }

    @Test
    @Order(1)
    void testCreate() {
        Booking created = service.create(booking);
        assertNotNull(created);
        assertEquals(booking.getBookingId(), created.getBookingId());
        assertEquals(bookingDate, created.getBookingDate());
    }

    @Test
    @Order(2)
    void testRead() {
        Optional<Booking> read = service.read(booking.getBookingId());
        assertTrue(read.isPresent());
        assertEquals(booking.getBookingId(), read.get().getBookingId());
    }

    @Test
    @Order(3)
    void testUpdate() {
        Booking updated = new Booking.Builder()
                .setBookingId(booking.getBookingId())
                .setStudentId(booking.getStudentId())
                .setSessionId(booking.getSessionId())
                .setBookingDate(booking.getBookingDate())
                .setStatus(Booking.BookingStatus.CONFIRMED)
                .setTotalAmount(new BigDecimal("500.00"))
                .setNotes("Updated booking notes")
                .setCreatedAt(booking.getCreatedAt())
                .setUpdatedAt(LocalDateTime.now())
                .build();

        Booking result = service.update(updated);
        assertNotNull(result);
        assertEquals(Booking.BookingStatus.CONFIRMED, result.getStatus());
        assertEquals(new BigDecimal("500.00"), result.getTotalAmount());
    }

    @Test
    @Order(4)
    void testFindByStudentId() {
        List<Booking> found = service.findByStudentId(701L);
        assertFalse(found.isEmpty());
        assertTrue(found.stream().anyMatch(b -> b.getBookingId().equals(booking.getBookingId())));
    }

    @Test
    @Order(5)
    void testFindBySessionId() {
        List<Booking> found = service.findBySessionId(702L);
        assertFalse(found.isEmpty());
        assertTrue(found.stream().anyMatch(b -> b.getBookingId().equals(booking.getBookingId())));
    }

    @Test
    @Order(6)
    void testFindByStatus() {
        List<Booking> found = service.findByStatus(Booking.BookingStatus.CONFIRMED);
        assertFalse(found.isEmpty());
        assertTrue(found.stream().anyMatch(b -> b.getBookingId().equals(booking.getBookingId())));
    }

    @Test
    @Order(7)
    void testFindByStudentIdAndStatus() {
        List<Booking> found = service.findByStudentIdAndStatus(701L, Booking.BookingStatus.CONFIRMED);
        assertFalse(found.isEmpty());
        assertTrue(found.stream().anyMatch(b -> b.getBookingId().equals(booking.getBookingId())));
    }

    @Test
    @Order(8)
    void testGetAll() {
        List<Booking> all = service.getAll();
        assertFalse(all.isEmpty());
        assertTrue(all.stream().anyMatch(b -> b.getBookingId().equals(booking.getBookingId())));
    }

    @Test
    @Order(9)
    void testDelete() {
        boolean deleted = service.delete(booking.getBookingId());
        assertTrue(deleted);
        assertTrue(service.read(booking.getBookingId()).isEmpty());
    }
}

