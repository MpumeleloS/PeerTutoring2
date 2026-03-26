package za.ac.cput.domain;

/* BookingRepository.java
 * Repository interface for Booking
 * Author: Mpumelelo Sithole (230526934)
 */

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Booking {
    private final Long bookingId;
    private final Long studentId;
    private final Long sessionId;
    private final LocalDateTime bookingDate;
    private final BookingStatus status;
    private final BigDecimal totalAmount;
    private final String notes;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public enum BookingStatus {
        PENDING, CONFIRMED, CANCELLED, COMPLETED
    }

    private Booking(Builder builder) {
        this.bookingId = builder.bookingId;
        this.studentId = builder.studentId;
        this.sessionId = builder.sessionId;
        this.bookingDate = builder.bookingDate;
        this.status = builder.status;
        this.totalAmount = builder.totalAmount;
        this.notes = builder.notes;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public Long getBookingId() { return bookingId; }
    public Long getStudentId() { return studentId; }
    public Long getSessionId() { return sessionId; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public BookingStatus getStatus() { return status; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public String getNotes() { return notes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public static class Builder {
        private Long bookingId;
        private Long studentId;
        private Long sessionId;
        private LocalDateTime bookingDate;
        private BookingStatus status;
        private BigDecimal totalAmount;
        private String notes;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder setBookingId(Long bookingId) {
            this.bookingId = bookingId;
            return this;
        }

        public Builder setStudentId(Long studentId) {
            this.studentId = studentId;
            return this;
        }

        public Builder setSessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder setBookingDate(LocalDateTime bookingDate) {
            this.bookingDate = bookingDate;
            return this;
        }

        public Builder setStatus(BookingStatus status) {
            this.status = status;
            return this;
        }

        public Builder setTotalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public Builder setNotes(String notes) {
            this.notes = notes;
            return this;
        }

        public Builder setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder setUpdatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Booking build() {
            if (bookingId == null) throw new IllegalArgumentException("Booking ID required");
            if (studentId == null) throw new IllegalArgumentException("Student ID required");
            if (sessionId == null) throw new IllegalArgumentException("Session ID required");
            if (bookingDate == null) throw new IllegalArgumentException("Booking date required");
            if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Valid total amount required");
            }
            if (status == null) this.status = BookingStatus.PENDING;
            if (createdAt == null) this.createdAt = LocalDateTime.now();
            return new Booking(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return Objects.equals(bookingId, booking.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId);
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", studentId=" + studentId +
                ", sessionId=" + sessionId +
                ", bookingDate=" + bookingDate +
                ", status=" + status +
                ", totalAmount=" + totalAmount +
                ", notes='" + notes + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}