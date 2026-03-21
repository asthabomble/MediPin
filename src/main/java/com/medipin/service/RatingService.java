package com.medipin.service;

import com.medipin.entity.Facility;
import com.medipin.entity.Rating;
import com.medipin.entity.User;
import com.medipin.repository.FacilityRepository;
import com.medipin.repository.RatingRepository;
import com.medipin.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final FacilityRepository facilityRepository;

    public Rating addReview(
            Long userId,
            Long facilityId,
            int stars,
            String reviewText
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        Facility facility = facilityRepository.findById(facilityId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Facility not found"));

        Rating rating = Rating.builder()
                .user(user)
                .facility(facility)
                .stars(stars)
                .reviewText(reviewText)
                .build();

        return ratingRepository.save(rating);
    }

    public List<Rating> getReviewsForFacility(Long facilityId) {
        return ratingRepository.findByFacility_FacilityId(facilityId);
    }
}
