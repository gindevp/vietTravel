package com.java.gindevp.web.rest;

import com.java.gindevp.repository.CustomerProfileRepository;
import com.java.gindevp.service.CustomerProfileService;
import com.java.gindevp.service.dto.CustomerProfileDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.CustomerProfile}.
 */
@RestController
@RequestMapping("/api/customer-profiles")
public class CustomerProfileResource {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerProfileResource.class);

    private static final String ENTITY_NAME = "customerProfile";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final CustomerProfileService customerProfileService;

    private final CustomerProfileRepository customerProfileRepository;

    public CustomerProfileResource(CustomerProfileService customerProfileService, CustomerProfileRepository customerProfileRepository) {
        this.customerProfileService = customerProfileService;
        this.customerProfileRepository = customerProfileRepository;
    }

    /**
     * {@code POST  /customer-profiles} : Create a new customerProfile.
     *
     * @param customerProfileDTO the customerProfileDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new customerProfileDTO, or with status {@code 400 (Bad Request)} if the customerProfile has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<CustomerProfileDTO> createCustomerProfile(@Valid @RequestBody CustomerProfileDTO customerProfileDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save CustomerProfile : {}", customerProfileDTO);
        if (customerProfileDTO.getId() != null) {
            throw new BadRequestAlertException("A new customerProfile cannot already have an ID", ENTITY_NAME, "idexists");
        }
        customerProfileDTO = customerProfileService.save(customerProfileDTO);
        return ResponseEntity.created(new URI("/api/customer-profiles/" + customerProfileDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, customerProfileDTO.getId().toString()))
            .body(customerProfileDTO);
    }

    /**
     * {@code PUT  /customer-profiles/:id} : Updates an existing customerProfile.
     *
     * @param id the id of the customerProfileDTO to save.
     * @param customerProfileDTO the customerProfileDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated customerProfileDTO,
     * or with status {@code 400 (Bad Request)} if the customerProfileDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the customerProfileDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CustomerProfileDTO> updateCustomerProfile(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody CustomerProfileDTO customerProfileDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CustomerProfile : {}, {}", id, customerProfileDTO);
        if (customerProfileDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, customerProfileDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!customerProfileRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        customerProfileDTO = customerProfileService.update(customerProfileDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, customerProfileDTO.getId().toString()))
            .body(customerProfileDTO);
    }

    /**
     * {@code PATCH  /customer-profiles/:id} : Partial updates given fields of an existing customerProfile, field will ignore if it is null
     *
     * @param id the id of the customerProfileDTO to save.
     * @param customerProfileDTO the customerProfileDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated customerProfileDTO,
     * or with status {@code 400 (Bad Request)} if the customerProfileDTO is not valid,
     * or with status {@code 404 (Not Found)} if the customerProfileDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the customerProfileDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<CustomerProfileDTO> partialUpdateCustomerProfile(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody CustomerProfileDTO customerProfileDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update CustomerProfile partially : {}, {}", id, customerProfileDTO);
        if (customerProfileDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, customerProfileDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!customerProfileRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<CustomerProfileDTO> result = customerProfileService.partialUpdate(customerProfileDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, customerProfileDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /customer-profiles} : get all the customerProfiles.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of customerProfiles in body.
     */
    @GetMapping("")
    public List<CustomerProfileDTO> getAllCustomerProfiles(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all CustomerProfiles");
        return customerProfileService.findAll();
    }

    /**
     * {@code GET  /customer-profiles/:id} : get the "id" customerProfile.
     *
     * @param id the id of the customerProfileDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the customerProfileDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerProfileDTO> getCustomerProfile(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CustomerProfile : {}", id);
        Optional<CustomerProfileDTO> customerProfileDTO = customerProfileService.findOne(id);
        return ResponseUtil.wrapOrNotFound(customerProfileDTO);
    }

    /**
     * {@code DELETE  /customer-profiles/:id} : delete the "id" customerProfile.
     *
     * @param id the id of the customerProfileDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomerProfile(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CustomerProfile : {}", id);
        customerProfileService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
