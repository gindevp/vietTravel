package com.java.gindevp.repository;

import com.java.gindevp.domain.Passenger;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Passenger entity.
 */
@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    default Optional<Passenger> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Passenger> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Passenger> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select passenger from Passenger passenger left join fetch passenger.booking",
        countQuery = "select count(passenger) from Passenger passenger"
    )
    Page<Passenger> findAllWithToOneRelationships(Pageable pageable);

    @Query("select passenger from Passenger passenger left join fetch passenger.booking")
    List<Passenger> findAllWithToOneRelationships();

    @Query("select passenger from Passenger passenger left join fetch passenger.booking where passenger.id =:id")
    Optional<Passenger> findOneWithToOneRelationships(@Param("id") Long id);
}
