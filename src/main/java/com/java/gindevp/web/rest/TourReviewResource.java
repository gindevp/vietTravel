package com.java.gindevp.web.rest;

import com.java.gindevp.repository.TourReviewRepository;
import com.java.gindevp.service.TourReviewQueryService;
import com.java.gindevp.service.TourReviewService;
import com.java.gindevp.service.criteria.TourReviewCriteria;
import com.java.gindevp.service.dto.TourReviewDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.TourReview}.
 */
@RestController
@RequestMapping("/api/tour-reviews")
public class TourReviewResource {

    private static final Logger LOG = LoggerFactory.getLogger(TourReviewResource.class);

    private static final String ENTITY_NAME = "tourReview";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TourReviewService tourReviewService;

    private final TourReviewRepository tourReviewRepository;

    private final TourReviewQueryService tourReviewQueryService;

    public TourReviewResource(
        TourReviewService tourReviewService,
        TourReviewRepository tourReviewRepository,
        TourReviewQueryService tourReviewQueryService
    ) {
        this.tourReviewService = tourReviewService;
        this.tourReviewRepository = tourReviewRepository;
        this.tourReviewQueryService = tourReviewQueryService;
    }

    /**
     * {@code POST  /tour-reviews} : Create a new tourReview.
     *
     * @param tourReviewDTO the tourReviewDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tourReviewDTO, or with status {@code 400 (Bad Request)} if the tourReview has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TourReviewDTO> createTourReview(@Valid @RequestBody TourReviewDTO tourReviewDTO) throws URISyntaxException {
        LOG.debug("REST request to save TourReview : {}", tourReviewDTO);
        if (tourReviewDTO.getId() != null) {
            throw new BadRequestAlertException("A new tourReview cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tourReviewDTO = tourReviewService.save(tourReviewDTO);
        return ResponseEntity.created(new URI("/api/tour-reviews/" + tourReviewDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tourReviewDTO.getId().toString()))
            .body(tourReviewDTO);
    }

    /**
     * {@code PUT  /tour-reviews/:id} : Updates an existing tourReview.
     *
     * @param id the id of the tourReviewDTO to save.
     * @param tourReviewDTO the tourReviewDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourReviewDTO,
     * or with status {@code 400 (Bad Request)} if the tourReviewDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tourReviewDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TourReviewDTO> updateTourReview(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TourReviewDTO tourReviewDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TourReview : {}, {}", id, tourReviewDTO);
        if (tourReviewDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourReviewDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourReviewRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tourReviewDTO = tourReviewService.update(tourReviewDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourReviewDTO.getId().toString()))
            .body(tourReviewDTO);
    }

    /**
     * {@code PATCH  /tour-reviews/:id} : Partial updates given fields of an existing tourReview, field will ignore if it is null
     *
     * @param id the id of the tourReviewDTO to save.
     * @param tourReviewDTO the tourReviewDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourReviewDTO,
     * or with status {@code 400 (Bad Request)} if the tourReviewDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tourReviewDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tourReviewDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TourReviewDTO> partialUpdateTourReview(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TourReviewDTO tourReviewDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TourReview partially : {}, {}", id, tourReviewDTO);
        if (tourReviewDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourReviewDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourReviewRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TourReviewDTO> result = tourReviewService.partialUpdate(tourReviewDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourReviewDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tour-reviews} : get all the tourReviews.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tourReviews in body.
     */
    @GetMapping("")
    public ResponseEntity<List<TourReviewDTO>> getAllTourReviews(
        TourReviewCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get TourReviews by criteria: {}", criteria);

        Page<TourReviewDTO> page = tourReviewQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /tour-reviews/count} : count all the tourReviews.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countTourReviews(TourReviewCriteria criteria) {
        LOG.debug("REST request to count TourReviews by criteria: {}", criteria);
        return ResponseEntity.ok().body(tourReviewQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /tour-reviews/:id} : get the "id" tourReview.
     *
     * @param id the id of the tourReviewDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tourReviewDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TourReviewDTO> getTourReview(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TourReview : {}", id);
        Optional<TourReviewDTO> tourReviewDTO = tourReviewService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tourReviewDTO);
    }

    /**
     * {@code DELETE  /tour-reviews/:id} : delete the "id" tourReview.
     *
     * @param id the id of the tourReviewDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTourReview(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TourReview : {}", id);
        tourReviewService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
