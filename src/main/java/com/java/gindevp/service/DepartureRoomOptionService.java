package com.java.gindevp.service;

import com.java.gindevp.service.dto.DepartureRoomOptionDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.DepartureRoomOption}.
 */
public interface DepartureRoomOptionService {
    /**
     * Save a departureRoomOption.
     *
     * @param departureRoomOptionDTO the entity to save.
     * @return the persisted entity.
     */
    DepartureRoomOptionDTO save(DepartureRoomOptionDTO departureRoomOptionDTO);

    /**
     * Updates a departureRoomOption.
     *
     * @param departureRoomOptionDTO the entity to update.
     * @return the persisted entity.
     */
    DepartureRoomOptionDTO update(DepartureRoomOptionDTO departureRoomOptionDTO);

    /**
     * Partially updates a departureRoomOption.
     *
     * @param departureRoomOptionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<DepartureRoomOptionDTO> partialUpdate(DepartureRoomOptionDTO departureRoomOptionDTO);

    /**
     * Get all the departureRoomOptions with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<DepartureRoomOptionDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" departureRoomOption.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<DepartureRoomOptionDTO> findOne(Long id);

    /**
     * Delete the "id" departureRoomOption.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
