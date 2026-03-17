package com.java.gindevp.service;

import com.java.gindevp.service.dto.FlightFareDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.FlightFare}.
 */
public interface FlightFareService {
    /**
     * Save a flightFare.
     *
     * @param flightFareDTO the entity to save.
     * @return the persisted entity.
     */
    FlightFareDTO save(FlightFareDTO flightFareDTO);

    /**
     * Updates a flightFare.
     *
     * @param flightFareDTO the entity to update.
     * @return the persisted entity.
     */
    FlightFareDTO update(FlightFareDTO flightFareDTO);

    /**
     * Partially updates a flightFare.
     *
     * @param flightFareDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<FlightFareDTO> partialUpdate(FlightFareDTO flightFareDTO);

    /**
     * Get all the flightFares.
     *
     * @return the list of entities.
     */
    List<FlightFareDTO> findAll();

    /**
     * Get all the flightFares with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<FlightFareDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" flightFare.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<FlightFareDTO> findOne(Long id);

    /**
     * Delete the "id" flightFare.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
