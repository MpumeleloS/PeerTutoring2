package za.ac.cput.domain;

import java.time.LocalDateTime;
import java.util.Objects;

/* Session.java
 * Author: [Ndouvhada Thabang ([240232216])
 * Date: 23 March 2026
 */

public class Session {
    private final Long sessionId;
    private final Long tutorProfileId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final String location;
    private final boolean isOnline;
    private final String meetingLink;
    private final int maxStudents;
    private final int currentStudents;
    private final String topic;
    private final SessionStatus status;

    public enum SessionStatus {
        SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED
    }

    private Session(Builder builder) {
        this.sessionId = builder.sessionId;
        this.tutorProfileId = builder.tutorProfileId;
        this.startTime = builder.startTime;
        this.endTime = builder.endTime;
        this.location = builder.location;
        this.isOnline = builder.isOnline;
        this.meetingLink = builder.meetingLink;
        this.maxStudents = builder.maxStudents;
        this.currentStudents = builder.currentStudents;
        this.topic = builder.topic;
        this.status = builder.status;
    }

    public Long getSessionId() { return sessionId; }
    public Long getTutorProfileId() { return tutorProfileId; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public String getLocation() { return location; }
    public boolean isOnline() { return isOnline; }
    public String getMeetingLink() { return meetingLink; }
    public int getMaxStudents() { return maxStudents; }
    public int getCurrentStudents() { return currentStudents; }
    public String getTopic() { return topic; }
    public SessionStatus getStatus() { return status; }

    public static class Builder {
        private Long sessionId;
        private Long tutorProfileId;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private String location;
        private boolean isOnline;
        private String meetingLink;
        private int maxStudents;
        private int currentStudents;
        private String topic;
        private SessionStatus status;

        public Builder setSessionId(Long sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        public Builder setTutorProfileId(Long tutorProfileId) {
            this.tutorProfileId = tutorProfileId;
            return this;
        }

        public Builder setStartTime(LocalDateTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder setEndTime(LocalDateTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public Builder setLocation(String location) {
            this.location = location;
            return this;
        }

        public Builder setOnline(boolean online) {
            isOnline = online;
            return this;
        }

        public Builder setMeetingLink(String meetingLink) {
            this.meetingLink = meetingLink;
            return this;
        }

        public Builder setMaxStudents(int maxStudents) {
            this.maxStudents = maxStudents;
            return this;
        }

        public Builder setCurrentStudents(int currentStudents) {
            this.currentStudents = currentStudents;
            return this;
        }

        public Builder setTopic(String topic) {
            this.topic = topic;
            return this;
        }

        public Builder setStatus(SessionStatus status) {
            this.status = status;
            return this;
        }

        public Session build() {
            if (sessionId == null) throw new IllegalArgumentException("Session ID required");
            if (tutorProfileId == null) throw new IllegalArgumentException("Tutor Profile ID required");
            if (startTime == null) throw new IllegalArgumentException("Start time required");
            if (endTime == null) throw new IllegalArgumentException("End time required");
            if (endTime.isBefore(startTime)) throw new IllegalArgumentException("End time must be after start time");
            if (maxStudents <= 0) throw new IllegalArgumentException("Max students must be positive");
            if (status == null) this.status = SessionStatus.SCHEDULED;
            return new Session(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Session session = (Session) o;
        return Objects.equals(sessionId, session.sessionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sessionId);
    }

    @Override
    public String toString() {
        return "Session{" +
                "sessionId=" + sessionId +
                ", tutorProfileId=" + tutorProfileId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", location='" + location + '\'' +
                ", isOnline=" + isOnline +
                ", maxStudents=" + maxStudents +
                ", currentStudents=" + currentStudents +
                ", topic='" + topic + '\'' +
                ", status=" + status +
                '}';
    }
}