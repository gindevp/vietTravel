package com.java.gindevp.service;

import com.java.gindevp.service.dto.TourImageDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.TourImage}.
 */
public interface TourImageService {
    /**
     * Save a tourImage.
     *
     * @param tourImageDTO the entity to save.
     * @return the persisted entity.
     */
    TourImageDTO save(TourImageDTO tourImageDTO);

    /**
     * Updates a tourImage.
     *
     * @param tourImageDTO the entity to update.
     * @return the persisted entity.
     */
    TourImageDTO update(TourImageDTO tourImageDTO);

    /**
     * Partially updates a tourImage.
     *
     * @param tourImageDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TourImageDTO> partialUpdate(TourImageDTO tourImageDTO);

    /**
     * Get all the tourImages.
     *
     * @return the list of entities.
     */
    List<TourImageDTO> findAll();

    /**
     * Get all the tourImages with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TourImageDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tourImage.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TourImageDTO> findOne(Long id);

    /**
     * Get TourImages for a specific tour id.
     *
     * @param tourId tour id
     * @param pageable paging information
     * @return list of tour images for that tour
     */
    List<TourImageDTO> findByTourId(Long tourId, Pageable pageable);

    /**
     * Delete the "id" tourImage.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
