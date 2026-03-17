package com.java.gindevp.web.rest;

import com.java.gindevp.repository.DepartureRoomOptionRepository;
import com.java.gindevp.service.DepartureRoomOptionQueryService;
import com.java.gindevp.service.DepartureRoomOptionService;
import com.java.gindevp.service.criteria.DepartureRoomOptionCriteria;
import com.java.gindevp.service.dto.DepartureRoomOptionDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.DepartureRoomOption}.
 */
@RestController
@RequestMapping("/api/departure-room-options")
public class DepartureRoomOptionResource {

    private static final Logger LOG = LoggerFactory.getLogger(DepartureRoomOptionResource.class);

    private static final String ENTITY_NAME = "departureRoomOption";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final DepartureRoomOptionService departureRoomOptionService;

    private final DepartureRoomOptionRepository departureRoomOptionRepository;

    private final DepartureRoomOptionQueryService departureRoomOptionQueryService;

    public DepartureRoomOptionResource(
        DepartureRoomOptionService departureRoomOptionService,
        DepartureRoomOptionRepository departureRoomOptionRepository,
        DepartureRoomOptionQueryService departureRoomOptionQueryService
    ) {
        this.departureRoomOptionService = departureRoomOptionService;
        this.departureRoomOptionRepository = departureRoomOptionRepository;
        this.departureRoomOptionQueryService = departureRoomOptionQueryService;
    }

    /**
     * {@code POST  /departure-room-options} : Create a new departureRoomOption.
     *
     * @param departureRoomOptionDTO the departureRoomOptionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new departureRoomOptionDTO, or with status {@code 400 (Bad Request)} if the departureRoomOption has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<DepartureRoomOptionDTO> createDepartureRoomOption(
        @Valid @RequestBody DepartureRoomOptionDTO departureRoomOptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save DepartureRoomOption : {}", departureRoomOptionDTO);
        if (departureRoomOptionDTO.getId() != null) {
            throw new BadRequestAlertException("A new departureRoomOption cannot already have an ID", ENTITY_NAME, "idexists");
        }
        departureRoomOptionDTO = departureRoomOptionService.save(departureRoomOptionDTO);
        return ResponseEntity.created(new URI("/api/departure-room-options/" + departureRoomOptionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, departureRoomOptionDTO.getId().toString()))
            .body(departureRoomOptionDTO);
    }

    /**
     * {@code PUT  /departure-room-options/:id} : Updates an existing departureRoomOption.
     *
     * @param id the id of the departureRoomOptionDTO to save.
     * @param departureRoomOptionDTO the departureRoomOptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated departureRoomOptionDTO,
     * or with status {@code 400 (Bad Request)} if the departureRoomOptionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the departureRoomOptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<DepartureRoomOptionDTO> updateDepartureRoomOption(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody DepartureRoomOptionDTO departureRoomOptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update DepartureRoomOption : {}, {}", id, departureRoomOptionDTO);
        if (departureRoomOptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, departureRoomOptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!departureRoomOptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        departureRoomOptionDTO = departureRoomOptionService.update(departureRoomOptionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, departureRoomOptionDTO.getId().toString()))
            .body(departureRoomOptionDTO);
    }

    /**
     * {@code PATCH  /departure-room-options/:id} : Partial updates given fields of an existing departureRoomOption, field will ignore if it is null
     *
     * @param id the id of the departureRoomOptionDTO to save.
     * @param departureRoomOptionDTO the departureRoomOptionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated departureRoomOptionDTO,
     * or with status {@code 400 (Bad Request)} if the departureRoomOptionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the departureRoomOptionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the departureRoomOptionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<DepartureRoomOptionDTO> partialUpdateDepartureRoomOption(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody DepartureRoomOptionDTO departureRoomOptionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update DepartureRoomOption partially : {}, {}", id, departureRoomOptionDTO);
        if (departureRoomOptionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, departureRoomOptionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!departureRoomOptionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<DepartureRoomOptionDTO> result = departureRoomOptionService.partialUpdate(departureRoomOptionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, departureRoomOptionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /departure-room-options} : get all the departureRoomOptions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of departureRoomOptions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<DepartureRoomOptionDTO>> getAllDepartureRoomOptions(
        DepartureRoomOptionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get DepartureRoomOptions by criteria: {}", criteria);

        Page<DepartureRoomOptionDTO> page = departureRoomOptionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /departure-room-options/count} : count all the departureRoomOptions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countDepartureRoomOptions(DepartureRoomOptionCriteria criteria) {
        LOG.debug("REST request to count DepartureRoomOptions by criteria: {}", criteria);
        return ResponseEntity.ok().body(departureRoomOptionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /departure-room-options/:id} : get the "id" departureRoomOption.
     *
     * @param id the id of the departureRoomOptionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the departureRoomOptionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DepartureRoomOptionDTO> getDepartureRoomOption(@PathVariable("id") Long id) {
        LOG.debug("REST request to get DepartureRoomOption : {}", id);
        Optional<DepartureRoomOptionDTO> departureRoomOptionDTO = departureRoomOptionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(departureRoomOptionDTO);
    }

    /**
     * {@code DELETE  /departure-room-options/:id} : delete the "id" departureRoomOption.
     *
     * @param id the id of the departureRoomOptionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartureRoomOption(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete DepartureRoomOption : {}", id);
        departureRoomOptionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
