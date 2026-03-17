package com.java.gindevp.service;

import com.java.gindevp.service.dto.TourDepartureDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.TourDeparture}.
 */
public interface TourDepartureService {
    /**
     * Save a tourDeparture.
     *
     * @param tourDepartureDTO the entity to save.
     * @return the persisted entity.
     */
    TourDepartureDTO save(TourDepartureDTO tourDepartureDTO);

    /**
     * Updates a tourDeparture.
     *
     * @param tourDepartureDTO the entity to update.
     * @return the persisted entity.
     */
    TourDepartureDTO update(TourDepartureDTO tourDepartureDTO);

    /**
     * Partially updates a tourDeparture.
     *
     * @param tourDepartureDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TourDepartureDTO> partialUpdate(TourDepartureDTO tourDepartureDTO);

    /**
     * Get all the tourDepartures with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TourDepartureDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tourDeparture.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TourDepartureDTO> findOne(Long id);

    /**
     * Delete the "id" tourDeparture.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
