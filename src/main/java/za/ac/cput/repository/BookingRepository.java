package za.ac.cput.repository;

/* BookingRepository.java
 * Repository interface for Booking
 * Author: Mpumelelo Sithole (230526934)
 */


import za.ac.cput.domain.Booking;

import java.util.List;

public interface BookingRepository extends IRepository<Booking, Long> {
    List<Booking> findByStudentId(Long studentId);
    List<Booking> findBySessionId(Long sessionId);
    List<Booking> findByStatus(Booking.BookingStatus status);
    List<Booking> findByStudentIdAndStatus(Long studentId, Booking.BookingStatus status);
}
