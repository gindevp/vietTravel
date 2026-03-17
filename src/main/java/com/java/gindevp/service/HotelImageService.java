package com.java.gindevp.service;

import com.java.gindevp.service.dto.HotelImageDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.HotelImage}.
 */
public interface HotelImageService {
    /**
     * Save a hotelImage.
     *
     * @param hotelImageDTO the entity to save.
     * @return the persisted entity.
     */
    HotelImageDTO save(HotelImageDTO hotelImageDTO);

    /**
     * Updates a hotelImage.
     *
     * @param hotelImageDTO the entity to update.
     * @return the persisted entity.
     */
    HotelImageDTO update(HotelImageDTO hotelImageDTO);

    /**
     * Partially updates a hotelImage.
     *
     * @param hotelImageDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<HotelImageDTO> partialUpdate(HotelImageDTO hotelImageDTO);

    /**
     * Get all the hotelImages.
     *
     * @return the list of entities.
     */
    List<HotelImageDTO> findAll();

    /**
     * Get all the hotelImages with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<HotelImageDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" hotelImage.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<HotelImageDTO> findOne(Long id);

    /**
     * Delete the "id" hotelImage.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
