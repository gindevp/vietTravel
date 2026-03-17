package com.java.gindevp.web.rest;

import com.java.gindevp.repository.PaymentMethodConfigRepository;
import com.java.gindevp.service.PaymentMethodConfigService;
import com.java.gindevp.service.dto.PaymentMethodConfigDTO;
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
 * REST controller for managing {@link com.java.gindevp.domain.PaymentMethodConfig}.
 */
@RestController
@RequestMapping("/api/payment-method-configs")
public class PaymentMethodConfigResource {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentMethodConfigResource.class);

    private static final String ENTITY_NAME = "paymentMethodConfig";

    @Value("${jhipster.clientApp.name}")
    private String applicationName;

    private final PaymentMethodConfigService service;

    private final PaymentMethodConfigRepository repository;

    public PaymentMethodConfigResource(PaymentMethodConfigService service, PaymentMethodConfigRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping("")
    public ResponseEntity<PaymentMethodConfigDTO> create(@Valid @RequestBody PaymentMethodConfigDTO dto) throws URISyntaxException {
        LOG.debug("REST request to save PaymentMethodConfig : {}", dto);
        if (dto.getId() != null) {
            throw new BadRequestAlertException("A new paymentMethodConfig cannot already have an ID", ENTITY_NAME, "idexists");
        }
        dto = service.save(dto);
        return ResponseEntity.created(new URI("/api/payment-method-configs/" + dto.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, dto.getId().toString()))
            .body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PaymentMethodConfigDTO> update(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody PaymentMethodConfigDTO dto
    ) throws URISyntaxException {
        LOG.debug("REST request to update PaymentMethodConfig : {}, {}", id, dto);
        if (dto.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dto.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        dto = service.update(dto);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dto.getId().toString()))
            .body(dto);
    }

    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<PaymentMethodConfigDTO> partialUpdate(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody PaymentMethodConfigDTO dto
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update PaymentMethodConfig partially : {}, {}", id, dto);
        if (dto.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, dto.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }
        if (!repository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }
        Optional<PaymentMethodConfigDTO> result = service.partialUpdate(dto);
        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, dto.getId().toString())
        );
    }

    @GetMapping("")
    public List<PaymentMethodConfigDTO> getAll() {
        LOG.debug("REST request to get all PaymentMethodConfigs");
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentMethodConfigDTO> getOne(@PathVariable("id") Long id) {
        LOG.debug("REST request to get PaymentMethodConfig : {}", id);
        Optional<PaymentMethodConfigDTO> dto = service.findOne(id);
        return ResponseUtil.wrapOrNotFound(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete PaymentMethodConfig : {}", id);
        service.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
