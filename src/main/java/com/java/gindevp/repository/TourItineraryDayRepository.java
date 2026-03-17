package com.java.gindevp.repository;

import com.java.gindevp.domain.TourItineraryDay;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TourItineraryDay entity.
 */
@Repository
public interface TourItineraryDayRepository extends JpaRepository<TourItineraryDay, Long> {
    default Optional<TourItineraryDay> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TourItineraryDay> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TourItineraryDay> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tourItineraryDay from TourItineraryDay tourItineraryDay left join fetch tourItineraryDay.tour",
        countQuery = "select count(tourItineraryDay) from TourItineraryDay tourItineraryDay"
    )
    Page<TourItineraryDay> findAllWithToOneRelationships(Pageable pageable);

    @Query("select tourItineraryDay from TourItineraryDay tourItineraryDay left join fetch tourItineraryDay.tour")
    List<TourItineraryDay> findAllWithToOneRelationships();

    @Query(
        "select tourItineraryDay from TourItineraryDay tourItineraryDay left join fetch tourItineraryDay.tour where tourItineraryDay.id =:id"
    )
    Optional<TourItineraryDay> findOneWithToOneRelationships(@Param("id") Long id);
}
