package com.java.gindevp.service;

import com.java.gindevp.service.dto.DepartureFlightOptionDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.DepartureFlightOption}.
 */
public interface DepartureFlightOptionService {
    /**
     * Save a departureFlightOption.
     *
     * @param departureFlightOptionDTO the entity to save.
     * @return the persisted entity.
     */
    DepartureFlightOptionDTO save(DepartureFlightOptionDTO departureFlightOptionDTO);

    /**
     * Updates a departureFlightOption.
     *
     * @param departureFlightOptionDTO the entity to update.
     * @return the persisted entity.
     */
    DepartureFlightOptionDTO update(DepartureFlightOptionDTO departureFlightOptionDTO);

    /**
     * Partially updates a departureFlightOption.
     *
     * @param departureFlightOptionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DepartureFlightOptionDTO> partialUpdate(DepartureFlightOptionDTO departureFlightOptionDTO);

    /**
     * Get all the departureFlightOptions with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DepartureFlightOptionDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" departureFlightOption.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DepartureFlightOptionDTO> findOne(Long id);

    /**
     * Delete the "id" departureFlightOption.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
