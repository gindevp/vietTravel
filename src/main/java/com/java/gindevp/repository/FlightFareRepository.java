package com.java.gindevp.repository;

import com.java.gindevp.domain.FlightFare;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FlightFare entity.
 */
@Repository
public interface FlightFareRepository extends JpaRepository<FlightFare, Long> {
    void deleteByFlight_Id(Long flightId);

    default Optional<FlightFare> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FlightFare> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FlightFare> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select flightFare from FlightFare flightFare left join fetch flightFare.flight",
        countQuery = "select count(flightFare) from FlightFare flightFare"
    )
    Page<FlightFare> findAllWithToOneRelationships(Pageable pageable);

    @Query("select flightFare from FlightFare flightFare left join fetch flightFare.flight")
    List<FlightFare> findAllWithToOneRelationships();

    @Query("select flightFare from FlightFare flightFare left join fetch flightFare.flight where flightFare.id =:id")
    Optional<FlightFare> findOneWithToOneRelationships(@Param("id") Long id);
}
