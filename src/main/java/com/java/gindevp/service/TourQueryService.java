package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.Tour;
import com.java.gindevp.repository.TourRepository;
import com.java.gindevp.service.criteria.TourCriteria;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.mapper.TourMapper;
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
 * Service for executing complex queries for {@link Tour} entities in the database.
 * The main input is a {@link TourCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TourDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TourQueryService extends QueryService<Tour> {

    private static final Logger LOG = LoggerFactory.getLogger(TourQueryService.class);

    private final TourRepository tourRepository;

    private final TourMapper tourMapper;

    public TourQueryService(TourRepository tourRepository, TourMapper tourMapper) {
        this.tourRepository = tourRepository;
        this.tourMapper = tourMapper;
    }

    /**
     * Return a {@link Page} of {@link TourDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TourDTO> findByCriteria(TourCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Tour> specification = createSpecification(criteria);
        return tourRepository.findAll(specification, page).map(tourMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TourCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Tour> specification = createSpecification(criteria);
        return tourRepository.count(specification);
    }

    /**
     * Function to convert {@link TourCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Tour> createSpecification(TourCriteria criteria) {
        Specification<Tour> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Tour_.id));
            }
            if (criteria.getName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getName(), Tour_.name));
            }
            if (criteria.getTourCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getTourCode(), Tour_.tourCode));
            }
            if (criteria.getRegion() != null) {
                specification = specification.and(buildSpecification(criteria.getRegion(), Tour_.region));
            }
            if (criteria.getCategory() != null) {
                specification = specification.and(buildSpecification(criteria.getCategory(), Tour_.category));
            }
            if (criteria.getTravelStyle() != null) {
                specification = specification.and(buildSpecification(criteria.getTravelStyle(), Tour_.travelStyle));
            }
            if (criteria.getDurationDays() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDurationDays(), Tour_.durationDays));
            }
            if (criteria.getDurationNights() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDurationNights(), Tour_.durationNights));
            }
            if (criteria.getDeparturePoint() != null) {
                specification = specification.and(buildStringSpecification(criteria.getDeparturePoint(), Tour_.departurePoint));
            }
            if (criteria.getDestination() != null) {
                specification = specification.and(buildStringSpecification(criteria.getDestination(), Tour_.destination));
            }
            if (criteria.getBasePriceAdult() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getBasePriceAdult(), Tour_.basePriceAdult));
            }
            if (criteria.getBasePriceChild() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getBasePriceChild(), Tour_.basePriceChild));
            }
            if (criteria.getBasePriceInfant() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getBasePriceInfant(), Tour_.basePriceInfant));
            }
            if (criteria.getContactOnlyAbove() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getContactOnlyAbove(), Tour_.contactOnlyAbove));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Tour_.status));
            }
            if (criteria.getAgencyId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getAgencyId(), root -> root.join(Tour_.agency, JoinType.LEFT).get(Agency_.id))
                );
            }
            if (criteria.getCreatedById() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getCreatedById(), root -> root.join(Tour_.createdBy, JoinType.LEFT).get(User_.id))
                );
            }
        }
        return specification;
    }
}
