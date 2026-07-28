package za.ac.cput.repository.impl;

/* BookingRepositoryImpl.java
 * Repository implementation for Booking
 * Author: Mpumelelo Sithole (230526934)
 */


import za.ac.cput.domain.Booking;
import za.ac.cput.repository.BookingRepository;

import java.util.*;
import java.util.stream.Collectors;

public class BookingRepositoryImpl implements BookingRepository {

    private static BookingRepositoryImpl repository = null;
    private final Map<Long, Booking> bookingDB;

    private BookingRepositoryImpl() {
        this.bookingDB = new HashMap<>();
    }

    public static BookingRepositoryImpl getRepository() {
        if (repository == null) {
            repository = new BookingRepositoryImpl();
        }
        return repository;
    }

    @Override
    public Booking create(Booking booking) {
        if (booking == null) return null;
        bookingDB.put(booking.getBookingId(), booking);
        return booking;
    }

    @Override
    public Optional<Booking> read(Long id) {
        return Optional.ofNullable(bookingDB.get(id));
    }

    @Override
    public Booking update(Booking booking) {
        if (booking == null || !bookingDB.containsKey(booking.getBookingId())) {
            return null;
        }
        bookingDB.put(booking.getBookingId(), booking);
        return booking;
    }

    @Override
    public boolean delete(Long id) {
        return bookingDB.remove(id) != null;
    }

    @Override
    public List<Booking> getAll() {
        return new ArrayList<>(bookingDB.values());
    }

    @Override
    public List<Booking> findByStudentId(Long studentId) {
        return bookingDB.values().stream()
                .filter(b -> b.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Booking> findBySessionId(Long sessionId) {
        return bookingDB.values().stream()
                .filter(b -> b.getSessionId().equals(sessionId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Booking> findByStatus(Booking.BookingStatus status) {
        return bookingDB.values().stream()
                .filter(b -> b.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public List<Booking> findByStudentIdAndStatus(Long studentId, Booking.BookingStatus status) {
        return bookingDB.values().stream()
                .filter(b -> b.getStudentId().equals(studentId) && b.getStatus() == status)
                .collect(Collectors.toList());
    }
}
