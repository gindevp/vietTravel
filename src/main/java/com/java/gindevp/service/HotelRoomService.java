package com.java.gindevp.service;

import com.java.gindevp.service.dto.HotelRoomDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.HotelRoom}.
 */
public interface HotelRoomService {
    /**
     * Save a hotelRoom.
     *
     * @param hotelRoomDTO the entity to save.
     * @return the persisted entity.
     */
    HotelRoomDTO save(HotelRoomDTO hotelRoomDTO);

    /**
     * Updates a hotelRoom.
     *
     * @param hotelRoomDTO the entity to update.
     * @return the persisted entity.
     */
    HotelRoomDTO update(HotelRoomDTO hotelRoomDTO);

    /**
     * Partially updates a hotelRoom.
     *
     * @param hotelRoomDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<HotelRoomDTO> partialUpdate(HotelRoomDTO hotelRoomDTO);

    /**
     * Get all the hotelRooms with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<HotelRoomDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" hotelRoom.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<HotelRoomDTO> findOne(Long id);

    /**
     * Delete the "id" hotelRoom.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
