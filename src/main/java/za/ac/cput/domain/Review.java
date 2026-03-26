package za.ac.cput.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Review {
    private final Long reviewId;
    private final Long studentId;
    private final Long sessionId;
    private final Long tutorProfileId;
    private final int rating;
    private final String comment;
    private final LocalDateTime reviewDate;
    private final boolean isAnonymous;

    private Review(Builder builder) {
        this.reviewId = builder.reviewId;
        this.studentId = builder.studentId;
        this.sessionId = builder.sessionId;
        this.tutorProfileId = builder.tutorProfileId;
        this.rating = builder.rating;
        this.comment = builder.comment;
        this.reviewDate = builder.reviewDate;
        this.isAnonymous = builder.isAnonymous;
    }

    public Long getReviewId() { return reviewId; }
    public Long getStudentId() { return studentId; }
    public Long getSessionId() { return sessionId; }
    public Long getTutorProfileId() { return tutorProfileId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public LocalDateTime getReviewDate() { return reviewDate; }
    public boolean isAnonymous() { return isAnonymous; }

    public static class Builder {
        private Long reviewId;
        private Long studentId;
        private Long sessionId;
        private Long tutorProfileId;
        private int rating;
        private String comment;
        private LocalDateTime reviewDate;
        private boolean isAnonymous;

        public Builder setReviewId(Long reviewId) {
            this.reviewId = reviewId;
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

        public Builder setTutorProfileId(Long tutorProfileId) {
            this.tutorProfileId = tutorProfileId;
            return this;
        }

        public Builder setRating(int rating) {
            this.rating = rating;
            return this;
        }

        public Builder setComment(String comment) {
            this.comment = comment;
            return this;
        }

        public Builder setReviewDate(LocalDateTime reviewDate) {
            this.reviewDate = reviewDate;
            return this;
        }

        public Builder setAnonymous(boolean anonymous) {
            isAnonymous = anonymous;
            return this;
        }

        public Review build() {
            if (reviewId == null) throw new IllegalArgumentException("Review ID required");
            if (studentId == null) throw new IllegalArgumentException("Student ID required");
            if (sessionId == null) throw new IllegalArgumentException("Session ID required");
            if (tutorProfileId == null) throw new IllegalArgumentException("Tutor Profile ID required");
            if (rating < 1 || rating > 5) throw new IllegalArgumentException("Rating must be between 1 and 5");
            if (reviewDate == null) this.reviewDate = LocalDateTime.now();
            return new Review(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Review review = (Review) o;
        return Objects.equals(reviewId, review.reviewId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reviewId);
    }

    @Override
    public String toString() {
        return "Review{" +
                "reviewId=" + reviewId +
                ", studentId=" + studentId +
                ", sessionId=" + sessionId +
                ", tutorProfileId=" + tutorProfileId +
                ", rating=" + rating +
                ", comment='" + comment + '\'' +
                ", reviewDate=" + reviewDate +
                ", isAnonymous=" + isAnonymous +
                '}';
    }
}