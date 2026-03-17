package com.java.gindevp.service;

import com.java.gindevp.service.dto.CustomerProfileDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.CustomerProfile}.
 */
public interface CustomerProfileService {
    /**
     * Save a customerProfile.
     *
     * @param customerProfileDTO the entity to save.
     * @return the persisted entity.
     */
    CustomerProfileDTO save(CustomerProfileDTO customerProfileDTO);

    /**
     * Updates a customerProfile.
     *
     * @param customerProfileDTO the entity to update.
     * @return the persisted entity.
     */
    CustomerProfileDTO update(CustomerProfileDTO customerProfileDTO);

    /**
     * Partially updates a customerProfile.
     *
     * @param customerProfileDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<CustomerProfileDTO> partialUpdate(CustomerProfileDTO customerProfileDTO);

    /**
     * Get all the customerProfiles.
     *
     * @return the list of entities.
     */
    List<CustomerProfileDTO> findAll();

    /**
     * Get all the customerProfiles with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<CustomerProfileDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" customerProfile.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<CustomerProfileDTO> findOne(Long id);

    /**
     * Delete the "id" customerProfile.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
