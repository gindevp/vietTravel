package com.java.gindevp.repository;

import com.java.gindevp.domain.TourDeparture;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TourDeparture entity.
 */
@Repository
public interface TourDepartureRepository extends JpaRepository<TourDeparture, Long>, JpaSpecificationExecutor<TourDeparture> {
    default Optional<TourDeparture> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TourDeparture> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TourDeparture> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tourDeparture from TourDeparture tourDeparture left join fetch tourDeparture.tour",
        countQuery = "select count(tourDeparture) from TourDeparture tourDeparture"
    )
    Page<TourDeparture> findAllWithToOneRelationships(Pageable pageable);

    @Query("select tourDeparture from TourDeparture tourDeparture left join fetch tourDeparture.tour")
    List<TourDeparture> findAllWithToOneRelationships();

    @Query("select tourDeparture from TourDeparture tourDeparture left join fetch tourDeparture.tour where tourDeparture.id =:id")
    Optional<TourDeparture> findOneWithToOneRelationships(@Param("id") Long id);
}
