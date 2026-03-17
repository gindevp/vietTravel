package com.java.gindevp.service;

import com.java.gindevp.service.dto.TourReviewDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.TourReview}.
 */
public interface TourReviewService {
    /**
     * Save a tourReview.
     *
     * @param tourReviewDTO the entity to save.
     * @return the persisted entity.
     */
    TourReviewDTO save(TourReviewDTO tourReviewDTO);

    /**
     * Updates a tourReview.
     *
     * @param tourReviewDTO the entity to update.
     * @return the persisted entity.
     */
    TourReviewDTO update(TourReviewDTO tourReviewDTO);

    /**
     * Partially updates a tourReview.
     *
     * @param tourReviewDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TourReviewDTO> partialUpdate(TourReviewDTO tourReviewDTO);

    /**
     * Get all the tourReviews with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TourReviewDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tourReview.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TourReviewDTO> findOne(Long id);

    /**
     * Delete the "id" tourReview.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
