package com.java.gindevp.service;

import com.java.gindevp.service.dto.HotelDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.Hotel}.
 */
public interface HotelService {
    /**
     * Save a hotel.
     *
     * @param hotelDTO the entity to save.
     * @return the persisted entity.
     */
    HotelDTO save(HotelDTO hotelDTO);

    /**
     * Updates a hotel.
     *
     * @param hotelDTO the entity to update.
     * @return the persisted entity.
     */
    HotelDTO update(HotelDTO hotelDTO);

    /**
     * Partially updates a hotel.
     *
     * @param hotelDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<HotelDTO> partialUpdate(HotelDTO hotelDTO);

    /**
     * Get all the hotels with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<HotelDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" hotel.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<HotelDTO> findOne(Long id);

    /**
     * Delete the "id" hotel.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
