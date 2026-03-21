package com.medipin.repository;

import com.medipin.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByFacility_FacilityId(Long facilityId);
}
