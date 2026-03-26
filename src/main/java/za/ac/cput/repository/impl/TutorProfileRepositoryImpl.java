package za.ac.cput.repository.impl;

/* TutorProfileRepositoryImpl.java
 * Implementation of TutorProfileRepository
 * Author: Rose Molakeng (231173164)
 * Date: 23 March 2026
 */


import za.ac.cput.domain.TutorProfile;
import za.ac.cput.repository.TutorProfileRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class TutorProfileRepositoryImpl implements TutorProfileRepository {

    private static TutorProfileRepositoryImpl repository = null;
    private final Map<Long, TutorProfile> tutorProfileDB;

    private TutorProfileRepositoryImpl() {
        this.tutorProfileDB = new HashMap<>();
    }

    public static TutorProfileRepositoryImpl getRepository() {
        if (repository == null) {
            repository = new TutorProfileRepositoryImpl();
        }
        return repository;
    }

    @Override
    public TutorProfile create(TutorProfile tutorProfile) {
        if (tutorProfile == null) return null;
        tutorProfileDB.put(tutorProfile.getProfileId(), tutorProfile);
        return tutorProfile;
    }

    @Override
    public Optional<TutorProfile> read(Long id) {
        return Optional.ofNullable(tutorProfileDB.get(id));
    }

    @Override
    public TutorProfile update(TutorProfile tutorProfile) {
        if (tutorProfile == null || !tutorProfileDB.containsKey(tutorProfile.getProfileId())) {
            return null;
        }
        tutorProfileDB.put(tutorProfile.getProfileId(), tutorProfile);
        return tutorProfile;
    }

    @Override
    public boolean delete(Long id) {
        return tutorProfileDB.remove(id) != null;
    }

    @Override
    public List<TutorProfile> getAll() {
        return new ArrayList<>(tutorProfileDB.values());
    }

    @Override
    public List<TutorProfile> findBySubjectId(Long subjectId) {
        return tutorProfileDB.values().stream()
                .filter(tp -> tp.getSubjectId().equals(subjectId))
                .collect(Collectors.toList());
    }

    @Override
    public List<TutorProfile> findByStudentId(Long studentId) {
        return tutorProfileDB.values().stream()
                .filter(tp -> tp.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    @Override
    public List<TutorProfile> findAvailableTutors() {
        return tutorProfileDB.values().stream()
                .filter(TutorProfile::isAvailable)
                .collect(Collectors.toList());
    }

    @Override
    public List<TutorProfile> findByHourlyRateLessThan(BigDecimal maxRate) {
        return tutorProfileDB.values().stream()
                .filter(tp -> tp.getHourlyRate().compareTo(maxRate) <= 0)
                .collect(Collectors.toList());
    }
}
