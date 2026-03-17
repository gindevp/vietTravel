package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.BookingStatusHistory;
import com.java.gindevp.domain.GroupDiscountRule;
import com.java.gindevp.domain.enumeration.BookingStatus;
import com.java.gindevp.repository.BookingRepository;
import com.java.gindevp.repository.BookingStatusHistoryRepository;
import com.java.gindevp.repository.GroupDiscountRuleRepository;
import com.java.gindevp.service.BookingService;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.mapper.BookingMapper;
import com.java.gindevp.web.rest.errors.BadRequestAlertException;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.Booking}.
 */
@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private static final Logger LOG = LoggerFactory.getLogger(BookingServiceImpl.class);

    private final BookingRepository bookingRepository;
    private final GroupDiscountRuleRepository groupDiscountRuleRepository;
    private final BookingStatusHistoryRepository bookingStatusHistoryRepository;

    private final BookingMapper bookingMapper;

    public BookingServiceImpl(
        BookingRepository bookingRepository,
        GroupDiscountRuleRepository groupDiscountRuleRepository,
        BookingStatusHistoryRepository bookingStatusHistoryRepository,
        BookingMapper bookingMapper
    ) {
        this.bookingRepository = bookingRepository;
        this.groupDiscountRuleRepository = groupDiscountRuleRepository;
        this.bookingStatusHistoryRepository = bookingStatusHistoryRepository;
        this.bookingMapper = bookingMapper;
    }

    @Override
    public BookingDTO save(BookingDTO bookingDTO) {
        LOG.debug("Request to save Booking : {}", bookingDTO);
        Booking booking = bookingMapper.toEntity(bookingDTO);
        applyBusinessRules(booking);
        booking = bookingRepository.save(booking);
        createStatusHistory(booking, booking.getStatus(), booking.getStatus(), "Booking created");
        return bookingMapper.toDto(booking);
    }

    @Override
    public BookingDTO update(BookingDTO bookingDTO) {
        LOG.debug("Request to update Booking : {}", bookingDTO);
        Booking booking = bookingMapper.toEntity(bookingDTO);
        BookingStatus previousStatus = bookingRepository.findById(booking.getId()).map(Booking::getStatus).orElse(booking.getStatus());
        applyBusinessRules(booking);
        booking = bookingRepository.save(booking);
        createStatusHistory(booking, previousStatus, booking.getStatus(), "Booking updated");
        return bookingMapper.toDto(booking);
    }

    @Override
    public Optional<BookingDTO> partialUpdate(BookingDTO bookingDTO) {
        LOG.debug("Request to partially update Booking : {}", bookingDTO);
        return bookingRepository
            .findById(bookingDTO.getId())
            .map(existingBooking -> {
                BookingStatus previousStatus = existingBooking.getStatus();
                bookingMapper.partialUpdate(existingBooking, bookingDTO);
                applyBusinessRules(existingBooking);
                Booking saved = bookingRepository.save(existingBooking);
                createStatusHistory(saved, previousStatus, saved.getStatus(), "Booking partially updated");
                return bookingMapper.toDto(saved);
            });
    }

    public Page<BookingDTO> findAllWithEagerRelationships(Pageable pageable) {
        return bookingRepository.findAllWithEagerRelationships(pageable).map(bookingMapper::toDto);
    }

    /**
     *  Get all the bookings where TourReview is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<BookingDTO> findAllWhereTourReviewIsNull() {
        LOG.debug("Request to get all bookings where TourReview is null");
        return StreamSupport.stream(bookingRepository.findAll().spliterator(), false)
            .filter(booking -> booking.getTourReview() == null)
            .map(bookingMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BookingDTO> findOne(Long id) {
        LOG.debug("Request to get Booking : {}", id);
        return bookingRepository.findOneWithEagerRelationships(id).map(bookingMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Booking : {}", id);
        bookingRepository.deleteById(id);
    }

    private void applyBusinessRules(Booking booking) {
        if (booking.getDeparture() == null || booking.getTour() == null) {
            throw new BadRequestAlertException("Tour and departure are required", "booking", "tourdeparturerequired");
        }

        if (booking.getDeparture().getTour().getId() == null || booking.getTour().getId() == null) {
            throw new BadRequestAlertException("Tour and departure must be persisted", "booking", "touridrequired");
        }
        if (!booking.getDeparture().getTour().getId().equals(booking.getTour().getId())) {
            throw new BadRequestAlertException("Departure does not belong to selected tour", "booking", "departuretourmismatch");
        }

        int adults = safeInt(booking.getAdults());
        int children = safeInt(booking.getChildren());
        int infants = safeInt(booking.getInfants());
        int computedGuests = adults + children + infants;
        if (computedGuests <= 0) {
            throw new BadRequestAlertException("At least one passenger is required", "booking", "invalidguestcount");
        }
        if (computedGuests > 30) {
            throw new BadRequestAlertException("Group larger than 30 must contact sales", "booking", "contactonlygroup");
        }
        booking.setTotalGuests(computedGuests);

        BigDecimal subTotal = defaultMoney(booking.getSubTotal());
        BigDecimal flightSurcharge = defaultMoney(booking.getFlightSurcharge());
        BigDecimal hotelSurcharge = defaultMoney(booking.getHotelSurcharge());
        BigDecimal discountAmount = BigDecimal.ZERO;

        if (computedGuests >= 10 && booking.getTour().getId() != null) {
            List<GroupDiscountRule> rules = groupDiscountRuleRepository.findByTourIdAndActiveTrueOrderByMinGuestsDesc(
                booking.getTour().getId()
            );
            discountAmount = rules
                .stream()
                .filter(rule -> computedGuests >= rule.getMinGuests())
                .filter(rule -> rule.getMaxGuests() == null || computedGuests <= rule.getMaxGuests())
                .findFirst()
                .map(rule -> subTotal.multiply(rule.getDiscountPercent().divide(BigDecimal.valueOf(100))))
                .orElse(BigDecimal.ZERO);
        }
        booking.setDiscountAmount(discountAmount.max(BigDecimal.ZERO));
        booking.setTotalAmount(
            subTotal.add(flightSurcharge).add(hotelSurcharge).subtract(booking.getDiscountAmount()).max(BigDecimal.ZERO)
        );

        if (booking.getStatus() == BookingStatus.PENDING_PAYMENT && booking.getExpiresAt() == null) {
            booking.setExpiresAt(Instant.now().plusSeconds(15 * 60));
        }
    }

    private void createStatusHistory(Booking booking, BookingStatus fromStatus, BookingStatus toStatus, String note) {
        if (booking.getId() == null || fromStatus == null || toStatus == null) {
            return;
        }
        if (fromStatus == toStatus && !"Booking created".equals(note)) {
            return;
        }
        BookingStatusHistory history = new BookingStatusHistory();
        history.setBooking(booking);
        history.setFromStatus(fromStatus);
        history.setToStatus(toStatus);
        history.setChangedAt(Instant.now());
        history.setNote(note);
        bookingStatusHistoryRepository.save(history);
    }

    private int safeInt(Integer value) {
        return value == null ? 0 : value;
    }

    private BigDecimal defaultMoney(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
