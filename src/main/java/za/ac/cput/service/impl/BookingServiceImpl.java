package za.ac.cput.service.impl;
/* BookingServiceImpl.java
 * Service implementation for Booking
 * Author: Mpumelelo Sithole (230526934)
 */
import za.ac.cput.domain.Booking;
import za.ac.cput.repository.impl.BookingRepositoryImpl;
import za.ac.cput.service.BookingService;

import java.util.List;
import java.util.Optional;

public class BookingServiceImpl implements BookingService {

    private static BookingServiceImpl service = null;
    private final BookingRepositoryImpl repository;

    private BookingServiceImpl() {
        this.repository = BookingRepositoryImpl.getRepository();
    }

    public static BookingServiceImpl getService() {
        if (service == null) {
            service = new BookingServiceImpl();
        }
        return service;
    }

    @Override
    public Booking create(Booking entity) {
        return repository.create(entity);
    }

    @Override
    public Optional<Booking> read(Long id) {
        return repository.read(id);
    }

    @Override
    public Booking update(Booking entity) {
        return repository.update(entity);
    }

    @Override
    public boolean delete(Long id) {
        return repository.delete(id);
    }

    @Override
    public List<Booking> getAll() {
        return repository.getAll();
    }

    @Override
    public List<Booking> findByStudentId(Long studentId) {
        return repository.findByStudentId(studentId);
    }

    @Override
    public List<Booking> findBySessionId(Long sessionId) {
        return repository.findBySessionId(sessionId);
    }

    @Override
    public List<Booking> findByStatus(Booking.BookingStatus status) {
        return repository.findByStatus(status);
    }

    @Override
    public List<Booking> findByStudentIdAndStatus(Long studentId, Booking.BookingStatus status) {
        return repository.findByStudentIdAndStatus(studentId, status);
    }
}

