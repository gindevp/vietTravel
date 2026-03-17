package com.java.gindevp.service;

import com.java.gindevp.service.dto.ContactRequestDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.ContactRequest}.
 */
public interface ContactRequestService {
    /**
     * Save a contactRequest.
     *
     * @param contactRequestDTO the entity to save.
     * @return the persisted entity.
     */
    ContactRequestDTO save(ContactRequestDTO contactRequestDTO);

    /**
     * Updates a contactRequest.
     *
     * @param contactRequestDTO the entity to update.
     * @return the persisted entity.
     */
    ContactRequestDTO update(ContactRequestDTO contactRequestDTO);

    /**
     * Partially updates a contactRequest.
     *
     * @param contactRequestDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<ContactRequestDTO> partialUpdate(ContactRequestDTO contactRequestDTO);

    /**
     * Get all the contactRequests with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<ContactRequestDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" contactRequest.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<ContactRequestDTO> findOne(Long id);

    /**
     * Delete the "id" contactRequest.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
