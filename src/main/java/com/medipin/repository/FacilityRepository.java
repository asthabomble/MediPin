package com.medipin.repository;

import com.medipin.entity.Facility;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FacilityRepository extends JpaRepository<Facility, Long> {

    List<Facility> findByTypeIgnoreCase(String type);

    @Query(value = """
        SELECT facility_id, name, type, address, contact, hours, latitude, longitude,
               ST_Distance(
                   geom::geography,
                   :point::geography
               ) AS distance_meters
        FROM facility
        WHERE ST_DWithin(
            geom::geography,
            :point::geography,
            :distance
        )
        ORDER BY distance_meters
        """, nativeQuery = true)
    List<Object[]> findNearbyWithDistance(
            @Param("point") Point point,
            @Param("distance") double distanceMeters
    );

    @Query(value = """
        SELECT facility_id, name, type, address, contact, hours, latitude, longitude,
               ST_Distance(
                   geom::geography,
                   :point::geography
               ) AS distance_meters
        FROM facility
        WHERE LOWER(type) = LOWER(:type)
          AND ST_DWithin(
              geom::geography,
              :point::geography,
              :distance
          )
        ORDER BY distance_meters
        """, nativeQuery = true)
    List<Object[]> findNearbyByTypeWithDistance(
            @Param("point") Point point,
            @Param("distance") double distanceMeters,
            @Param("type") String type
    );
}
