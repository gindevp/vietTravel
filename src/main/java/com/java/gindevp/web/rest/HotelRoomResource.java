package com.java.gindevp.web.rest;

import com.java.gindevp.repository.HotelRoomRepository;
import com.java.gindevp.service.HotelRoomQueryService;
import com.java.gindevp.service.HotelRoomService;
import com.java.gindevp.service.criteria.HotelRoomCriteria;
import com.java.gindevp.service.dto.HotelRoomDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.HotelRoom}.
 */
@RestController
@RequestMapping("/api/hotel-rooms")
public class HotelRoomResource {

    private static final Logger LOG = LoggerFactory.getLogger(HotelRoomResource.class);

    private static final String ENTITY_NAME = "hotelRoom";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final HotelRoomService hotelRoomService;

    private final HotelRoomRepository hotelRoomRepository;

    private final HotelRoomQueryService hotelRoomQueryService;

    public HotelRoomResource(
        HotelRoomService hotelRoomService,
        HotelRoomRepository hotelRoomRepository,
        HotelRoomQueryService hotelRoomQueryService
    ) {
        this.hotelRoomService = hotelRoomService;
        this.hotelRoomRepository = hotelRoomRepository;
        this.hotelRoomQueryService = hotelRoomQueryService;
    }

    /**
     * {@code POST  /hotel-rooms} : Create a new hotelRoom.
     *
     * @param hotelRoomDTO the hotelRoomDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new hotelRoomDTO, or with status {@code 400 (Bad Request)} if the hotelRoom has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<HotelRoomDTO> createHotelRoom(@Valid @RequestBody HotelRoomDTO hotelRoomDTO) throws URISyntaxException {
        LOG.debug("REST request to save HotelRoom : {}", hotelRoomDTO);
        if (hotelRoomDTO.getId() != null) {
            throw new BadRequestAlertException("A new hotelRoom cannot already have an ID", ENTITY_NAME, "idexists");
        }
        hotelRoomDTO = hotelRoomService.save(hotelRoomDTO);
        return ResponseEntity.created(new URI("/api/hotel-rooms/" + hotelRoomDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, hotelRoomDTO.getId().toString()))
            .body(hotelRoomDTO);
    }

    /**
     * {@code PUT  /hotel-rooms/:id} : Updates an existing hotelRoom.
     *
     * @param id the id of the hotelRoomDTO to save.
     * @param hotelRoomDTO the hotelRoomDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated hotelRoomDTO,
     * or with status {@code 400 (Bad Request)} if the hotelRoomDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the hotelRoomDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<HotelRoomDTO> updateHotelRoom(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody HotelRoomDTO hotelRoomDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update HotelRoom : {}, {}", id, hotelRoomDTO);
        if (hotelRoomDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, hotelRoomDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!hotelRoomRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        hotelRoomDTO = hotelRoomService.update(hotelRoomDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, hotelRoomDTO.getId().toString()))
            .body(hotelRoomDTO);
    }

    /**
     * {@code PATCH  /hotel-rooms/:id} : Partial updates given fields of an existing hotelRoom, field will ignore if it is null
     *
     * @param id the id of the hotelRoomDTO to save.
     * @param hotelRoomDTO the hotelRoomDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated hotelRoomDTO,
     * or with status {@code 400 (Bad Request)} if the hotelRoomDTO is not valid,
     * or with status {@code 404 (Not Found)} if the hotelRoomDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the hotelRoomDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<HotelRoomDTO> partialUpdateHotelRoom(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody HotelRoomDTO hotelRoomDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update HotelRoom partially : {}, {}", id, hotelRoomDTO);
        if (hotelRoomDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, hotelRoomDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!hotelRoomRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<HotelRoomDTO> result = hotelRoomService.partialUpdate(hotelRoomDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, hotelRoomDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /hotel-rooms} : get all the hotelRooms.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of hotelRooms in body.
     */
    @GetMapping("")
    public ResponseEntity<List<HotelRoomDTO>> getAllHotelRooms(
        HotelRoomCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get HotelRooms by criteria: {}", criteria);

        Page<HotelRoomDTO> page = hotelRoomQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /hotel-rooms/count} : count all the hotelRooms.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countHotelRooms(HotelRoomCriteria criteria) {
        LOG.debug("REST request to count HotelRooms by criteria: {}", criteria);
        return ResponseEntity.ok().body(hotelRoomQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /hotel-rooms/:id} : get the "id" hotelRoom.
     *
     * @param id the id of the hotelRoomDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the hotelRoomDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<HotelRoomDTO> getHotelRoom(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HotelRoom : {}", id);
        Optional<HotelRoomDTO> hotelRoomDTO = hotelRoomService.findOne(id);
        return ResponseUtil.wrapOrNotFound(hotelRoomDTO);
    }

    /**
     * {@code DELETE  /hotel-rooms/:id} : delete the "id" hotelRoom.
     *
     * @param id the id of the hotelRoomDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotelRoom(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HotelRoom : {}", id);
        hotelRoomService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
