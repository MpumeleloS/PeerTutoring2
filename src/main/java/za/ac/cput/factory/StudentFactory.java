/* StudentFactory.java
 Factory interface for Student
 Author: Tsebo Moltinate Motsumi
 Student Number: 230074189
 Date: 16 March 2026
 */

package za.ac.cput.factory;

import za.ac.cput.domain.Student;
import za.ac.cput.util.Helper;
import java.time.LocalDate;

public class StudentFactory {
    public static Student createStudent(String firstName, String lastName,
                                        String email, String phoneNumber,
                                        LocalDate dateOfBirth) {

        if (Helper.isNullOrEmpty(firstName)) {
            throw new IllegalArgumentException("First name cannot be empty");
        }

        if (Helper.isNullOrEmpty(lastName)) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }

        if (!Helper.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }

        if (dateOfBirth == null) {
            throw new IllegalArgumentException("Date of birth cannot be null");
        }

        String formattedFirstName = Helper.capitalizeFirstLetter(firstName);
        String formattedLastName = Helper.capitalizeFirstLetter(lastName);

        Long id = Helper.generateLongId();

        return new Student.Builder()
                .setStudentId(id)
                .setFirstName(formattedFirstName)
                .setLastName(formattedLastName)
                .setEmail(email)
                .setPhoneNumber(phoneNumber)
                .setDateOfBirth(dateOfBirth)
                .setRegistrationDate(LocalDate.now())
                .setActive(true)
                .build();
    }
}

