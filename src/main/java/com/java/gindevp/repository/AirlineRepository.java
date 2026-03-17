package com.java.gindevp.repository;

import com.java.gindevp.domain.Airline;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Airline entity.
 */
@Repository
public interface AirlineRepository extends JpaRepository<Airline, Long>, JpaSpecificationExecutor<Airline> {
    default Optional<Airline> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Airline> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Airline> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select airline from Airline airline left join fetch airline.agency",
        countQuery = "select count(airline) from Airline airline"
    )
    Page<Airline> findAllWithToOneRelationships(Pageable pageable);

    @Query("select airline from Airline airline left join fetch airline.agency")
    List<Airline> findAllWithToOneRelationships();

    @Query("select airline from Airline airline left join fetch airline.agency where airline.id =:id")
    Optional<Airline> findOneWithToOneRelationships(@Param("id") Long id);
}
