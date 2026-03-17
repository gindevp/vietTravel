package com.java.gindevp.web.rest;

import com.java.gindevp.repository.DepartureFlightOptionRepository;
import com.java.gindevp.service.DepartureFlightOptionQueryService;
import com.java.gindevp.service.DepartureFlightOptionService;
import com.java.gindevp.service.criteria.DepartureFlightOptionCriteria;
import com.java.gindevp.service.dto.DepartureFlightOptionDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.DepartureFlightOption}.
 */
@RestController
@RequestMapping("/api/departure-flight-options")
public class DepartureFlightOptionResource {

    private static final Logger LOG = LoggerFactory.getLogger(DepartureFlightOptionResource.class);

    private static final String ENTITY_NAME = "departureFlightOption";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DepartureFlightOptionService departureFlightOptionService;

    private final DepartureFlightOptionRepository departureFlightOptionRepository;

    private final DepartureFlightOptionQueryService departureFlightOptionQueryService;

    public DepartureFlightOptionResource(
        DepartureFlightOptionService departureFlightOptionService,
        DepartureFlightOptionRepository departureFlightOptionRepository,
        DepartureFlightOptionQueryService departureFlightOptionQueryService
    ) {
        this.departureFlightOptionService = departureFlightOptionService;
        this.departureFlightOptionRepository = departureFlightOptionRepository;
        this.departureFlightOptionQueryService = departureFlightOptionQueryService;
    }

    /**
     * {@code POST  /departure-flight-options} : Create a new departureFlightOption.
     *
     * @param departureFlightOptionDTO the departureFlightOptionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new departureFlightOptionDTO, or with status {@code 400 (Bad Request)} if the departureFlightOption has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DepartureFlightOptionDTO> createDepartureFlightOption(
        @Valid @RequestBody DepartureFlightOptionDTO departureFlightOptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save DepartureFlightOption : {}", departureFlightOptionDTO);
        if (departureFlightOptionDTO.getId() != null) {
            throw new BadRequestAlertException("A new departureFlightOption cannot already have an ID", ENTITY_NAME, "idexists");
        }
        departureFlightOptionDTO = departureFlightOptionService.save(departureFlightOptionDTO);
        return ResponseEntity.created(new URI("/api/departure-flight-options/" + departureFlightOptionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, departureFlightOptionDTO.getId().toString()))
            .body(departureFlightOptionDTO);
    }

    /**
     * {@code PUT  /departure-flight-options/:id} : Updates an existing departureFlightOption.
     *
     * @param id the id of the departureFlightOptionDTO to save.
     * @param departureFlightOptionDTO the departureFlightOptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated departureFlightOptionDTO,
     * or with status {@code 400 (Bad Request)} if the departureFlightOptionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the departureFlightOptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DepartureFlightOptionDTO> updateDepartureFlightOption(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DepartureFlightOptionDTO departureFlightOptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DepartureFlightOption : {}, {}", id, departureFlightOptionDTO);
        if (departureFlightOptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, departureFlightOptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!departureFlightOptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        departureFlightOptionDTO = departureFlightOptionService.update(departureFlightOptionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, departureFlightOptionDTO.getId().toString()))
            .body(departureFlightOptionDTO);
    }

    /**
     * {@code PATCH  /departure-flight-options/:id} : Partial updates given fields of an existing departureFlightOption, field will ignore if it is null
     *
     * @param id the id of the departureFlightOptionDTO to save.
     * @param departureFlightOptionDTO the departureFlightOptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated departureFlightOptionDTO,
     * or with status {@code 400 (Bad Request)} if the departureFlightOptionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the departureFlightOptionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the departureFlightOptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DepartureFlightOptionDTO> partialUpdateDepartureFlightOption(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DepartureFlightOptionDTO departureFlightOptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DepartureFlightOption partially : {}, {}", id, departureFlightOptionDTO);
        if (departureFlightOptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, departureFlightOptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!departureFlightOptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DepartureFlightOptionDTO> result = departureFlightOptionService.partialUpdate(departureFlightOptionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, departureFlightOptionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /departure-flight-options} : get all the departureFlightOptions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of departureFlightOptions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DepartureFlightOptionDTO>> getAllDepartureFlightOptions(
        DepartureFlightOptionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DepartureFlightOptions by criteria: {}", criteria);

        Page<DepartureFlightOptionDTO> page = departureFlightOptionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /departure-flight-options/count} : count all the departureFlightOptions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDepartureFlightOptions(DepartureFlightOptionCriteria criteria) {
        LOG.debug("REST request to count DepartureFlightOptions by criteria: {}", criteria);
        return ResponseEntity.ok().body(departureFlightOptionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /departure-flight-options/:id} : get the "id" departureFlightOption.
     *
     * @param id the id of the departureFlightOptionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the departureFlightOptionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DepartureFlightOptionDTO> getDepartureFlightOption(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DepartureFlightOption : {}", id);
        Optional<DepartureFlightOptionDTO> departureFlightOptionDTO = departureFlightOptionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(departureFlightOptionDTO);
    }

    /**
     * {@code DELETE  /departure-flight-options/:id} : delete the "id" departureFlightOption.
     *
     * @param id the id of the departureFlightOptionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartureFlightOption(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DepartureFlightOption : {}", id);
        departureFlightOptionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
