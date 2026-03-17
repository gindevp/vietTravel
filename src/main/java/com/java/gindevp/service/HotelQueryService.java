package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.Hotel;
import com.java.gindevp.repository.HotelRepository;
import com.java.gindevp.service.criteria.HotelCriteria;
import com.java.gindevp.service.dto.HotelDTO;
import com.java.gindevp.service.mapper.HotelMapper;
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
 * Service for executing complex queries for {@link Hotel} entities in the database.
 * The main input is a {@link HotelCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link HotelDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class HotelQueryService extends QueryService<Hotel> {

    private static final Logger LOG = LoggerFactory.getLogger(HotelQueryService.class);

    private final HotelRepository hotelRepository;

    private final HotelMapper hotelMapper;

    public HotelQueryService(HotelRepository hotelRepository, HotelMapper hotelMapper) {
        this.hotelRepository = hotelRepository;
        this.hotelMapper = hotelMapper;
    }

    /**
     * Return a {@link Page} of {@link HotelDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<HotelDTO> findByCriteria(HotelCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Hotel> specification = createSpecification(criteria);
        return hotelRepository.findAll(specification, page).map(hotelMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(HotelCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Hotel> specification = createSpecification(criteria);
        return hotelRepository.count(specification);
    }

    /**
     * Function to convert {@link HotelCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Hotel> createSpecification(HotelCriteria criteria) {
        Specification<Hotel> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Hotel_.id));
            }
            if (criteria.getCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCode(), Hotel_.code));
            }
            if (criteria.getName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getName(), Hotel_.name));
            }
            if (criteria.getCity() != null) {
                specification = specification.and(buildStringSpecification(criteria.getCity(), Hotel_.city));
            }
            if (criteria.getAddress() != null) {
                specification = specification.and(buildStringSpecification(criteria.getAddress(), Hotel_.address));
            }
            if (criteria.getStarRating() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getStarRating(), Hotel_.starRating));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Hotel_.status));
            }
            if (criteria.getAgencyId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getAgencyId(), root -> root.join(Hotel_.agency, JoinType.LEFT).get(Agency_.id))
                );
            }
        }
        return specification;
    }
}
