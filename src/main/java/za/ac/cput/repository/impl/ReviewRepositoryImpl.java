package za.ac.cput.repository.impl;

/* ReviewRepositoryImpl.java
 * Implementation of ReviewRepository
 * Author: Ncebakazi Ndiza 231097379
 * Date: 22 March 2026
 */


import za.ac.cput.domain.Review;
import za.ac.cput.repository.ReviewRepository;

import java.util.*;
import java.util.stream.Collectors;

public class ReviewRepositoryImpl implements ReviewRepository {

    private static ReviewRepositoryImpl repository = null;
    private final Map<Long, Review> reviewDB;

    private ReviewRepositoryImpl() {
        this.reviewDB = new HashMap<>();
    }

    public static ReviewRepositoryImpl getRepository() {
        if (repository == null) {
            repository = new ReviewRepositoryImpl();
        }
        return repository;
    }

    @Override
    public Review create(Review review) {
        if (review == null) return null;
        reviewDB.put(review.getReviewId(), review);
        return review;
    }

    @Override
    public Optional<Review> read(Long id) {
        return Optional.ofNullable(reviewDB.get(id));
    }

    @Override
    public Review update(Review review) {
        if (review == null || !reviewDB.containsKey(review.getReviewId())) {
            return null;
        }
        reviewDB.put(review.getReviewId(), review);
        return review;
    }

    @Override
    public boolean delete(Long id) {
        return reviewDB.remove(id) != null;
    }

    @Override
    public List<Review> getAll() {
        return new ArrayList<>(reviewDB.values());
    }

    @Override
    public List<Review> findByTutorProfileId(Long tutorProfileId) {
        return reviewDB.values().stream()
                .filter(r -> r.getTutorProfileId().equals(tutorProfileId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Review> findByStudentId(Long studentId) {
        return reviewDB.values().stream()
                .filter(r -> r.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Review> findBySessionId(Long sessionId) {
        return reviewDB.values().stream()
                .filter(r -> r.getSessionId().equals(sessionId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Review> findByRating(int rating) {
        return reviewDB.values().stream()
                .filter(r -> r.getRating() == rating)
                .collect(Collectors.toList());
    }

    @Override
    public double getAverageRatingForTutor(Long tutorProfileId) {
        List<Review> reviews = findByTutorProfileId(tutorProfileId);
        if (reviews.isEmpty()) return 0.0;
        return reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
    }
}