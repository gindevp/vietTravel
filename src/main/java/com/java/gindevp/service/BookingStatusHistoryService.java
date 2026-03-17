package com.java.gindevp.service;

import com.java.gindevp.service.dto.BookingStatusHistoryDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.BookingStatusHistory}.
 */
public interface BookingStatusHistoryService {
    /**
     * Save a bookingStatusHistory.
     *
     * @param bookingStatusHistoryDTO the entity to save.
     * @return the persisted entity.
     */
    BookingStatusHistoryDTO save(BookingStatusHistoryDTO bookingStatusHistoryDTO);

    /**
     * Updates a bookingStatusHistory.
     *
     * @param bookingStatusHistoryDTO the entity to update.
     * @return the persisted entity.
     */
    BookingStatusHistoryDTO update(BookingStatusHistoryDTO bookingStatusHistoryDTO);

    /**
     * Partially updates a bookingStatusHistory.
     *
     * @param bookingStatusHistoryDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<BookingStatusHistoryDTO> partialUpdate(BookingStatusHistoryDTO bookingStatusHistoryDTO);

    /**
     * Get all the bookingStatusHistories.
     *
     * @return the list of entities.
     */
    List<BookingStatusHistoryDTO> findAll();

    /**
     * Get all the bookingStatusHistories with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<BookingStatusHistoryDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" bookingStatusHistory.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<BookingStatusHistoryDTO> findOne(Long id);

    /**
     * Delete the "id" bookingStatusHistory.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
