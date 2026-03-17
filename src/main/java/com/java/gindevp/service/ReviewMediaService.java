package com.java.gindevp.service;

import com.java.gindevp.service.dto.ReviewMediaDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.ReviewMedia}.
 */
public interface ReviewMediaService {
    /**
     * Save a reviewMedia.
     *
     * @param reviewMediaDTO the entity to save.
     * @return the persisted entity.
     */
    ReviewMediaDTO save(ReviewMediaDTO reviewMediaDTO);

    /**
     * Updates a reviewMedia.
     *
     * @param reviewMediaDTO the entity to update.
     * @return the persisted entity.
     */
    ReviewMediaDTO update(ReviewMediaDTO reviewMediaDTO);

    /**
     * Partially updates a reviewMedia.
     *
     * @param reviewMediaDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ReviewMediaDTO> partialUpdate(ReviewMediaDTO reviewMediaDTO);

    /**
     * Get all the reviewMedias.
     *
     * @return the list of entities.
     */
    List<ReviewMediaDTO> findAll();

    /**
     * Get all the reviewMedias with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ReviewMediaDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" reviewMedia.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ReviewMediaDTO> findOne(Long id);

    /**
     * Delete the "id" reviewMedia.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
