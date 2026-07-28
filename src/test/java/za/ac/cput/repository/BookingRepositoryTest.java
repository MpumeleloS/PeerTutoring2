package za.ac.cput.repository;

/* BookingRepositoryTest.java
 * Test class for BookingRepository
 * Author: Mpumelelo Sithole (230526934)
 */

import org.junit.jupiter.api.*;
import za.ac.cput.domain.Booking;
import za.ac.cput.factory.BookingFactory;
import za.ac.cput.repository.impl.BookingRepositoryImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingRepositoryTest {

    private static BookingRepositoryImpl repository;
    private static Booking booking;

    @BeforeAll
    static void setUp() {
        repository = BookingRepositoryImpl.getRepository();
        booking = BookingFactory.createBooking(
                500L, 401L, 400L, LocalDateTime.now(),
                new BigDecimal("250.00"), "First booking");
    }

    @Test
    @Order(1)
    void testCreate() {
        Booking created = repository.create(booking);
        assertNotNull(created);
        assertEquals(booking.getBookingId(), created.getBookingId());
        System.out.println("Created: " + created);
    }

    @Test
    @Order(2)
    void testRead() {
        Optional<Booking> read = repository.read(booking.getBookingId());
        assertTrue(read.isPresent());
        assertEquals(booking.getBookingId(), read.get().getBookingId());
        System.out.println("Read: " + read.get());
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
                .setTotalAmount(new BigDecimal("300.00"))
                .setNotes("Updated notes")
                .setCreatedAt(booking.getCreatedAt())
                .setUpdatedAt(LocalDateTime.now())
                .build();

        Booking result = repository.update(updated);
        assertNotNull(result);
        assertEquals(Booking.BookingStatus.CONFIRMED, result.getStatus());
        assertEquals(new BigDecimal("300.00"), result.getTotalAmount());
        System.out.println("Updated: " + result);
    }

    @Test
    @Order(4)
    void testFindByStudentId() {
        List<Booking> found = repository.findByStudentId(401L);
        assertFalse(found.isEmpty());
        System.out.println("Found by student ID: " + found);
    }

    @Test
    @Order(5)
    void testFindBySessionId() {
        List<Booking> found = repository.findBySessionId(400L);
        assertFalse(found.isEmpty());
        System.out.println("Found by session ID: " + found);
    }

    @Test
    @Order(6)
    void testFindByStatus() {
        List<Booking> found = repository.findByStatus(Booking.BookingStatus.CONFIRMED);
        assertFalse(found.isEmpty());
        System.out.println("Found by status: " + found);
    }

    @Test
    @Order(7)
    void testFindByStudentIdAndStatus() {
        List<Booking> found = repository.findByStudentIdAndStatus(401L, Booking.BookingStatus.CONFIRMED);
        assertFalse(found.isEmpty());
        System.out.println("Found by student and status: " + found);
    }

    @Test
    @Order(8)
    void testGetAll() {
        List<Booking> all = repository.getAll();
        assertFalse(all.isEmpty());
        System.out.println("All bookings: " + all);
    }

    @Test
    @Order(9)
    void testDelete() {
        boolean deleted = repository.delete(booking.getBookingId());
        assertTrue(deleted);
        Optional<Booking> read = repository.read(booking.getBookingId());
        assertFalse(read.isPresent());
        System.out.println("Deleted successfully");
    }
}
