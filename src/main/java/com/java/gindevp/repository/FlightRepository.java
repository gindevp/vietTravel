package com.java.gindevp.repository;

import com.java.gindevp.domain.Flight;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Flight entity.
 */
@Repository
public interface FlightRepository extends JpaRepository<Flight, Long>, JpaSpecificationExecutor<Flight> {
    boolean existsByAirline_Id(Long airlineId);

    default Optional<Flight> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Flight> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Flight> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select flight from Flight flight left join fetch flight.airline",
        countQuery = "select count(flight) from Flight flight"
    )
    Page<Flight> findAllWithToOneRelationships(Pageable pageable);

    @Query("select flight from Flight flight left join fetch flight.airline")
    List<Flight> findAllWithToOneRelationships();

    @Query("select flight from Flight flight left join fetch flight.airline where flight.id =:id")
    Optional<Flight> findOneWithToOneRelationships(@Param("id") Long id);
}
