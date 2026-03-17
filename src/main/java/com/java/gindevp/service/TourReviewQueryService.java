package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.TourReview;
import com.java.gindevp.repository.TourReviewRepository;
import com.java.gindevp.service.criteria.TourReviewCriteria;
import com.java.gindevp.service.dto.TourReviewDTO;
import com.java.gindevp.service.mapper.TourReviewMapper;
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
 * Service for executing complex queries for {@link TourReview} entities in the database.
 * The main input is a {@link TourReviewCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TourReviewDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TourReviewQueryService extends QueryService<TourReview> {

    private static final Logger LOG = LoggerFactory.getLogger(TourReviewQueryService.class);

    private final TourReviewRepository tourReviewRepository;

    private final TourReviewMapper tourReviewMapper;

    public TourReviewQueryService(TourReviewRepository tourReviewRepository, TourReviewMapper tourReviewMapper) {
        this.tourReviewRepository = tourReviewRepository;
        this.tourReviewMapper = tourReviewMapper;
    }

    /**
     * Return a {@link Page} of {@link TourReviewDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TourReviewDTO> findByCriteria(TourReviewCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<TourReview> specification = createSpecification(criteria);
        return tourReviewRepository.findAll(specification, page).map(tourReviewMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TourReviewCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TourReview> specification = createSpecification(criteria);
        return tourReviewRepository.count(specification);
    }

    /**
     * Function to convert {@link TourReviewCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TourReview> createSpecification(TourReviewCriteria criteria) {
        Specification<TourReview> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), TourReview_.id));
            }
            if (criteria.getRating() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getRating(), TourReview_.rating));
            }
            if (criteria.getTitle() != null) {
                specification = specification.and(buildStringSpecification(criteria.getTitle(), TourReview_.title));
            }
            if (criteria.getReviewedAt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getReviewedAt(), TourReview_.reviewedAt));
            }
            if (criteria.getRepliedAt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getRepliedAt(), TourReview_.repliedAt));
            }
            if (criteria.getBookingId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getBookingId(), root -> root.join(TourReview_.booking, JoinType.LEFT).get(Booking_.id))
                );
            }
            if (criteria.getTourId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getTourId(), root -> root.join(TourReview_.tour, JoinType.LEFT).get(Tour_.id))
                );
            }
            if (criteria.getReviewerId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getReviewerId(), root -> root.join(TourReview_.reviewer, JoinType.LEFT).get(User_.id))
                );
            }
        }
        return specification;
    }
}
