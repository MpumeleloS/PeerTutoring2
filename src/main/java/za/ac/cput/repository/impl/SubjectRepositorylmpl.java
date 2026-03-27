package za.ac.cput.repository.impl;

/* SubjectRepositoryImpl.java
 * Implementation of SubjectRepository
 * Author: [Your Name] ([Student Number])
 * Date: 23 March 2026
 */


import za.ac.cput.domain.Subject;
import za.ac.cput.repository.SubjectRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class SubjectRepositorylmpl implements SubjectRepository {

    private static SubjectRepositorylmpl repository = null;
    private final Map<Long, Subject> subjectDB;

    private SubjectRepositorylmpl() {
        this.subjectDB = new HashMap<>();
    }

    public static SubjectRepositorylmpl getRepository() {
        if (repository == null) {
            repository = new SubjectRepositorylmpl();
        }
        return repository;
    }

    @Override
    public Subject create(Subject subject) {
        if (subject == null) return null;
        subjectDB.put(subject.getSubjectId(), subject);
        return subject;
    }

    @Override
    public Optional<Subject> read(Long id) {
        return Optional.ofNullable(subjectDB.get(id));
    }

    @Override
    public Subject update(Subject subject) {
        if (subject == null || !subjectDB.containsKey(subject.getSubjectId())) {
            return null;
        }
        subjectDB.put(subject.getSubjectId(), subject);
        return subject;
    }

    @Override
    public boolean delete(Long id) {
        return subjectDB.remove(id) != null;
    }

    @Override
    public List<Subject> getAll() {
        return new ArrayList<>(subjectDB.values());
    }

    @Override
    public List<Subject> findByDepartment(String department) {
        return subjectDB.values().stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    @Override
    public Subject findByCode(String code) {
        return subjectDB.values().stream()
                .filter(s -> s.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Subject> findByNameContaining(String keyword) {
        return subjectDB.values().stream()
                .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
