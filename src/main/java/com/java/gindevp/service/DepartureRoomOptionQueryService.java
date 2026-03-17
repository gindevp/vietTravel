package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.DepartureRoomOption;
import com.java.gindevp.repository.DepartureRoomOptionRepository;
import com.java.gindevp.service.criteria.DepartureRoomOptionCriteria;
import com.java.gindevp.service.dto.DepartureRoomOptionDTO;
import com.java.gindevp.service.mapper.DepartureRoomOptionMapper;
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
 * Service for executing complex queries for {@link DepartureRoomOption} entities in the database.
 * The main input is a {@link DepartureRoomOptionCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link DepartureRoomOptionDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class DepartureRoomOptionQueryService extends QueryService<DepartureRoomOption> {

    private static final Logger LOG = LoggerFactory.getLogger(DepartureRoomOptionQueryService.class);

    private final DepartureRoomOptionRepository departureRoomOptionRepository;

    private final DepartureRoomOptionMapper departureRoomOptionMapper;

    public DepartureRoomOptionQueryService(
        DepartureRoomOptionRepository departureRoomOptionRepository,
        DepartureRoomOptionMapper departureRoomOptionMapper
    ) {
        this.departureRoomOptionRepository = departureRoomOptionRepository;
        this.departureRoomOptionMapper = departureRoomOptionMapper;
    }

    /**
     * Return a {@link Page} of {@link DepartureRoomOptionDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<DepartureRoomOptionDTO> findByCriteria(DepartureRoomOptionCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<DepartureRoomOption> specification = createSpecification(criteria);
        return departureRoomOptionRepository.findAll(specification, page).map(departureRoomOptionMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(DepartureRoomOptionCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<DepartureRoomOption> specification = createSpecification(criteria);
        return departureRoomOptionRepository.count(specification);
    }

    /**
     * Function to convert {@link DepartureRoomOptionCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<DepartureRoomOption> createSpecification(DepartureRoomOptionCriteria criteria) {
        Specification<DepartureRoomOption> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), DepartureRoomOption_.id));
            }
            if (criteria.getExtraPrice() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getExtraPrice(), DepartureRoomOption_.extraPrice));
            }
            if (criteria.getIsDefault() != null) {
                specification = specification.and(buildSpecification(criteria.getIsDefault(), DepartureRoomOption_.isDefault));
            }
            if (criteria.getDepartureId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getDepartureId(), root ->
                        root.join(DepartureRoomOption_.departure, JoinType.LEFT).get(TourDeparture_.id)
                    )
                );
            }
            if (criteria.getHotelRoomId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getHotelRoomId(), root ->
                        root.join(DepartureRoomOption_.hotelRoom, JoinType.LEFT).get(HotelRoom_.id)
                    )
                );
            }
        }
        return specification;
    }
}
