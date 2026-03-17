package com.java.gindevp.web.rest;

import com.java.gindevp.repository.TourDepartureRepository;
import com.java.gindevp.service.TourDepartureQueryService;
import com.java.gindevp.service.TourDepartureService;
import com.java.gindevp.service.criteria.TourDepartureCriteria;
import com.java.gindevp.service.dto.TourDepartureDTO;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.java.gindevp.domain.TourDeparture}.
 */
@RestController
@RequestMapping("/api/tour-departures")
public class TourDepartureResource {

    private static final Logger LOG = LoggerFactory.getLogger(TourDepartureResource.class);

    private static final String ENTITY_NAME = "tourDeparture";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TourDepartureService tourDepartureService;

    private final TourDepartureRepository tourDepartureRepository;

    private final TourDepartureQueryService tourDepartureQueryService;

    public TourDepartureResource(
        TourDepartureService tourDepartureService,
        TourDepartureRepository tourDepartureRepository,
        TourDepartureQueryService tourDepartureQueryService
    ) {
        this.tourDepartureService = tourDepartureService;
        this.tourDepartureRepository = tourDepartureRepository;
        this.tourDepartureQueryService = tourDepartureQueryService;
    }

    /**
     * {@code POST  /tour-departures} : Create a new tourDeparture.
     *
     * @param tourDepartureDTO the tourDepartureDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tourDepartureDTO, or with status {@code 400 (Bad Request)} if the tourDeparture has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TourDepartureDTO> createTourDeparture(@Valid @RequestBody TourDepartureDTO tourDepartureDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TourDeparture : {}", tourDepartureDTO);
        if (tourDepartureDTO.getId() != null) {
            throw new BadRequestAlertException("A new tourDeparture cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tourDepartureDTO = tourDepartureService.save(tourDepartureDTO);
        return ResponseEntity.created(new URI("/api/tour-departures/" + tourDepartureDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tourDepartureDTO.getId().toString()))
            .body(tourDepartureDTO);
    }

    /**
     * {@code PUT  /tour-departures/:id} : Updates an existing tourDeparture.
     *
     * @param id the id of the tourDepartureDTO to save.
     * @param tourDepartureDTO the tourDepartureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourDepartureDTO,
     * or with status {@code 400 (Bad Request)} if the tourDepartureDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tourDepartureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TourDepartureDTO> updateTourDeparture(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TourDepartureDTO tourDepartureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TourDeparture : {}, {}", id, tourDepartureDTO);
        if (tourDepartureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourDepartureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourDepartureRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tourDepartureDTO = tourDepartureService.update(tourDepartureDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourDepartureDTO.getId().toString()))
            .body(tourDepartureDTO);
    }

    /**
     * {@code PATCH  /tour-departures/:id} : Partial updates given fields of an existing tourDeparture, field will ignore if it is null
     *
     * @param id the id of the tourDepartureDTO to save.
     * @param tourDepartureDTO the tourDepartureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourDepartureDTO,
     * or with status {@code 400 (Bad Request)} if the tourDepartureDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tourDepartureDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tourDepartureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TourDepartureDTO> partialUpdateTourDeparture(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TourDepartureDTO tourDepartureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TourDeparture partially : {}, {}", id, tourDepartureDTO);
        if (tourDepartureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourDepartureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourDepartureRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TourDepartureDTO> result = tourDepartureService.partialUpdate(tourDepartureDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourDepartureDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tour-departures} : get all the tourDepartures.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tourDepartures in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TourDepartureDTO>> getAllTourDepartures(
        TourDepartureCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get TourDepartures by criteria: {}", criteria);

        Page<TourDepartureDTO> page = tourDepartureQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tour-departures/count} : count all the tourDepartures.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTourDepartures(TourDepartureCriteria criteria) {
        LOG.debug("REST request to count TourDepartures by criteria: {}", criteria);
        return ResponseEntity.ok().body(tourDepartureQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /tour-departures/:id} : get the "id" tourDeparture.
     *
     * @param id the id of the tourDepartureDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tourDepartureDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TourDepartureDTO> getTourDeparture(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TourDeparture : {}", id);
        Optional<TourDepartureDTO> tourDepartureDTO = tourDepartureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tourDepartureDTO);
    }

    /**
     * {@code DELETE  /tour-departures/:id} : delete the "id" tourDeparture.
     *
     * @param id the id of the tourDepartureDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTourDeparture(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TourDeparture : {}", id);
        tourDepartureService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
