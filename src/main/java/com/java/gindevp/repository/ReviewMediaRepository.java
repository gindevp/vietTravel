package com.java.gindevp.repository;

import com.java.gindevp.domain.ReviewMedia;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ReviewMedia entity.
 */
@Repository
public interface ReviewMediaRepository extends JpaRepository<ReviewMedia, Long> {
    default Optional<ReviewMedia> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ReviewMedia> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ReviewMedia> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select reviewMedia from ReviewMedia reviewMedia left join fetch reviewMedia.review",
        countQuery = "select count(reviewMedia) from ReviewMedia reviewMedia"
    )
    Page<ReviewMedia> findAllWithToOneRelationships(Pageable pageable);

    @Query("select reviewMedia from ReviewMedia reviewMedia left join fetch reviewMedia.review")
    List<ReviewMedia> findAllWithToOneRelationships();

    @Query("select reviewMedia from ReviewMedia reviewMedia left join fetch reviewMedia.review where reviewMedia.id =:id")
    Optional<ReviewMedia> findOneWithToOneRelationships(@Param("id") Long id);
}
