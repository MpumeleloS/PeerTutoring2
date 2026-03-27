package za.ac.cput.factory;

import za.ac.cput.domain.Subject;
import za.ac.cput.util.Helper;

public class SubjectFactory {

    // unique ID generator
    private static long idCounter = 1;

    private static synchronized Long generateId() {
        return idCounter++;
    }

    // Existing 4-parameter method
    public static Subject createSubject(String code, String name,
                                        String description, int creditHours) {

        // Validation
        if (Helper.isNullOrEmpty(code)) {
            throw new IllegalArgumentException("Subject code required");
        }

        if (!Helper.isPositive(creditHours)) {
            throw new IllegalArgumentException("Credit hours must be positive");
        }

        Long id = generateId();

        return new Subject.Builder()
                .setSubjectId(id)
                .setCode(code.toUpperCase())
                .setName(Helper.capitalizeFirstLetter(name))
                .setDescription(description)
                .setCreditHours(creditHours)
                .build();
    }

    // 5-parameter method with department
    public static Subject createSubject(String code, String name,
                                        String description, int creditHours,
                                        String department) {

        // Validation
        if (Helper.isNullOrEmpty(code)) {
            throw new IllegalArgumentException("Subject code required");
        }

        if (!Helper.isPositive(creditHours)) {
            throw new IllegalArgumentException("Credit hours must be positive");
        }

        Long id = generateId();

        return new Subject.Builder()
                .setSubjectId(id)
                .setCode(code.toUpperCase())
                .setName(Helper.capitalizeFirstLetter(name))
                .setDescription(description)
                .setCreditHours(creditHours)
                .setDepartment(department)
                .build();
    }
}