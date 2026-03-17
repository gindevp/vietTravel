package com.java.gindevp.repository;

import com.java.gindevp.domain.DepartureFlightOption;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DepartureFlightOption entity.
 */
@Repository
public interface DepartureFlightOptionRepository
    extends JpaRepository<DepartureFlightOption, Long>, JpaSpecificationExecutor<DepartureFlightOption> {
    void deleteByFlightFare_Flight_Id(Long flightId);

    default Optional<DepartureFlightOption> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DepartureFlightOption> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DepartureFlightOption> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select departureFlightOption from DepartureFlightOption departureFlightOption left join fetch departureFlightOption.departure left join fetch departureFlightOption.flightFare",
        countQuery = "select count(departureFlightOption) from DepartureFlightOption departureFlightOption"
    )
    Page<DepartureFlightOption> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select departureFlightOption from DepartureFlightOption departureFlightOption left join fetch departureFlightOption.departure left join fetch departureFlightOption.flightFare"
    )
    List<DepartureFlightOption> findAllWithToOneRelationships();

    @Query(
        "select departureFlightOption from DepartureFlightOption departureFlightOption left join fetch departureFlightOption.departure left join fetch departureFlightOption.flightFare where departureFlightOption.id =:id"
    )
    Optional<DepartureFlightOption> findOneWithToOneRelationships(@Param("id") Long id);
}
