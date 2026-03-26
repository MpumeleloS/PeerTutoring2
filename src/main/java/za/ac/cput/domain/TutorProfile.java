package za.ac.cput.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class TutorProfile {
    private final Long profileId;
    private final Long studentId;
    private final Long subjectId;
    private final String bio;
    private final BigDecimal hourlyRate;
    private final boolean isAvailable;
    private final int yearsExperience;
    private final String qualifications;
    private final double averageRating;

    private TutorProfile(Builder builder) {
        this.profileId = builder.profileId;
        this.studentId = builder.studentId;
        this.subjectId = builder.subjectId;
        this.bio = builder.bio;
        this.hourlyRate = builder.hourlyRate;
        this.isAvailable = builder.isAvailable;
        this.yearsExperience = builder.yearsExperience;
        this.qualifications = builder.qualifications;
        this.averageRating = builder.averageRating;
    }

    public Long getProfileId() {
        return profileId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public String getBio() {
        return bio;
    }

    public BigDecimal getHourlyRate() {
        return hourlyRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public String getQualifications() {
        return qualifications;
    }

    public double getAverageRating() {
        return averageRating;
    }

    public static class Builder {
        private Long profileId;
        private Long studentId;
        private Long subjectId;
        private String bio;
        private BigDecimal hourlyRate;
        private boolean isAvailable;
        private int yearsExperience;
        private String qualifications;
        private double averageRating;

        public Builder setProfileId(Long profileId) {
            this.profileId = profileId;
            return this;
        }

        public Builder setStudentId(Long studentId) {
            this.studentId = studentId;
            return this;
        }

        public Builder setSubjectId(Long subjectId) {
            this.subjectId = subjectId;
            return this;
        }

        public Builder setBio(String bio) {
            this.bio = bio;
            return this;
        }

        public Builder setHourlyRate(BigDecimal hourlyRate) {
            this.hourlyRate = hourlyRate;
            return this;
        }

        public Builder setAvailable(boolean available) {
            isAvailable = available;
            return this;
        }

        public Builder setYearsExperience(int yearsExperience) {
            this.yearsExperience = yearsExperience;
            return this;
        }

        public Builder setQualifications(String qualifications) {
            this.qualifications = qualifications;
            return this;
        }

        public Builder setAverageRating(double averageRating) {
            this.averageRating = averageRating;
            return this;
        }

        public TutorProfile build() {
            if (profileId == null) throw new IllegalArgumentException("Profile ID required");
            if (studentId == null) throw new IllegalArgumentException("Student ID required");
            if (subjectId == null) throw new IllegalArgumentException("Subject ID required");
            if (hourlyRate == null || hourlyRate.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Valid hourly rate required");
            }
            return new TutorProfile(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TutorProfile that = (TutorProfile) o;
        return Objects.equals(profileId, that.profileId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(profileId);
    }

    @Override
    public String toString() {
        return "TutorProfile{" +
                "profileId=" + profileId +
                ", studentId=" + studentId +
                ", subjectId=" + subjectId +
                ", bio='" + bio + '\'' +
                ", hourlyRate=" + hourlyRate +
                ", isAvailable=" + isAvailable +
                ", yearsExperience=" + yearsExperience +
                ", qualifications='" + qualifications + '\'' +
                ", averageRating=" + averageRating +
                '}';
    }
}