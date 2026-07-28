package za.ac.cput.controller;
/* BookingController.java
 * Controller class for Booking operations
 * Author: Mpumelelo Sithole (230526934)
 */
import za.ac.cput.domain.Booking;
import za.ac.cput.service.BookingService;
import za.ac.cput.service.impl.BookingServiceImpl;

import java.util.List;
import java.util.Optional;

public class BookingController {

    private final BookingService bookingService;

    public BookingController() {
        this(BookingServiceImpl.getService());
    }

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    public Booking createBooking(Booking booking) {
        return bookingService.create(booking);
    }

    public Optional<Booking> getBooking(Long bookingId) {
        return bookingService.read(bookingId);
    }

    public Booking updateBooking(Booking booking) {
        return bookingService.update(booking);
    }

    public boolean deleteBooking(Long bookingId) {
        return bookingService.delete(bookingId);
    }

    public List<Booking> getAllBookings() {
        return bookingService.getAll();
    }

    public List<Booking> findByStudentId(Long studentId) {
        return bookingService.findByStudentId(studentId);
    }

    public List<Booking> findBySessionId(Long sessionId) {
        return bookingService.findBySessionId(sessionId);
    }

    public List<Booking> findByStatus(Booking.BookingStatus status) {
        return bookingService.findByStatus(status);
    }

    public List<Booking> findByStudentIdAndStatus(Long studentId, Booking.BookingStatus status) {
        return bookingService.findByStudentIdAndStatus(studentId, status);
    }
}

