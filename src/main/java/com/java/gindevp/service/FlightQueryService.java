package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.Flight;
import com.java.gindevp.repository.FlightRepository;
import com.java.gindevp.service.criteria.FlightCriteria;
import com.java.gindevp.service.dto.FlightDTO;
import com.java.gindevp.service.mapper.FlightMapper;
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
 * Service for executing complex queries for {@link Flight} entities in the database.
 * The main input is a {@link FlightCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link FlightDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class FlightQueryService extends QueryService<Flight> {

    private static final Logger LOG = LoggerFactory.getLogger(FlightQueryService.class);

    private final FlightRepository flightRepository;

    private final FlightMapper flightMapper;

    public FlightQueryService(FlightRepository flightRepository, FlightMapper flightMapper) {
        this.flightRepository = flightRepository;
        this.flightMapper = flightMapper;
    }

    /**
     * Return a {@link Page} of {@link FlightDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<FlightDTO> findByCriteria(FlightCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Flight> specification = createSpecification(criteria);
        return flightRepository.findAll(specification, page).map(flightMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(FlightCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Flight> specification = createSpecification(criteria);
        return flightRepository.count(specification);
    }

    /**
     * Function to convert {@link FlightCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Flight> createSpecification(FlightCriteria criteria) {
        Specification<Flight> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Flight_.id));
            }
            if (criteria.getFlightNumber() != null) {
                specification = specification.and(buildStringSpecification(criteria.getFlightNumber(), Flight_.flightNumber));
            }
            if (criteria.getDepartureAirport() != null) {
                specification = specification.and(buildStringSpecification(criteria.getDepartureAirport(), Flight_.departureAirport));
            }
            if (criteria.getArrivalAirport() != null) {
                specification = specification.and(buildStringSpecification(criteria.getArrivalAirport(), Flight_.arrivalAirport));
            }
            if (criteria.getDepartureTime() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDepartureTime(), Flight_.departureTime));
            }
            if (criteria.getArrivalTime() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getArrivalTime(), Flight_.arrivalTime));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Flight_.status));
            }
            if (criteria.getAirlineId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getAirlineId(), root -> root.join(Flight_.airline, JoinType.LEFT).get(Airline_.id))
                );
            }
        }
        return specification;
    }
}
