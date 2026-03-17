package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.repository.TourDepartureRepository;
import com.java.gindevp.service.criteria.TourDepartureCriteria;
import com.java.gindevp.service.dto.TourDepartureDTO;
import com.java.gindevp.service.mapper.TourDepartureMapper;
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
 * Service for executing complex queries for {@link TourDeparture} entities in the database.
 * The main input is a {@link TourDepartureCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TourDepartureDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TourDepartureQueryService extends QueryService<TourDeparture> {

    private static final Logger LOG = LoggerFactory.getLogger(TourDepartureQueryService.class);

    private final TourDepartureRepository tourDepartureRepository;

    private final TourDepartureMapper tourDepartureMapper;

    public TourDepartureQueryService(TourDepartureRepository tourDepartureRepository, TourDepartureMapper tourDepartureMapper) {
        this.tourDepartureRepository = tourDepartureRepository;
        this.tourDepartureMapper = tourDepartureMapper;
    }

    /**
     * Return a {@link Page} of {@link TourDepartureDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TourDepartureDTO> findByCriteria(TourDepartureCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<TourDeparture> specification = createSpecification(criteria);
        return tourDepartureRepository.findAll(specification, page).map(tourDepartureMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TourDepartureCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TourDeparture> specification = createSpecification(criteria);
        return tourDepartureRepository.count(specification);
    }

    /**
     * Function to convert {@link TourDepartureCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TourDeparture> createSpecification(TourDepartureCriteria criteria) {
        Specification<TourDeparture> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), TourDeparture_.id));
            }
            if (criteria.getDepartureDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDepartureDate(), TourDeparture_.departureDate));
            }
            if (criteria.getReturnDate() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getReturnDate(), TourDeparture_.returnDate));
            }
            if (criteria.getCapacity() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getCapacity(), TourDeparture_.capacity));
            }
            if (criteria.getBookedSeats() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getBookedSeats(), TourDeparture_.bookedSeats));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), TourDeparture_.status));
            }
            if (criteria.getTourId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getTourId(), root -> root.join(TourDeparture_.tour, JoinType.LEFT).get(Tour_.id))
                );
            }
        }
        return specification;
    }
}
