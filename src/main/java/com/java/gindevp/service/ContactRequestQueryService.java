package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.ContactRequest;
import com.java.gindevp.repository.ContactRequestRepository;
import com.java.gindevp.service.criteria.ContactRequestCriteria;
import com.java.gindevp.service.dto.ContactRequestDTO;
import com.java.gindevp.service.mapper.ContactRequestMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link ContactRequest} entities in the database.
 * The main input is a {@link ContactRequestCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ContactRequestDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ContactRequestQueryService extends QueryService<ContactRequest> {

    private static final Logger LOG = LoggerFactory.getLogger(ContactRequestQueryService.class);

    private final ContactRequestRepository contactRequestRepository;

    private final ContactRequestMapper contactRequestMapper;

    public ContactRequestQueryService(ContactRequestRepository contactRequestRepository, ContactRequestMapper contactRequestMapper) {
        this.contactRequestRepository = contactRequestRepository;
        this.contactRequestMapper = contactRequestMapper;
    }

    /**
     * Return a {@link Page} of {@link ContactRequestDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ContactRequestDTO> findByCriteria(ContactRequestCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<ContactRequest> specification = createSpecification(criteria);
        return contactRequestRepository.findAll(specification, page).map(contactRequestMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ContactRequestCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<ContactRequest> specification = createSpecification(criteria);
        return contactRequestRepository.count(specification);
    }

    /**
     * Function to convert {@link ContactRequestCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<ContactRequest> createSpecification(ContactRequestCriteria criteria) {
        Specification<ContactRequest> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), ContactRequest_.id));
            }
            if (criteria.getFullName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getFullName(), ContactRequest_.fullName));
            }
            if (criteria.getEmail() != null) {
                specification = specification.and(buildStringSpecification(criteria.getEmail(), ContactRequest_.email));
            }
            if (criteria.getPhone() != null) {
                specification = specification.and(buildStringSpecification(criteria.getPhone(), ContactRequest_.phone));
            }
            if (criteria.getSubject() != null) {
                specification = specification.and(buildStringSpecification(criteria.getSubject(), ContactRequest_.subject));
            }
            if (criteria.getContactType() != null) {
                specification = specification.and(buildSpecification(criteria.getContactType(), ContactRequest_.contactType));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), ContactRequest_.status));
            }
            if (criteria.getRespondedAt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getRespondedAt(), ContactRequest_.respondedAt));
            }
            if (criteria.getCustomerId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getCustomerId(), root -> root.join(ContactRequest_.customer, JoinType.LEFT).get(User_.id))
                );
            }
            if (criteria.getHandledById() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getHandledById(), root -> root.join(ContactRequest_.handledBy, JoinType.LEFT).get(User_.id))
                );
            }
        }
        return specification;
    }
}
