package com.java.gindevp.web.rest;

import com.java.gindevp.repository.AirlineRepository;
import com.java.gindevp.service.AirlineQueryService;
import com.java.gindevp.service.AirlineService;
import com.java.gindevp.service.criteria.AirlineCriteria;
import com.java.gindevp.service.dto.AirlineDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.Airline}.
 */
@RestController
@RequestMapping("/api/airlines")
public class AirlineResource {

    private static final Logger LOG = LoggerFactory.getLogger(AirlineResource.class);

    private static final String ENTITY_NAME = "airline";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final AirlineService airlineService;

    private final AirlineRepository airlineRepository;

    private final AirlineQueryService airlineQueryService;

    public AirlineResource(AirlineService airlineService, AirlineRepository airlineRepository, AirlineQueryService airlineQueryService) {
        this.airlineService = airlineService;
        this.airlineRepository = airlineRepository;
        this.airlineQueryService = airlineQueryService;
    }

    /**
     * {@code POST  /airlines} : Create a new airline.
     *
     * @param airlineDTO the airlineDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new airlineDTO, or with status {@code 400 (Bad Request)} if the airline has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<AirlineDTO> createAirline(@Valid @RequestBody AirlineDTO airlineDTO) throws URISyntaxException {
        LOG.debug("REST request to save Airline : {}", airlineDTO);
        if (airlineDTO.getId() != null) {
            throw new BadRequestAlertException("A new airline cannot already have an ID", ENTITY_NAME, "idexists");
        }
        airlineDTO = airlineService.save(airlineDTO);
        return ResponseEntity.created(new URI("/api/airlines/" + airlineDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, airlineDTO.getId().toString()))
            .body(airlineDTO);
    }

    /**
     * {@code PUT  /airlines/:id} : Updates an existing airline.
     *
     * @param id the id of the airlineDTO to save.
     * @param airlineDTO the airlineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated airlineDTO,
     * or with status {@code 400 (Bad Request)} if the airlineDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the airlineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<AirlineDTO> updateAirline(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody AirlineDTO airlineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Airline : {}, {}", id, airlineDTO);
        if (airlineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, airlineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!airlineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        airlineDTO = airlineService.update(airlineDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, airlineDTO.getId().toString()))
            .body(airlineDTO);
    }

    /**
     * {@code PATCH  /airlines/:id} : Partial updates given fields of an existing airline, field will ignore if it is null
     *
     * @param id the id of the airlineDTO to save.
     * @param airlineDTO the airlineDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated airlineDTO,
     * or with status {@code 400 (Bad Request)} if the airlineDTO is not valid,
     * or with status {@code 404 (Not Found)} if the airlineDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the airlineDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<AirlineDTO> partialUpdateAirline(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody AirlineDTO airlineDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Airline partially : {}, {}", id, airlineDTO);
        if (airlineDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, airlineDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!airlineRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<AirlineDTO> result = airlineService.partialUpdate(airlineDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, airlineDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /airlines} : get all the airlines.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of airlines in body.
     */
    @GetMapping("")
    public ResponseEntity<List<AirlineDTO>> getAllAirlines(
        AirlineCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Airlines by criteria: {}", criteria);

        Page<AirlineDTO> page = airlineQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /airlines/count} : count all the airlines.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countAirlines(AirlineCriteria criteria) {
        LOG.debug("REST request to count Airlines by criteria: {}", criteria);
        return ResponseEntity.ok().body(airlineQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /airlines/:id} : get the "id" airline.
     *
     * @param id the id of the airlineDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the airlineDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<AirlineDTO> getAirline(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Airline : {}", id);
        Optional<AirlineDTO> airlineDTO = airlineService.findOne(id);
        return ResponseUtil.wrapOrNotFound(airlineDTO);
    }

    /**
     * {@code DELETE  /airlines/:id} : delete the "id" airline.
     *
     * @param id the id of the airlineDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAirline(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Airline : {}", id);
        airlineService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
