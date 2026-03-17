package com.java.gindevp.repository;

import com.java.gindevp.domain.TourReview;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TourReview entity.
 */
@Repository
public interface TourReviewRepository extends JpaRepository<TourReview, Long>, JpaSpecificationExecutor<TourReview> {
    @Query("select tourReview from TourReview tourReview where tourReview.reviewer.login = ?#{authentication.name}")
    List<TourReview> findByReviewerIsCurrentUser();

    default Optional<TourReview> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TourReview> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TourReview> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tourReview from TourReview tourReview left join fetch tourReview.booking left join fetch tourReview.tour left join fetch tourReview.reviewer",
        countQuery = "select count(tourReview) from TourReview tourReview"
    )
    Page<TourReview> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select tourReview from TourReview tourReview left join fetch tourReview.booking left join fetch tourReview.tour left join fetch tourReview.reviewer"
    )
    List<TourReview> findAllWithToOneRelationships();

    @Query(
        "select tourReview from TourReview tourReview left join fetch tourReview.booking left join fetch tourReview.tour left join fetch tourReview.reviewer where tourReview.id =:id"
    )
    Optional<TourReview> findOneWithToOneRelationships(@Param("id") Long id);
}
