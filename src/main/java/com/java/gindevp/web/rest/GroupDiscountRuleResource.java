package com.java.gindevp.web.rest;

import com.java.gindevp.repository.GroupDiscountRuleRepository;
import com.java.gindevp.service.GroupDiscountRuleService;
import com.java.gindevp.service.dto.GroupDiscountRuleDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.GroupDiscountRule}.
 */
@RestController
@RequestMapping("/api/group-discount-rules")
public class GroupDiscountRuleResource {

    private static final Logger LOG = LoggerFactory.getLogger(GroupDiscountRuleResource.class);

    private static final String ENTITY_NAME = "groupDiscountRule";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final GroupDiscountRuleService groupDiscountRuleService;

    private final GroupDiscountRuleRepository groupDiscountRuleRepository;

    public GroupDiscountRuleResource(
        GroupDiscountRuleService groupDiscountRuleService,
        GroupDiscountRuleRepository groupDiscountRuleRepository
    ) {
        this.groupDiscountRuleService = groupDiscountRuleService;
        this.groupDiscountRuleRepository = groupDiscountRuleRepository;
    }

    /**
     * {@code POST  /group-discount-rules} : Create a new groupDiscountRule.
     *
     * @param groupDiscountRuleDTO the groupDiscountRuleDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new groupDiscountRuleDTO, or with status {@code 400 (Bad Request)} if the groupDiscountRule has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<GroupDiscountRuleDTO> createGroupDiscountRule(@Valid @RequestBody GroupDiscountRuleDTO groupDiscountRuleDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save GroupDiscountRule : {}", groupDiscountRuleDTO);
        if (groupDiscountRuleDTO.getId() != null) {
            throw new BadRequestAlertException("A new groupDiscountRule cannot already have an ID", ENTITY_NAME, "idexists");
        }
        groupDiscountRuleDTO = groupDiscountRuleService.save(groupDiscountRuleDTO);
        return ResponseEntity.created(new URI("/api/group-discount-rules/" + groupDiscountRuleDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, groupDiscountRuleDTO.getId().toString()))
            .body(groupDiscountRuleDTO);
    }

    /**
     * {@code PUT  /group-discount-rules/:id} : Updates an existing groupDiscountRule.
     *
     * @param id the id of the groupDiscountRuleDTO to save.
     * @param groupDiscountRuleDTO the groupDiscountRuleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated groupDiscountRuleDTO,
     * or with status {@code 400 (Bad Request)} if the groupDiscountRuleDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the groupDiscountRuleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<GroupDiscountRuleDTO> updateGroupDiscountRule(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody GroupDiscountRuleDTO groupDiscountRuleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update GroupDiscountRule : {}, {}", id, groupDiscountRuleDTO);
        if (groupDiscountRuleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, groupDiscountRuleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!groupDiscountRuleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        groupDiscountRuleDTO = groupDiscountRuleService.update(groupDiscountRuleDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, groupDiscountRuleDTO.getId().toString()))
            .body(groupDiscountRuleDTO);
    }

    /**
     * {@code PATCH  /group-discount-rules/:id} : Partial updates given fields of an existing groupDiscountRule, field will ignore if it is null
     *
     * @param id the id of the groupDiscountRuleDTO to save.
     * @param groupDiscountRuleDTO the groupDiscountRuleDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated groupDiscountRuleDTO,
     * or with status {@code 400 (Bad Request)} if the groupDiscountRuleDTO is not valid,
     * or with status {@code 404 (Not Found)} if the groupDiscountRuleDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the groupDiscountRuleDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<GroupDiscountRuleDTO> partialUpdateGroupDiscountRule(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody GroupDiscountRuleDTO groupDiscountRuleDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update GroupDiscountRule partially : {}, {}", id, groupDiscountRuleDTO);
        if (groupDiscountRuleDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, groupDiscountRuleDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!groupDiscountRuleRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<GroupDiscountRuleDTO> result = groupDiscountRuleService.partialUpdate(groupDiscountRuleDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, groupDiscountRuleDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /group-discount-rules} : get all the groupDiscountRules.
     *
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of groupDiscountRules in body.
     */
    @GetMapping("")
    public List<GroupDiscountRuleDTO> getAllGroupDiscountRules(
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get all GroupDiscountRules");
        return groupDiscountRuleService.findAll();
    }

    /**
     * {@code GET  /group-discount-rules/:id} : get the "id" groupDiscountRule.
     *
     * @param id the id of the groupDiscountRuleDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the groupDiscountRuleDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<GroupDiscountRuleDTO> getGroupDiscountRule(@PathVariable("id") Long id) {
        LOG.debug("REST request to get GroupDiscountRule : {}", id);
        Optional<GroupDiscountRuleDTO> groupDiscountRuleDTO = groupDiscountRuleService.findOne(id);
        return ResponseUtil.wrapOrNotFound(groupDiscountRuleDTO);
    }

    /**
     * {@code DELETE  /group-discount-rules/:id} : delete the "id" groupDiscountRule.
     *
     * @param id the id of the groupDiscountRuleDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupDiscountRule(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete GroupDiscountRule : {}", id);
        groupDiscountRuleService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
