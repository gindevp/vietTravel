package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.DepartureFlightOption;
import com.java.gindevp.repository.DepartureFlightOptionRepository;
import com.java.gindevp.service.criteria.DepartureFlightOptionCriteria;
import com.java.gindevp.service.dto.DepartureFlightOptionDTO;
import com.java.gindevp.service.mapper.DepartureFlightOptionMapper;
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
 * Service for executing complex queries for {@link DepartureFlightOption} entities in the database.
 * The main input is a {@link DepartureFlightOptionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DepartureFlightOptionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DepartureFlightOptionQueryService extends QueryService<DepartureFlightOption> {

    private static final Logger LOG = LoggerFactory.getLogger(DepartureFlightOptionQueryService.class);

    private final DepartureFlightOptionRepository departureFlightOptionRepository;

    private final DepartureFlightOptionMapper departureFlightOptionMapper;

    public DepartureFlightOptionQueryService(
        DepartureFlightOptionRepository departureFlightOptionRepository,
        DepartureFlightOptionMapper departureFlightOptionMapper
    ) {
        this.departureFlightOptionRepository = departureFlightOptionRepository;
        this.departureFlightOptionMapper = departureFlightOptionMapper;
    }

    /**
     * Return a {@link Page} of {@link DepartureFlightOptionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DepartureFlightOptionDTO> findByCriteria(DepartureFlightOptionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DepartureFlightOption> specification = createSpecification(criteria);
        return departureFlightOptionRepository.findAll(specification, page).map(departureFlightOptionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DepartureFlightOptionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DepartureFlightOption> specification = createSpecification(criteria);
        return departureFlightOptionRepository.count(specification);
    }

    /**
     * Function to convert {@link DepartureFlightOptionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DepartureFlightOption> createSpecification(DepartureFlightOptionCriteria criteria) {
        Specification<DepartureFlightOption> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), DepartureFlightOption_.id));
            }
            if (criteria.getExtraPrice() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getExtraPrice(), DepartureFlightOption_.extraPrice));
            }
            if (criteria.getIsDefault() != null) {
                specification = specification.and(buildSpecification(criteria.getIsDefault(), DepartureFlightOption_.isDefault));
            }
            if (criteria.getDepartureId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getDepartureId(), root ->
                        root.join(DepartureFlightOption_.departure, JoinType.LEFT).get(TourDeparture_.id)
                    )
                );
            }
            if (criteria.getFlightFareId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getFlightFareId(), root ->
                        root.join(DepartureFlightOption_.flightFare, JoinType.LEFT).get(FlightFare_.id)
                    )
                );
            }
        }
        return specification;
    }
}
