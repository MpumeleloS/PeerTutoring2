package za.ac.cput.factory;

/* BookingFactory.java
 * Factory class for creating Booking objects
 * Author: Mpumelelo Sithole (230526934)
 */

import za.ac.cput.domain.Booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingFactory {

    public static Booking createBooking(Long bookingId, Long studentId, Long sessionId,
                                        LocalDateTime bookingDate, BigDecimal totalAmount, String notes) {
        return new Booking.Builder()
                .setBookingId(bookingId)
                .setStudentId(studentId)
                .setSessionId(sessionId)
                .setBookingDate(bookingDate)
                .setStatus(Booking.BookingStatus.PENDING)
                .setTotalAmount(totalAmount)
                .setNotes(notes)
                .setCreatedAt(LocalDateTime.now())
                .setUpdatedAt(LocalDateTime.now())
                .build();
    }

    public static Booking createBooking(Long bookingId, Long studentId, Long sessionId,
                                        BigDecimal totalAmount) {
        return createBooking(bookingId, studentId, sessionId, LocalDateTime.now(), totalAmount, "");
    }
}