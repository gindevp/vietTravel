package com.java.gindevp.web.rest;

import com.java.gindevp.repository.TourItineraryDayRepository;
import com.java.gindevp.service.TourItineraryDayService;
import com.java.gindevp.service.dto.TourItineraryDayDTO;
import com.java.gindevp.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.java.gindevp.domain.TourItineraryDay}.
 */
@RestController
@RequestMapping("/api/tour-itinerary-days")
public class TourItineraryDayResource {

    private static final Logger LOG = LoggerFactory.getLogger(TourItineraryDayResource.class);

    private static final String ENTITY_NAME = "tourItineraryDay";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TourItineraryDayService tourItineraryDayService;

    private final TourItineraryDayRepository tourItineraryDayRepository;

    public TourItineraryDayResource(
        TourItineraryDayService tourItineraryDayService,
        TourItineraryDayRepository tourItineraryDayRepository
    ) {
        this.tourItineraryDayService = tourItineraryDayService;
        this.tourItineraryDayRepository = tourItineraryDayRepository;
    }

    /**
     * {@code POST  /tour-itinerary-days} : Create a new tourItineraryDay.
     *
     * @param tourItineraryDayDTO the tourItineraryDayDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tourItineraryDayDTO, or with status {@code 400 (Bad Request)} if the tourItineraryDay has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TourItineraryDayDTO> createTourItineraryDay(@Valid @RequestBody TourItineraryDayDTO tourItineraryDayDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TourItineraryDay : {}", tourItineraryDayDTO);
        if (tourItineraryDayDTO.getId() != null) {
            throw new BadRequestAlertException("A new tourItineraryDay cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tourItineraryDayDTO = tourItineraryDayService.save(tourItineraryDayDTO);
        return ResponseEntity.created(new URI("/api/tour-itinerary-days/" + tourItineraryDayDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tourItineraryDayDTO.getId().toString()))
            .body(tourItineraryDayDTO);
    }

    /**
     * {@code PUT  /tour-itinerary-days/:id} : Updates an existing tourItineraryDay.
     *
     * @param id the id of the tourItineraryDayDTO to save.
     * @param tourItineraryDayDTO the tourItineraryDayDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourItineraryDayDTO,
     * or with status {@code 400 (Bad Request)} if the tourItineraryDayDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tourItineraryDayDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TourItineraryDayDTO> updateTourItineraryDay(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TourItineraryDayDTO tourItineraryDayDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TourItineraryDay : {}, {}", id, tourItineraryDayDTO);
        if (tourItineraryDayDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourItineraryDayDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourItineraryDayRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tourItineraryDayDTO = tourItineraryDayService.update(tourItineraryDayDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourItineraryDayDTO.getId().toString()))
            .body(tourItineraryDayDTO);
    }

    /**
     * {@code PATCH  /tour-itinerary-days/:id} : Partial updates given fields of an existing tourItineraryDay, field will ignore if it is null
     *
     * @param id the id of the tourItineraryDayDTO to save.
     * @param tourItineraryDayDTO the tourItineraryDayDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourItineraryDayDTO,
     * or with status {@code 400 (Bad Request)} if the tourItineraryDayDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tourItineraryDayDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tourItineraryDayDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TourItineraryDayDTO> partialUpdateTourItineraryDay(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TourItineraryDayDTO tourItineraryDayDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TourItineraryDay partially : {}, {}", id, tourItineraryDayDTO);
        if (tourItineraryDayDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourItineraryDayDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourItineraryDayRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TourItineraryDayDTO> result = tourItineraryDayService.partialUpdate(tourItineraryDayDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourItineraryDayDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tour-itinerary-days} : get all the tourItineraryDays.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tourItineraryDays in body.
     */
    @GetMapping("")
    public List<TourItineraryDayDTO> getAllTourItineraryDays(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all TourItineraryDays");
        return tourItineraryDayService.findAll();
    }

    /**
     * {@code GET  /tour-itinerary-days/:id} : get the "id" tourItineraryDay.
     *
     * @param id the id of the tourItineraryDayDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tourItineraryDayDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TourItineraryDayDTO> getTourItineraryDay(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TourItineraryDay : {}", id);
        Optional<TourItineraryDayDTO> tourItineraryDayDTO = tourItineraryDayService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tourItineraryDayDTO);
    }

    /**
     * {@code DELETE  /tour-itinerary-days/:id} : delete the "id" tourItineraryDay.
     *
     * @param id the id of the tourItineraryDayDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTourItineraryDay(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TourItineraryDay : {}", id);
        tourItineraryDayService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
