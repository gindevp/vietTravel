package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.Booking;
import com.java.gindevp.repository.BookingRepository;
import com.java.gindevp.service.criteria.BookingCriteria;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.mapper.BookingMapper;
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
 * Service for executing complex queries for {@link Booking} entities in the database.
 * The main input is a {@link BookingCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link BookingDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class BookingQueryService extends QueryService<Booking> {

    private static final Logger LOG = LoggerFactory.getLogger(BookingQueryService.class);

    private final BookingRepository bookingRepository;

    private final BookingMapper bookingMapper;

    public BookingQueryService(BookingRepository bookingRepository, BookingMapper bookingMapper) {
        this.bookingRepository = bookingRepository;
        this.bookingMapper = bookingMapper;
    }

    /**
     * Return a {@link Page} of {@link BookingDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<BookingDTO> findByCriteria(BookingCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Booking> specification = createSpecification(criteria);
        return bookingRepository.findAll(specification, page).map(bookingMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(BookingCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Booking> specification = createSpecification(criteria);
        return bookingRepository.count(specification);
    }

    /**
     * Function to convert {@link BookingCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Booking> createSpecification(BookingCriteria criteria) {
        Specification<Booking> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), Booking_.id));
            }
            if (criteria.getBookingCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getBookingCode(), Booking_.bookingCode));
            }
            if (criteria.getContactName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getContactName(), Booking_.contactName));
            }
            if (criteria.getContactEmail() != null) {
                specification = specification.and(buildStringSpecification(criteria.getContactEmail(), Booking_.contactEmail));
            }
            if (criteria.getContactPhone() != null) {
                specification = specification.and(buildStringSpecification(criteria.getContactPhone(), Booking_.contactPhone));
            }
            if (criteria.getAdults() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getAdults(), Booking_.adults));
            }
            if (criteria.getChildren() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getChildren(), Booking_.children));
            }
            if (criteria.getInfants() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getInfants(), Booking_.infants));
            }
            if (criteria.getTotalGuests() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getTotalGuests(), Booking_.totalGuests));
            }
            if (criteria.getSubTotal() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getSubTotal(), Booking_.subTotal));
            }
            if (criteria.getFlightSurcharge() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getFlightSurcharge(), Booking_.flightSurcharge));
            }
            if (criteria.getHotelSurcharge() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getHotelSurcharge(), Booking_.hotelSurcharge));
            }
            if (criteria.getDiscountAmount() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getDiscountAmount(), Booking_.discountAmount));
            }
            if (criteria.getTotalAmount() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getTotalAmount(), Booking_.totalAmount));
            }
            if (criteria.getExpiresAt() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getExpiresAt(), Booking_.expiresAt));
            }
            if (criteria.getStatus() != null) {
                specification = specification.and(buildSpecification(criteria.getStatus(), Booking_.status));
            }
            if (criteria.getCustomerId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getCustomerId(), root -> root.join(Booking_.customer, JoinType.LEFT).get(User_.id))
                );
            }
            if (criteria.getTourId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getTourId(), root -> root.join(Booking_.tour, JoinType.LEFT).get(Tour_.id))
                );
            }
            if (criteria.getDepartureId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getDepartureId(), root ->
                        root.join(Booking_.departure, JoinType.LEFT).get(TourDeparture_.id)
                    )
                );
            }
            if (criteria.getSelectedDepartureFlightOptionId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getSelectedDepartureFlightOptionId(), root ->
                        root.join(Booking_.selectedDepartureFlightOption, JoinType.LEFT).get(DepartureFlightOption_.id)
                    )
                );
            }
            if (criteria.getSelectedDepartureRoomOptionId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getSelectedDepartureRoomOptionId(), root ->
                        root.join(Booking_.selectedDepartureRoomOption, JoinType.LEFT).get(DepartureRoomOption_.id)
                    )
                );
            }
            if (criteria.getTourReviewId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getTourReviewId(), root -> root.join(Booking_.tourReview, JoinType.LEFT).get(TourReview_.id)
                    )
                );
            }
        }
        return specification;
    }
}
