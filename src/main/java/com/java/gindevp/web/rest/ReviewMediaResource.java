package com.java.gindevp.web.rest;

import com.java.gindevp.repository.ReviewMediaRepository;
import com.java.gindevp.service.ReviewMediaService;
import com.java.gindevp.service.dto.ReviewMediaDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.ReviewMedia}.
 */
@RestController
@RequestMapping("/api/review-medias")
public class ReviewMediaResource {

    private static final Logger LOG = LoggerFactory.getLogger(ReviewMediaResource.class);

    private static final String ENTITY_NAME = "reviewMedia";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ReviewMediaService reviewMediaService;

    private final ReviewMediaRepository reviewMediaRepository;

    public ReviewMediaResource(ReviewMediaService reviewMediaService, ReviewMediaRepository reviewMediaRepository) {
        this.reviewMediaService = reviewMediaService;
        this.reviewMediaRepository = reviewMediaRepository;
    }

    /**
     * {@code POST  /review-medias} : Create a new reviewMedia.
     *
     * @param reviewMediaDTO the reviewMediaDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new reviewMediaDTO, or with status {@code 400 (Bad Request)} if the reviewMedia has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ReviewMediaDTO> createReviewMedia(@Valid @RequestBody ReviewMediaDTO reviewMediaDTO) throws URISyntaxException {
        LOG.debug("REST request to save ReviewMedia : {}", reviewMediaDTO);
        if (reviewMediaDTO.getId() != null) {
            throw new BadRequestAlertException("A new reviewMedia cannot already have an ID", ENTITY_NAME, "idexists");
        }
        reviewMediaDTO = reviewMediaService.save(reviewMediaDTO);
        return ResponseEntity.created(new URI("/api/review-medias/" + reviewMediaDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, reviewMediaDTO.getId().toString()))
            .body(reviewMediaDTO);
    }

    /**
     * {@code PUT  /review-medias/:id} : Updates an existing reviewMedia.
     *
     * @param id the id of the reviewMediaDTO to save.
     * @param reviewMediaDTO the reviewMediaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated reviewMediaDTO,
     * or with status {@code 400 (Bad Request)} if the reviewMediaDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the reviewMediaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReviewMediaDTO> updateReviewMedia(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ReviewMediaDTO reviewMediaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ReviewMedia : {}, {}", id, reviewMediaDTO);
        if (reviewMediaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, reviewMediaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!reviewMediaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        reviewMediaDTO = reviewMediaService.update(reviewMediaDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, reviewMediaDTO.getId().toString()))
            .body(reviewMediaDTO);
    }

    /**
     * {@code PATCH  /review-medias/:id} : Partial updates given fields of an existing reviewMedia, field will ignore if it is null
     *
     * @param id the id of the reviewMediaDTO to save.
     * @param reviewMediaDTO the reviewMediaDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated reviewMediaDTO,
     * or with status {@code 400 (Bad Request)} if the reviewMediaDTO is not valid,
     * or with status {@code 404 (Not Found)} if the reviewMediaDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the reviewMediaDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ReviewMediaDTO> partialUpdateReviewMedia(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ReviewMediaDTO reviewMediaDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ReviewMedia partially : {}, {}", id, reviewMediaDTO);
        if (reviewMediaDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, reviewMediaDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!reviewMediaRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ReviewMediaDTO> result = reviewMediaService.partialUpdate(reviewMediaDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, reviewMediaDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /review-medias} : get all the reviewMedias.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of reviewMedias in body.
     */
    @GetMapping("")
    public List<ReviewMediaDTO> getAllReviewMedias(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all ReviewMedias");
        return reviewMediaService.findAll();
    }

    /**
     * {@code GET  /review-medias/:id} : get the "id" reviewMedia.
     *
     * @param id the id of the reviewMediaDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the reviewMediaDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReviewMediaDTO> getReviewMedia(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ReviewMedia : {}", id);
        Optional<ReviewMediaDTO> reviewMediaDTO = reviewMediaService.findOne(id);
        return ResponseUtil.wrapOrNotFound(reviewMediaDTO);
    }

    /**
     * {@code DELETE  /review-medias/:id} : delete the "id" reviewMedia.
     *
     * @param id the id of the reviewMediaDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReviewMedia(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ReviewMedia : {}", id);
        reviewMediaService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
