package com.medipin.service;

import com.medipin.dto.FacilityDTO;
import com.medipin.entity.Facility;
import com.medipin.repository.FacilityRepository;
import lombok.RequiredArgsConstructor;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FacilityService {

    private static final double SEARCH_RADIUS_METERS = 5000.0;

    private final FacilityRepository facilityRepository;
    private final GeometryFactory geometryFactory = new GeometryFactory();

    public List<Facility> getAllFacilities() {
        return facilityRepository.findAll();
    }

    public List<Facility> getFacilitiesByType(String type) {
        return facilityRepository.findByTypeIgnoreCase(type);
    }

    public Facility createFacility(Facility facility) {
        return facilityRepository.save(facility);
    }

    public Facility getFacilityById(Long id) {
        return facilityRepository.findById(id).orElse(null);
    }

    public List<FacilityDTO> getNearbyFacilities(double lat, double lng, String type) {
        Point point = geometryFactory.createPoint(new Coordinate(lng, lat));

        List<Object[]> results;

        if (type != null && !type.isBlank()) {
            results = facilityRepository
                    .findNearbyByTypeWithDistance(point, SEARCH_RADIUS_METERS, type);
        } else {
            results = facilityRepository
                    .findNearbyWithDistance(point, SEARCH_RADIUS_METERS);
        }

        return results.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private FacilityDTO mapToDTO(Object[] r) {
        return FacilityDTO.builder()
                .facilityId(((Number) r[0]).longValue())
                .name((String) r[1])
                .type((String) r[2])
                .address((String) r[3])
                .contact((String) r[4])
                .hours((String) r[5])
                .latitude(((Number) r[6]).doubleValue())
                .longitude(((Number) r[7]).doubleValue())
                .distanceMeters(((Number) r[8]).doubleValue())
                .build();
    }
}
