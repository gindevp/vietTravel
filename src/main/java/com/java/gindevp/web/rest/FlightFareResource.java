package com.java.gindevp.web.rest;

import com.java.gindevp.repository.FlightFareRepository;
import com.java.gindevp.service.FlightFareService;
import com.java.gindevp.service.dto.FlightFareDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.FlightFare}.
 */
@RestController
@RequestMapping("/api/flight-fares")
public class FlightFareResource {

    private static final Logger LOG = LoggerFactory.getLogger(FlightFareResource.class);

    private static final String ENTITY_NAME = "flightFare";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final FlightFareService flightFareService;

    private final FlightFareRepository flightFareRepository;

    public FlightFareResource(FlightFareService flightFareService, FlightFareRepository flightFareRepository) {
        this.flightFareService = flightFareService;
        this.flightFareRepository = flightFareRepository;
    }

    /**
     * {@code POST  /flight-fares} : Create a new flightFare.
     *
     * @param flightFareDTO the flightFareDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new flightFareDTO, or with status {@code 400 (Bad Request)} if the flightFare has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<FlightFareDTO> createFlightFare(@Valid @RequestBody FlightFareDTO flightFareDTO) throws URISyntaxException {
        LOG.debug("REST request to save FlightFare : {}", flightFareDTO);
        if (flightFareDTO.getId() != null) {
            throw new BadRequestAlertException("A new flightFare cannot already have an ID", ENTITY_NAME, "idexists");
        }
        flightFareDTO = flightFareService.save(flightFareDTO);
        return ResponseEntity.created(new URI("/api/flight-fares/" + flightFareDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, flightFareDTO.getId().toString()))
            .body(flightFareDTO);
    }

    /**
     * {@code PUT  /flight-fares/:id} : Updates an existing flightFare.
     *
     * @param id the id of the flightFareDTO to save.
     * @param flightFareDTO the flightFareDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated flightFareDTO,
     * or with status {@code 400 (Bad Request)} if the flightFareDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the flightFareDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FlightFareDTO> updateFlightFare(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody FlightFareDTO flightFareDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update FlightFare : {}, {}", id, flightFareDTO);
        if (flightFareDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, flightFareDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!flightFareRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        flightFareDTO = flightFareService.update(flightFareDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, flightFareDTO.getId().toString()))
            .body(flightFareDTO);
    }

    /**
     * {@code PATCH  /flight-fares/:id} : Partial updates given fields of an existing flightFare, field will ignore if it is null
     *
     * @param id the id of the flightFareDTO to save.
     * @param flightFareDTO the flightFareDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated flightFareDTO,
     * or with status {@code 400 (Bad Request)} if the flightFareDTO is not valid,
     * or with status {@code 404 (Not Found)} if the flightFareDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the flightFareDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<FlightFareDTO> partialUpdateFlightFare(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody FlightFareDTO flightFareDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update FlightFare partially : {}, {}", id, flightFareDTO);
        if (flightFareDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, flightFareDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!flightFareRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<FlightFareDTO> result = flightFareService.partialUpdate(flightFareDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, flightFareDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /flight-fares} : get all the flightFares.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of flightFares in body.
     */
    @GetMapping("")
    public List<FlightFareDTO> getAllFlightFares(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all FlightFares");
        return flightFareService.findAll();
    }

    /**
     * {@code GET  /flight-fares/:id} : get the "id" flightFare.
     *
     * @param id the id of the flightFareDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the flightFareDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FlightFareDTO> getFlightFare(@PathVariable("id") Long id) {
        LOG.debug("REST request to get FlightFare : {}", id);
        Optional<FlightFareDTO> flightFareDTO = flightFareService.findOne(id);
        return ResponseUtil.wrapOrNotFound(flightFareDTO);
    }

    /**
     * {@code DELETE  /flight-fares/:id} : delete the "id" flightFare.
     *
     * @param id the id of the flightFareDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlightFare(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete FlightFare : {}", id);
        flightFareService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
