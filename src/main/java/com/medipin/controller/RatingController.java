package com.medipin.controller;

import com.medipin.entity.Rating;
import com.medipin.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/review")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<?> addReview(@RequestBody Map<String, Object> payload) {
        try {
            Long userId = ((Number) payload.get("user_id")).longValue();
            Long facilityId = ((Number) payload.get("facility_id")).longValue();
            int stars = ((Number) payload.get("stars")).intValue();
            String reviewText = (String) payload.get("review_text");

            Rating rating =
                    ratingService.addReview(userId, facilityId, stars, reviewText);

            return ResponseEntity.status(HttpStatus.CREATED).body(rating);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Failed to submit review"));
        }
    }

    @GetMapping("/{facilityId}")
    public ResponseEntity<List<Rating>> getReviews(
            @PathVariable Long facilityId
    ) {
        List<Rating> reviews =
                ratingService.getReviewsForFacility(facilityId);

        return ResponseEntity.ok(reviews);
    }
}
