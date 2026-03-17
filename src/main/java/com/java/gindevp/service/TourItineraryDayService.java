package com.java.gindevp.service;

import com.java.gindevp.service.dto.TourItineraryDayDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.TourItineraryDay}.
 */
public interface TourItineraryDayService {
    /**
     * Save a tourItineraryDay.
     *
     * @param tourItineraryDayDTO the entity to save.
     * @return the persisted entity.
     */
    TourItineraryDayDTO save(TourItineraryDayDTO tourItineraryDayDTO);

    /**
     * Updates a tourItineraryDay.
     *
     * @param tourItineraryDayDTO the entity to update.
     * @return the persisted entity.
     */
    TourItineraryDayDTO update(TourItineraryDayDTO tourItineraryDayDTO);

    /**
     * Partially updates a tourItineraryDay.
     *
     * @param tourItineraryDayDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TourItineraryDayDTO> partialUpdate(TourItineraryDayDTO tourItineraryDayDTO);

    /**
     * Get all the tourItineraryDays.
     *
     * @return the list of entities.
     */
    List<TourItineraryDayDTO> findAll();

    /**
     * Get all the tourItineraryDays with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TourItineraryDayDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" tourItineraryDay.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TourItineraryDayDTO> findOne(Long id);

    /**
     * Delete the "id" tourItineraryDay.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
