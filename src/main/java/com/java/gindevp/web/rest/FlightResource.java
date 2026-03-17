package com.java.gindevp.web.rest;

import com.java.gindevp.repository.FlightRepository;
import com.java.gindevp.service.FlightQueryService;
import com.java.gindevp.service.FlightService;
import com.java.gindevp.service.criteria.FlightCriteria;
import com.java.gindevp.service.dto.FlightDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.Flight}.
 */
@RestController
@RequestMapping("/api/flights")
public class FlightResource {

    private static final Logger LOG = LoggerFactory.getLogger(FlightResource.class);

    private static final String ENTITY_NAME = "flight";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FlightService flightService;

    private final FlightRepository flightRepository;

    private final FlightQueryService flightQueryService;

    public FlightResource(FlightService flightService, FlightRepository flightRepository, FlightQueryService flightQueryService) {
        this.flightService = flightService;
        this.flightRepository = flightRepository;
        this.flightQueryService = flightQueryService;
    }

    /**
     * {@code POST  /flights} : Create a new flight.
     *
     * @param flightDTO the flightDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new flightDTO, or with status {@code 400 (Bad Request)} if the flight has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FlightDTO> createFlight(@Valid @RequestBody FlightDTO flightDTO) throws URISyntaxException {
        LOG.debug("REST request to save Flight : {}", flightDTO);
        if (flightDTO.getId() != null) {
            throw new BadRequestAlertException("A new flight cannot already have an ID", ENTITY_NAME, "idexists");
        }
        flightDTO = flightService.save(flightDTO);
        return ResponseEntity.created(new URI("/api/flights/" + flightDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, flightDTO.getId().toString()))
            .body(flightDTO);
    }

    /**
     * {@code PUT  /flights/:id} : Updates an existing flight.
     *
     * @param id the id of the flightDTO to save.
     * @param flightDTO the flightDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated flightDTO,
     * or with status {@code 400 (Bad Request)} if the flightDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the flightDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FlightDTO> updateFlight(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FlightDTO flightDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Flight : {}, {}", id, flightDTO);
        if (flightDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, flightDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!flightRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        flightDTO = flightService.update(flightDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, flightDTO.getId().toString()))
            .body(flightDTO);
    }

    /**
     * {@code PATCH  /flights/:id} : Partial updates given fields of an existing flight, field will ignore if it is null
     *
     * @param id the id of the flightDTO to save.
     * @param flightDTO the flightDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated flightDTO,
     * or with status {@code 400 (Bad Request)} if the flightDTO is not valid,
     * or with status {@code 404 (Not Found)} if the flightDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the flightDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FlightDTO> partialUpdateFlight(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FlightDTO flightDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Flight partially : {}, {}", id, flightDTO);
        if (flightDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, flightDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!flightRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FlightDTO> result = flightService.partialUpdate(flightDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, flightDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /flights} : get all the flights.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of flights in body.
     */
    @GetMapping("")
    public ResponseEntity<List<FlightDTO>> getAllFlights(
        FlightCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Flights by criteria: {}", criteria);

        Page<FlightDTO> page = flightQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /flights/count} : count all the flights.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countFlights(FlightCriteria criteria) {
        LOG.debug("REST request to count Flights by criteria: {}", criteria);
        return ResponseEntity.ok().body(flightQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /flights/:id} : get the "id" flight.
     *
     * @param id the id of the flightDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the flightDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FlightDTO> getFlight(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Flight : {}", id);
        Optional<FlightDTO> flightDTO = flightService.findOne(id);
        return ResponseUtil.wrapOrNotFound(flightDTO);
    }

    /**
     * {@code DELETE  /flights/:id} : delete the "id" flight.
     *
     * @param id the id of the flightDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Flight : {}", id);
        flightService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
