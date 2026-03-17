package com.java.gindevp.service;

import com.java.gindevp.service.dto.AirlineDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.Airline}.
 */
public interface AirlineService {
    /**
     * Save a airline.
     *
     * @param airlineDTO the entity to save.
     * @return the persisted entity.
     */
    AirlineDTO save(AirlineDTO airlineDTO);

    /**
     * Updates a airline.
     *
     * @param airlineDTO the entity to update.
     * @return the persisted entity.
     */
    AirlineDTO update(AirlineDTO airlineDTO);

    /**
     * Partially updates a airline.
     *
     * @param airlineDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AirlineDTO> partialUpdate(AirlineDTO airlineDTO);

    /**
     * Get all the airlines with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<AirlineDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" airline.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AirlineDTO> findOne(Long id);

    /**
     * Delete the "id" airline.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
