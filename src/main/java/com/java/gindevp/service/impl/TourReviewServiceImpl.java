package com.java.gindevp.service.impl;

import com.java.gindevp.domain.TourReview;
import com.java.gindevp.domain.enumeration.BookingStatus;
import com.java.gindevp.repository.TourReviewRepository;
import com.java.gindevp.service.TourReviewService;
import com.java.gindevp.service.dto.TourReviewDTO;
import com.java.gindevp.service.mapper.TourReviewMapper;
import com.java.gindevp.web.rest.errors.BadRequestAlertException;
import java.time.Instant;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.TourReview}.
 */
@Service
@Transactional
public class TourReviewServiceImpl implements TourReviewService {

    private static final Logger LOG = LoggerFactory.getLogger(TourReviewServiceImpl.class);

    private final TourReviewRepository tourReviewRepository;

    private final TourReviewMapper tourReviewMapper;

    public TourReviewServiceImpl(TourReviewRepository tourReviewRepository, TourReviewMapper tourReviewMapper) {
        this.tourReviewRepository = tourReviewRepository;
        this.tourReviewMapper = tourReviewMapper;
    }

    @Override
    public TourReviewDTO save(TourReviewDTO tourReviewDTO) {
        LOG.debug("Request to save TourReview : {}", tourReviewDTO);
        TourReview tourReview = tourReviewMapper.toEntity(tourReviewDTO);
        validateReviewBusinessRules(tourReview);
        if (tourReview.getReviewedAt() == null) {
            tourReview.setReviewedAt(Instant.now());
        }
        tourReview = tourReviewRepository.save(tourReview);
        return tourReviewMapper.toDto(tourReview);
    }

    @Override
    public TourReviewDTO update(TourReviewDTO tourReviewDTO) {
        LOG.debug("Request to update TourReview : {}", tourReviewDTO);
        TourReview tourReview = tourReviewMapper.toEntity(tourReviewDTO);
        validateReviewBusinessRules(tourReview);
        tourReview = tourReviewRepository.save(tourReview);
        return tourReviewMapper.toDto(tourReview);
    }

    @Override
    public Optional<TourReviewDTO> partialUpdate(TourReviewDTO tourReviewDTO) {
        LOG.debug("Request to partially update TourReview : {}", tourReviewDTO);

        return tourReviewRepository
            .findById(tourReviewDTO.getId())
            .map(existingTourReview -> {
                tourReviewMapper.partialUpdate(existingTourReview, tourReviewDTO);
                validateReviewBusinessRules(existingTourReview);

                return existingTourReview;
            })
            .map(tourReviewRepository::save)
            .map(tourReviewMapper::toDto);
    }

    public Page<TourReviewDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tourReviewRepository.findAllWithEagerRelationships(pageable).map(tourReviewMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TourReviewDTO> findOne(Long id) {
        LOG.debug("Request to get TourReview : {}", id);
        return tourReviewRepository.findOneWithEagerRelationships(id).map(tourReviewMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TourReview : {}", id);
        tourReviewRepository.deleteById(id);
    }

    private void validateReviewBusinessRules(TourReview tourReview) {
        if (tourReview.getBooking() == null) {
            throw new BadRequestAlertException("Booking is required for review", "tourReview", "bookingrequired");
        }
        if (tourReview.getBooking().getStatus() != BookingStatus.COMPLETED) {
            throw new BadRequestAlertException("Only completed bookings can be reviewed", "tourReview", "bookingnotcompleted");
        }
        if (tourReview.getTour() == null || tourReview.getBooking().getTour() == null) {
            throw new BadRequestAlertException("Tour is required for review", "tourReview", "tourrequired");
        }
        if (tourReview.getTour().getId() == null || tourReview.getBooking().getTour().getId() == null) {
            throw new BadRequestAlertException("Review tour and booking tour must be persisted", "tourReview", "touridrequired");
        }
        if (!tourReview.getTour().getId().equals(tourReview.getBooking().getTour().getId())) {
            throw new BadRequestAlertException("Review tour must match booking tour", "tourReview", "tourmismatch");
        }
        if (tourReview.getReviewer() == null || tourReview.getBooking().getCustomer() == null) {
            throw new BadRequestAlertException("Reviewer is required for review", "tourReview", "reviewerrequired");
        }
        if (tourReview.getReviewer().getId() == null || tourReview.getBooking().getCustomer().getId() == null) {
            throw new BadRequestAlertException("Reviewer and customer must be persisted", "tourReview", "revieweridrequired");
        }
        if (!tourReview.getReviewer().getId().equals(tourReview.getBooking().getCustomer().getId())) {
            throw new BadRequestAlertException("Only booking owner can review", "tourReview", "reviewernotowner");
        }
    }
}
