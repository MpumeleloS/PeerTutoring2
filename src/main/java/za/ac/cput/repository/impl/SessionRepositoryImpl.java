package za.ac.cput.repository.impl;

/* SessionRepositoryImpl.java
 * Implementation of SessionRepository
 * Author: [Ndouvhada Thabang ([240232216])
 * Date: 23 March 2026
 */


import za.ac.cput.domain.Session;
import za.ac.cput.repository.SessionRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class SessionRepositoryImpl implements SessionRepository {

    private static SessionRepositoryImpl repository = null;
    private final Map<Long, Session> sessionDB;

    private SessionRepositoryImpl() {
        this.sessionDB = new HashMap<>();
    }

    public static SessionRepositoryImpl getRepository() {
        if (repository == null) {
            repository = new SessionRepositoryImpl();
        }
        return repository;
    }

    @Override
    public Session create(Session session) {
        if (session == null) return null;
        sessionDB.put(session.getSessionId(), session);
        return session;
    }

    @Override
    public Optional<Session> read(Long id) {
        return Optional.ofNullable(sessionDB.get(id));
    }

    @Override
    public Session update(Session session) {
        if (session == null || !sessionDB.containsKey(session.getSessionId())) {
            return null;
        }
        sessionDB.put(session.getSessionId(), session);
        return session;
    }

    @Override
    public boolean delete(Long id) {
        return sessionDB.remove(id) != null;
    }

    @Override
    public List<Session> getAll() {
        return new ArrayList<>(sessionDB.values());
    }

    @Override
    public List<Session> findByTutorProfileId(Long tutorProfileId) {
        return sessionDB.values().stream()
                .filter(s -> s.getTutorProfileId().equals(tutorProfileId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Session> findByStatus(Session.SessionStatus status) {
        return sessionDB.values().stream()
                .filter(s -> s.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public List<Session> findUpcomingSessions(LocalDateTime from) {
        return sessionDB.values().stream()
                .filter(s -> s.getStartTime().isAfter(from))
                .collect(Collectors.toList());
    }

    @Override
    public List<Session> findByTopicContaining(String keyword) {
        return sessionDB.values().stream()
                .filter(s -> s.getTopic().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}