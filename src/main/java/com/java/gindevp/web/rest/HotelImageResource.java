package com.java.gindevp.web.rest;

import com.java.gindevp.repository.HotelImageRepository;
import com.java.gindevp.service.HotelImageService;
import com.java.gindevp.service.dto.HotelImageDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.HotelImage}.
 */
@RestController
@RequestMapping("/api/hotel-images")
public class HotelImageResource {

    private static final Logger LOG = LoggerFactory.getLogger(HotelImageResource.class);

    private static final String ENTITY_NAME = "hotelImage";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final HotelImageService hotelImageService;

    private final HotelImageRepository hotelImageRepository;

    public HotelImageResource(HotelImageService hotelImageService, HotelImageRepository hotelImageRepository) {
        this.hotelImageService = hotelImageService;
        this.hotelImageRepository = hotelImageRepository;
    }

    /**
     * {@code POST  /hotel-images} : Create a new hotelImage.
     *
     * @param hotelImageDTO the hotelImageDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new hotelImageDTO, or with status {@code 400 (Bad Request)} if the hotelImage has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<HotelImageDTO> createHotelImage(@Valid @RequestBody HotelImageDTO hotelImageDTO) throws URISyntaxException {
        LOG.debug("REST request to save HotelImage : {}", hotelImageDTO);
        if (hotelImageDTO.getId() != null) {
            throw new BadRequestAlertException("A new hotelImage cannot already have an ID", ENTITY_NAME, "idexists");
        }
        hotelImageDTO = hotelImageService.save(hotelImageDTO);
        return ResponseEntity.created(new URI("/api/hotel-images/" + hotelImageDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, hotelImageDTO.getId().toString()))
            .body(hotelImageDTO);
    }

    /**
     * {@code PUT  /hotel-images/:id} : Updates an existing hotelImage.
     *
     * @param id the id of the hotelImageDTO to save.
     * @param hotelImageDTO the hotelImageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated hotelImageDTO,
     * or with status {@code 400 (Bad Request)} if the hotelImageDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the hotelImageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<HotelImageDTO> updateHotelImage(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody HotelImageDTO hotelImageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update HotelImage : {}, {}", id, hotelImageDTO);
        if (hotelImageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, hotelImageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!hotelImageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        hotelImageDTO = hotelImageService.update(hotelImageDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, hotelImageDTO.getId().toString()))
            .body(hotelImageDTO);
    }

    /**
     * {@code PATCH  /hotel-images/:id} : Partial updates given fields of an existing hotelImage, field will ignore if it is null
     *
     * @param id the id of the hotelImageDTO to save.
     * @param hotelImageDTO the hotelImageDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated hotelImageDTO,
     * or with status {@code 400 (Bad Request)} if the hotelImageDTO is not valid,
     * or with status {@code 404 (Not Found)} if the hotelImageDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the hotelImageDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<HotelImageDTO> partialUpdateHotelImage(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody HotelImageDTO hotelImageDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update HotelImage partially : {}, {}", id, hotelImageDTO);
        if (hotelImageDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, hotelImageDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!hotelImageRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<HotelImageDTO> result = hotelImageService.partialUpdate(hotelImageDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, hotelImageDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /hotel-images} : get all the hotelImages.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of hotelImages in body.
     */
    @GetMapping("")
    public List<HotelImageDTO> getAllHotelImages(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all HotelImages");
        return hotelImageService.findAll();
    }

    /**
     * {@code GET  /hotel-images/:id} : get the "id" hotelImage.
     *
     * @param id the id of the hotelImageDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the hotelImageDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<HotelImageDTO> getHotelImage(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HotelImage : {}", id);
        Optional<HotelImageDTO> hotelImageDTO = hotelImageService.findOne(id);
        return ResponseUtil.wrapOrNotFound(hotelImageDTO);
    }

    /**
     * {@code DELETE  /hotel-images/:id} : delete the "id" hotelImage.
     *
     * @param id the id of the hotelImageDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotelImage(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HotelImage : {}", id);
        hotelImageService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
