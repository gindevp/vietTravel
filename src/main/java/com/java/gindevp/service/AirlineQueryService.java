package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.Airline;
import com.java.gindevp.repository.AirlineRepository;
import com.java.gindevp.service.criteria.AirlineCriteria;
import com.java.gindevp.service.dto.AirlineDTO;
import com.java.gindevp.service.mapper.AirlineMapper;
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
 * Service for executing complex queries for {@link Airline} entities in the database.
 * The main input is a {@link AirlineCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link AirlineDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class AirlineQueryService extends QueryService<Airline> {

    private static final Logger LOG = LoggerFactory.getLogger(AirlineQueryService.class);

    private final AirlineRepository airlineRepository;

    private final AirlineMapper airlineMapper;

    public AirlineQueryService(AirlineRepository airlineRepository, AirlineMapper airlineMapper) {
        this.airlineRepository = airlineRepository;
        this.airlineMapper = airlineMapper;
    }

    /**
     * Return a {@link Page} of {@link AirlineDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<AirlineDTO> findByCriteria(AirlineCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Airline> specification = createSpecification(criteria);
        return airlineRepository.findAll(specification, page).map(airlineMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(AirlineCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Airline> specification = createSpecification(criteria);
        return airlineRepository.count(specification);
    }

    /**
     * Function to convert {@link AirlineCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Airline> createSpecification(AirlineCriteria criteria) {
        Specification<Airline> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Airline_.id));
            }
            if (criteria.getCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCode(), Airline_.code));
            }
            if (criteria.getName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getName(), Airline_.name));
            }
            if (criteria.getCountry() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCountry(), Airline_.country));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Airline_.status));
            }
            if (criteria.getAgencyId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getAgencyId(), root -> root.join(Airline_.agency, JoinType.LEFT).get(Agency_.id))
                );
            }
        }
        return specification;
    }
}
