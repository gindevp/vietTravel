package com.java.gindevp.web.rest;

import com.java.gindevp.repository.TourImageRepository;
import com.java.gindevp.service.TourImageService;
import com.java.gindevp.service.dto.TourImageDTO;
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
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.java.gindevp.domain.TourImage}.
 */
@RestController
@RequestMapping("/api/tour-images")
public class TourImageResource {

    private static final Logger LOG = LoggerFactory.getLogger(TourImageResource.class);

    private static final String ENTITY_NAME = "tourImage";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final TourImageService tourImageService;

    private final TourImageRepository tourImageRepository;

    public TourImageResource(TourImageService tourImageService, TourImageRepository tourImageRepository) {
        this.tourImageService = tourImageService;
        this.tourImageRepository = tourImageRepository;
    }

    /**
     * {@code POST  /tour-images} : Create a new tourImage.
     *
     * @param tourImageDTO the tourImageDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new tourImageDTO, or with status {@code 400 (Bad Request)} if the tourImage has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<TourImageDTO> createTourImage(@Valid @RequestBody TourImageDTO tourImageDTO) throws URISyntaxException {
        LOG.debug("REST request to save TourImage : {}", tourImageDTO);
        if (tourImageDTO.getId() != null) {
            throw new BadRequestAlertException("A new tourImage cannot already have an ID", ENTITY_NAME, "idexists");
        }
        tourImageDTO = tourImageService.save(tourImageDTO);
        return ResponseEntity.created(new URI("/api/tour-images/" + tourImageDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, tourImageDTO.getId().toString()))
            .body(tourImageDTO);
    }

    /**
     * {@code PUT  /tour-images/:id} : Updates an existing tourImage.
     *
     * @param id the id of the tourImageDTO to save.
     * @param tourImageDTO the tourImageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourImageDTO,
     * or with status {@code 400 (Bad Request)} if the tourImageDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the tourImageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<TourImageDTO> updateTourImage(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody TourImageDTO tourImageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TourImage : {}, {}", id, tourImageDTO);
        if (tourImageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourImageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourImageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        tourImageDTO = tourImageService.update(tourImageDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourImageDTO.getId().toString()))
            .body(tourImageDTO);
    }

    /**
     * {@code PATCH  /tour-images/:id} : Partial updates given fields of an existing tourImage, field will ignore if it is null
     *
     * @param id the id of the tourImageDTO to save.
     * @param tourImageDTO the tourImageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated tourImageDTO,
     * or with status {@code 400 (Bad Request)} if the tourImageDTO is not valid,
     * or with status {@code 404 (Not Found)} if the tourImageDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the tourImageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<TourImageDTO> partialUpdateTourImage(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody TourImageDTO tourImageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TourImage partially : {}, {}", id, tourImageDTO);
        if (tourImageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, tourImageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!tourImageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<TourImageDTO> result = tourImageService.partialUpdate(tourImageDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, tourImageDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /tour-images} : get all the tourImages.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of tourImages in body.
     */
    @GetMapping("")
    public List<TourImageDTO> getAllTourImages(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all TourImages");
        return tourImageService.findAll();
    }

    /**
     * {@code GET  /tour-images/:id} : get the "id" tourImage.
     *
     * @param id the id of the tourImageDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the tourImageDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TourImageDTO> getTourImage(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TourImage : {}", id);
        Optional<TourImageDTO> tourImageDTO = tourImageService.findOne(id);
        return ResponseUtil.wrapOrNotFound(tourImageDTO);
    }

    /**
     * {@code GET  /tour-images/by-tour} : get TourImages of a given tour.
     *
     * The public FE should use this instead of fetching all tour-images.
     */
    @GetMapping("/by-tour")
    public List<TourImageDTO> getTourImagesByTourId(@RequestParam("tourId") Long tourId, Pageable pageable) {
        LOG.debug("REST request to get TourImages by tourId : {}", tourId);
        return tourImageService.findByTourId(tourId, pageable);
    }

    /**
     * {@code DELETE  /tour-images/:id} : delete the "id" tourImage.
     *
     * @param id the id of the tourImageDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTourImage(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TourImage : {}", id);
        tourImageService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
