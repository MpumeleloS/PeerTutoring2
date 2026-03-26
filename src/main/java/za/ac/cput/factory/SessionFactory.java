package za.ac.cput.factory;

import za.ac.cput.domain.Session;

import java.time.LocalDateTime;

public class SessionFactory {

    public static Session createSession(Long sessionId, Long tutorProfileId,
                                        LocalDateTime startTime, LocalDateTime endTime,
                                        String location, boolean isOnline,
                                        int maxStudents, String topic) {
        return new Session.Builder()
                .setSessionId(sessionId)
                .setTutorProfileId(tutorProfileId)
                .setStartTime(startTime)
                .setEndTime(endTime)
                .setLocation(location)
                .setOnline(isOnline)
                .setMaxStudents(maxStudents)
                .setCurrentStudents(0)
                .setTopic(topic)
                .setStatus(Session.SessionStatus.SCHEDULED)
                .build();
    }

    public static Session createOnlineSession(Long sessionId, Long tutorProfileId,
                                              LocalDateTime startTime, LocalDateTime endTime,
                                              String meetingLink, int maxStudents, String topic) {
        return new Session.Builder()
                .setSessionId(sessionId)
                .setTutorProfileId(tutorProfileId)
                .setStartTime(startTime)
                .setEndTime(endTime)
                .setLocation("Online")
                .setOnline(true)
                .setMeetingLink(meetingLink)
                .setMaxStudents(maxStudents)
                .setCurrentStudents(0)
                .setTopic(topic)
                .setStatus(Session.SessionStatus.SCHEDULED)
                .build();
    }
}