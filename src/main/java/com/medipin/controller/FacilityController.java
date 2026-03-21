package com.medipin.controller;

import com.medipin.dto.FacilityDTO;
import com.medipin.entity.Facility;
import com.medipin.service.FacilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/facilities")
@RequiredArgsConstructor
public class FacilityController {

    private final FacilityService facilityService;

    @GetMapping
    public List<FacilityDTO> getAllFacilities() {
        return facilityService.getAllFacilities()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/hospitals")
    public List<FacilityDTO> getHospitals() {
        return facilityService.getFacilitiesByType("Hospital")
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/clinics")
    public List<FacilityDTO> getClinics() {
        return facilityService.getFacilitiesByType("Clinic")
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public FacilityDTO createFacility(@RequestBody Facility facility) {
        Facility saved = facilityService.createFacility(facility);
        return toDTO(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacilityDTO> getFacility(@PathVariable Long id) {
        Facility facility = facilityService.getFacilityById(id);

        if (facility == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(toDTO(facility));
    }

    @GetMapping("/nearby")
    public List<FacilityDTO> getNearbyFacilities(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(required = false) String type
    ) {
        return facilityService.getNearbyFacilities(lat, lng, type);
    }

    private FacilityDTO toDTO(Facility facility) {
        return new FacilityDTO(
                facility.getFacilityId(),
                facility.getName(),
                facility.getType(),
                facility.getAddress(),
                facility.getContact(),
                facility.getHours(),
                facility.getLatitude(),
                facility.getLongitude(),
                null
        );
    }
}
