package za.ac.cput.controller.rest;
/* BookingRestController.java
 * REST controller for booking endpoints
 * Author: Mpumelelo Sithole (230526934)
 */
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.controller.BookingController;
import za.ac.cput.domain.Booking;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingRestController {

    private final BookingController controller;

    public BookingRestController() {
        this.controller = new BookingController();
    }

    @PostMapping
    public ResponseEntity<Booking> create(@RequestBody Booking booking) {
        Booking created = controller.createBooking(booking);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Booking> get(@PathVariable Long id) {
        Optional<Booking> opt = controller.getBooking(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping
    public ResponseEntity<Booking> update(@RequestBody Booking booking) {
        Booking updated = controller.updateBooking(booking);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = controller.deleteBooking(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAll() {
        return ResponseEntity.ok(controller.getAllBookings());
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Booking>> findByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(controller.findByStudentId(studentId));
    }

}

