package za.ac.cput.factory;

import za.ac.cput.domain.TutorProfile;

import java.math.BigDecimal;

public class TutorProfileFactory {

    public static TutorProfile createTutorProfile(Long profileId, Long studentId, Long subjectId,
                                                  String bio, BigDecimal hourlyRate,
                                                  int yearsExperience, String qualifications) {
        return new TutorProfile.Builder()
                .setProfileId(profileId)
                .setStudentId(studentId)
                .setSubjectId(subjectId)
                .setBio(bio)
                .setHourlyRate(hourlyRate)
                .setAvailable(true)
                .setYearsExperience(yearsExperience)
                .setQualifications(qualifications)
                .setAverageRating(0.0)
                .build();
    }

    public static TutorProfile createTutorProfile(Long profileId, Long studentId, Long subjectId,
                                                  BigDecimal hourlyRate) {
        return createTutorProfile(profileId, studentId, subjectId, "", hourlyRate, 0, "");
    }
}