package com.java.gindevp.service;

import com.java.gindevp.service.dto.AgencyDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.Agency}.
 */
public interface AgencyService {
    /**
     * Save a agency.
     *
     * @param agencyDTO the entity to save.
     * @return the persisted entity.
     */
    AgencyDTO save(AgencyDTO agencyDTO);

    /**
     * Updates a agency.
     *
     * @param agencyDTO the entity to update.
     * @return the persisted entity.
     */
    AgencyDTO update(AgencyDTO agencyDTO);

    /**
     * Partially updates a agency.
     *
     * @param agencyDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<AgencyDTO> partialUpdate(AgencyDTO agencyDTO);

    /**
     * Get all the agencies.
     *
     * @return the list of entities.
     */
    List<AgencyDTO> findAll();

    /**
     * Get all the agencies with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<AgencyDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" agency.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<AgencyDTO> findOne(Long id);

    /**
     * Delete the "id" agency.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
