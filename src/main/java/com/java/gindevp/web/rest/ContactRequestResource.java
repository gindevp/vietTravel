package com.java.gindevp.web.rest;

import com.java.gindevp.repository.ContactRequestRepository;
import com.java.gindevp.service.ContactRequestQueryService;
import com.java.gindevp.service.ContactRequestService;
import com.java.gindevp.service.criteria.ContactRequestCriteria;
import com.java.gindevp.service.dto.ContactRequestDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.ContactRequest}.
 */
@RestController
@RequestMapping("/api/contact-requests")
public class ContactRequestResource {

    private static final Logger LOG = LoggerFactory.getLogger(ContactRequestResource.class);

    private static final String ENTITY_NAME = "contactRequest";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final ContactRequestService contactRequestService;

    private final ContactRequestRepository contactRequestRepository;

    private final ContactRequestQueryService contactRequestQueryService;

    public ContactRequestResource(
        ContactRequestService contactRequestService,
        ContactRequestRepository contactRequestRepository,
        ContactRequestQueryService contactRequestQueryService
    ) {
        this.contactRequestService = contactRequestService;
        this.contactRequestRepository = contactRequestRepository;
        this.contactRequestQueryService = contactRequestQueryService;
    }

    /**
     * {@code POST  /contact-requests} : Create a new contactRequest.
     *
     * @param contactRequestDTO the contactRequestDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new contactRequestDTO, or with status {@code 400 (Bad Request)} if the contactRequest has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<ContactRequestDTO> createContactRequest(@Valid @RequestBody ContactRequestDTO contactRequestDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ContactRequest : {}", contactRequestDTO);
        if (contactRequestDTO.getId() != null) {
            throw new BadRequestAlertException("A new contactRequest cannot already have an ID", ENTITY_NAME, "idexists");
        }
        contactRequestDTO = contactRequestService.save(contactRequestDTO);
        return ResponseEntity.created(new URI("/api/contact-requests/" + contactRequestDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, contactRequestDTO.getId().toString()))
            .body(contactRequestDTO);
    }

    /**
     * {@code PUT  /contact-requests/:id} : Updates an existing contactRequest.
     *
     * @param id the id of the contactRequestDTO to save.
     * @param contactRequestDTO the contactRequestDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated contactRequestDTO,
     * or with status {@code 400 (Bad Request)} if the contactRequestDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the contactRequestDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ContactRequestDTO> updateContactRequest(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ContactRequestDTO contactRequestDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ContactRequest : {}, {}", id, contactRequestDTO);
        if (contactRequestDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, contactRequestDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!contactRequestRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        contactRequestDTO = contactRequestService.update(contactRequestDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, contactRequestDTO.getId().toString()))
            .body(contactRequestDTO);
    }

    /**
     * {@code PATCH  /contact-requests/:id} : Partial updates given fields of an existing contactRequest, field will ignore if it is null
     *
     * @param id the id of the contactRequestDTO to save.
     * @param contactRequestDTO the contactRequestDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated contactRequestDTO,
     * or with status {@code 400 (Bad Request)} if the contactRequestDTO is not valid,
     * or with status {@code 404 (Not Found)} if the contactRequestDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the contactRequestDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<ContactRequestDTO> partialUpdateContactRequest(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ContactRequestDTO contactRequestDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ContactRequest partially : {}, {}", id, contactRequestDTO);
        if (contactRequestDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, contactRequestDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!contactRequestRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ContactRequestDTO> result = contactRequestService.partialUpdate(contactRequestDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, contactRequestDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /contact-requests} : get all the contactRequests.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of contactRequests in body.
     */
    @GetMapping("")
    public ResponseEntity<List<ContactRequestDTO>> getAllContactRequests(
        ContactRequestCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get ContactRequests by criteria: {}", criteria);

        Page<ContactRequestDTO> page = contactRequestQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /contact-requests/count} : count all the contactRequests.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countContactRequests(ContactRequestCriteria criteria) {
        LOG.debug("REST request to count ContactRequests by criteria: {}", criteria);
        return ResponseEntity.ok().body(contactRequestQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /contact-requests/:id} : get the "id" contactRequest.
     *
     * @param id the id of the contactRequestDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the contactRequestDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ContactRequestDTO> getContactRequest(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ContactRequest : {}", id);
        Optional<ContactRequestDTO> contactRequestDTO = contactRequestService.findOne(id);
        return ResponseUtil.wrapOrNotFound(contactRequestDTO);
    }

    /**
     * {@code DELETE  /contact-requests/:id} : delete the "id" contactRequest.
     *
     * @param id the id of the contactRequestDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContactRequest(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ContactRequest : {}", id);
        contactRequestService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
