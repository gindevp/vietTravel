package com.java.gindevp.repository;

import com.java.gindevp.domain.TourImage;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TourImage entity.
 */
@Repository
public interface TourImageRepository extends JpaRepository<TourImage, Long> {
    default Optional<TourImage> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TourImage> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TourImage> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tourImage from TourImage tourImage left join fetch tourImage.tour",
        countQuery = "select count(tourImage) from TourImage tourImage"
    )
    Page<TourImage> findAllWithToOneRelationships(Pageable pageable);

    @Query("select tourImage from TourImage tourImage left join fetch tourImage.tour")
    List<TourImage> findAllWithToOneRelationships();

    @Query("select tourImage from TourImage tourImage left join fetch tourImage.tour where tourImage.id =:id")
    Optional<TourImage> findOneWithToOneRelationships(@Param("id") Long id);

    @Query(
        value = "select tourImage from TourImage tourImage left join fetch tourImage.tour where tourImage.tour.id = :tourId order by tourImage.sortOrder asc",
        countQuery = "select count(tourImage) from TourImage tourImage where tourImage.tour.id = :tourId"
    )
    Page<TourImage> findPageByTourId(@Param("tourId") Long tourId, Pageable pageable);
}
