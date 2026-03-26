/* Student.java
Student model class for Peer Tutoring System
 Author: Tsebo Moltinate Motsumi
 Student Number: 230074189
 Date: 16 March 2026
 */

package za.ac.cput;

import za.ac.cput.domain.Student;
import za.ac.cput.factory.StudentFactory;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Peer Tutoring Booking System Started!");
        System.out.println("========================================\n");

        for (int i = 1; i <= 5; i++) {
            Student student = StudentFactory.createStudent(
                    "Student" + i,
                    "LastName" + i,
                    "student" + i + "@cput.ac.za",
                    "081234567" + i,
                    LocalDate.of(2000, 1, i)
            );

            System.out.println("Created Student " + i + ":");
            System.out.println("  - ID: " + student.getStudentId());
            System.out.println("  - Name: " + student.getFirstName() + " " + student.getLastName());
            System.out.println("  - Email: " + student.getEmail());
            System.out.println("  - Phone: " + student.getPhoneNumber());
            System.out.println("  - Date of Birth: " + student.getDateOfBirth());
            System.out.println("  - Registered: " + student.getRegistrationDate());
            System.out.println();
        }

        System.out.println("========================================");
        System.out.println("Finished creating 5 students!");
        System.out.println("========================================");
    }
}
