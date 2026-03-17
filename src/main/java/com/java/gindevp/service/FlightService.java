package com.java.gindevp.service;

import com.java.gindevp.service.dto.FlightDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.Flight}.
 */
public interface FlightService {
    /**
     * Save a flight.
     *
     * @param flightDTO the entity to save.
     * @return the persisted entity.
     */
    FlightDTO save(FlightDTO flightDTO);

    /**
     * Updates a flight.
     *
     * @param flightDTO the entity to update.
     * @return the persisted entity.
     */
    FlightDTO update(FlightDTO flightDTO);

    /**
     * Partially updates a flight.
     *
     * @param flightDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FlightDTO> partialUpdate(FlightDTO flightDTO);

    /**
     * Get all the flights with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<FlightDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" flight.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FlightDTO> findOne(Long id);

    /**
     * Delete the "id" flight.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
