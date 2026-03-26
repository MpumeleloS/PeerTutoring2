/*StudentRepositoryImpl.java
 Implementation of StudentRepository
 Author: Tsebo Moltinate Motsumi
 Student Number: 230074189
 Date: 22 March 2026
 */

package za.ac.cput.repository.impl;
import za.ac.cput.domain.Student;
import za.ac.cput.repository.StudentRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Singleton implementation of StudentRepository
 */
public class StudentRepositoryImpl implements StudentRepository {

    private static StudentRepositoryImpl repository = null;
    private final Map<Long, Student> studentDB;

    private StudentRepositoryImpl() {
        this.studentDB = new HashMap<>();
    }

    public static StudentRepositoryImpl getRepository() {
        if (repository == null) {
            repository = new StudentRepositoryImpl();
        }
        return repository;
    }

    @Override
    public Student create(Student student) {
        if (student == null) return null;
        studentDB.put(student.getStudentId(), student);
        return student;
    }

    @Override
    public Optional<Student> read(Long id) {
        return Optional.ofNullable(studentDB.get(id));
    }

    @Override
    public Student update(Student student) {
        if (student == null || !studentDB.containsKey(student.getStudentId())) {
            return null;
        }
        studentDB.put(student.getStudentId(), student);
        return student;
    }

    @Override
    public boolean delete(Long id) {
        return studentDB.remove(id) != null;
    }

    @Override
    public List<Student> getAll() {
        return new ArrayList<>(studentDB.values());
    }

    @Override
    public List<Student> findByLastName(String lastName) {
        return studentDB.values().stream()
                .filter(s -> s.getLastName().equalsIgnoreCase(lastName))
                .collect(Collectors.toList());
    }

    @Override
    public List<Student> findByEmail(String email) {
        return studentDB.values().stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email))
                .collect(Collectors.toList());
    }

    @Override
    public List<Student> findActiveStudents() {
        return studentDB.values().stream()
                .filter(Student::isActive)
                .collect(Collectors.toList());
    }
}

