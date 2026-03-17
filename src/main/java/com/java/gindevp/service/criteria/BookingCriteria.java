package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.BookingStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.Booking} entity. This class is used
 * in {@link com.java.gindevp.web.rest.BookingResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /bookings?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class BookingCriteria implements Serializable, Criteria {

    /**
     * Class for filtering BookingStatus
     */
    public static class BookingStatusFilter extends Filter<BookingStatus> {

        public BookingStatusFilter() {}

        public BookingStatusFilter(BookingStatusFilter filter) {
            super(filter);
        }

        @Override
        public BookingStatusFilter copy() {
            return new BookingStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter bookingCode;

    private StringFilter contactName;

    private StringFilter contactEmail;

    private StringFilter contactPhone;

    private IntegerFilter adults;

    private IntegerFilter children;

    private IntegerFilter infants;

    private IntegerFilter totalGuests;

    private BigDecimalFilter subTotal;

    private BigDecimalFilter flightSurcharge;

    private BigDecimalFilter hotelSurcharge;

    private BigDecimalFilter discountAmount;

    private BigDecimalFilter totalAmount;

    private InstantFilter expiresAt;

    private BookingStatusFilter status;

    private LongFilter customerId;

    private LongFilter tourId;

    private LongFilter departureId;

    private LongFilter selectedDepartureFlightOptionId;

    private LongFilter selectedDepartureRoomOptionId;

    private LongFilter tourReviewId;

    private Boolean distinct;

    public BookingCriteria() {}

    public BookingCriteria(BookingCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.bookingCode = other.optionalBookingCode().map(StringFilter::copy).orElse(null);
        this.contactName = other.optionalContactName().map(StringFilter::copy).orElse(null);
        this.contactEmail = other.optionalContactEmail().map(StringFilter::copy).orElse(null);
        this.contactPhone = other.optionalContactPhone().map(StringFilter::copy).orElse(null);
        this.adults = other.optionalAdults().map(IntegerFilter::copy).orElse(null);
        this.children = other.optionalChildren().map(IntegerFilter::copy).orElse(null);
        this.infants = other.optionalInfants().map(IntegerFilter::copy).orElse(null);
        this.totalGuests = other.optionalTotalGuests().map(IntegerFilter::copy).orElse(null);
        this.subTotal = other.optionalSubTotal().map(BigDecimalFilter::copy).orElse(null);
        this.flightSurcharge = other.optionalFlightSurcharge().map(BigDecimalFilter::copy).orElse(null);
        this.hotelSurcharge = other.optionalHotelSurcharge().map(BigDecimalFilter::copy).orElse(null);
        this.discountAmount = other.optionalDiscountAmount().map(BigDecimalFilter::copy).orElse(null);
        this.totalAmount = other.optionalTotalAmount().map(BigDecimalFilter::copy).orElse(null);
        this.expiresAt = other.optionalExpiresAt().map(InstantFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(BookingStatusFilter::copy).orElse(null);
        this.customerId = other.optionalCustomerId().map(LongFilter::copy).orElse(null);
        this.tourId = other.optionalTourId().map(LongFilter::copy).orElse(null);
        this.departureId = other.optionalDepartureId().map(LongFilter::copy).orElse(null);
        this.selectedDepartureFlightOptionId = other.optionalSelectedDepartureFlightOptionId().map(LongFilter::copy).orElse(null);
        this.selectedDepartureRoomOptionId = other.optionalSelectedDepartureRoomOptionId().map(LongFilter::copy).orElse(null);
        this.tourReviewId = other.optionalTourReviewId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public BookingCriteria copy() {
        return new BookingCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getBookingCode() {
        return bookingCode;
    }

    public Optional<StringFilter> optionalBookingCode() {
        return Optional.ofNullable(bookingCode);
    }

    public StringFilter bookingCode() {
        if (bookingCode == null) {
            setBookingCode(new StringFilter());
        }
        return bookingCode;
    }

    public void setBookingCode(StringFilter bookingCode) {
        this.bookingCode = bookingCode;
    }

    public StringFilter getContactName() {
        return contactName;
    }

    public Optional<StringFilter> optionalContactName() {
        return Optional.ofNullable(contactName);
    }

    public StringFilter contactName() {
        if (contactName == null) {
            setContactName(new StringFilter());
        }
        return contactName;
    }

    public void setContactName(StringFilter contactName) {
        this.contactName = contactName;
    }

    public StringFilter getContactEmail() {
        return contactEmail;
    }

    public Optional<StringFilter> optionalContactEmail() {
        return Optional.ofNullable(contactEmail);
    }

    public StringFilter contactEmail() {
        if (contactEmail == null) {
            setContactEmail(new StringFilter());
        }
        return contactEmail;
    }

    public void setContactEmail(StringFilter contactEmail) {
        this.contactEmail = contactEmail;
    }

    public StringFilter getContactPhone() {
        return contactPhone;
    }

    public Optional<StringFilter> optionalContactPhone() {
        return Optional.ofNullable(contactPhone);
    }

    public StringFilter contactPhone() {
        if (contactPhone == null) {
            setContactPhone(new StringFilter());
        }
        return contactPhone;
    }

    public void setContactPhone(StringFilter contactPhone) {
        this.contactPhone = contactPhone;
    }

    public IntegerFilter getAdults() {
        return adults;
    }

    public Optional<IntegerFilter> optionalAdults() {
        return Optional.ofNullable(adults);
    }

    public IntegerFilter adults() {
        if (adults == null) {
            setAdults(new IntegerFilter());
        }
        return adults;
    }

    public void setAdults(IntegerFilter adults) {
        this.adults = adults;
    }

    public IntegerFilter getChildren() {
        return children;
    }

    public Optional<IntegerFilter> optionalChildren() {
        return Optional.ofNullable(children);
    }

    public IntegerFilter children() {
        if (children == null) {
            setChildren(new IntegerFilter());
        }
        return children;
    }

    public void setChildren(IntegerFilter children) {
        this.children = children;
    }

    public IntegerFilter getInfants() {
        return infants;
    }

    public Optional<IntegerFilter> optionalInfants() {
        return Optional.ofNullable(infants);
    }

    public IntegerFilter infants() {
        if (infants == null) {
            setInfants(new IntegerFilter());
        }
        return infants;
    }

    public void setInfants(IntegerFilter infants) {
        this.infants = infants;
    }

    public IntegerFilter getTotalGuests() {
        return totalGuests;
    }

    public Optional<IntegerFilter> optionalTotalGuests() {
        return Optional.ofNullable(totalGuests);
    }

    public IntegerFilter totalGuests() {
        if (totalGuests == null) {
            setTotalGuests(new IntegerFilter());
        }
        return totalGuests;
    }

    public void setTotalGuests(IntegerFilter totalGuests) {
        this.totalGuests = totalGuests;
    }

    public BigDecimalFilter getSubTotal() {
        return subTotal;
    }

    public Optional<BigDecimalFilter> optionalSubTotal() {
        return Optional.ofNullable(subTotal);
    }

    public BigDecimalFilter subTotal() {
        if (subTotal == null) {
            setSubTotal(new BigDecimalFilter());
        }
        return subTotal;
    }

    public void setSubTotal(BigDecimalFilter subTotal) {
        this.subTotal = subTotal;
    }

    public BigDecimalFilter getFlightSurcharge() {
        return flightSurcharge;
    }

    public Optional<BigDecimalFilter> optionalFlightSurcharge() {
        return Optional.ofNullable(flightSurcharge);
    }

    public BigDecimalFilter flightSurcharge() {
        if (flightSurcharge == null) {
            setFlightSurcharge(new BigDecimalFilter());
        }
        return flightSurcharge;
    }

    public void setFlightSurcharge(BigDecimalFilter flightSurcharge) {
        this.flightSurcharge = flightSurcharge;
    }

    public BigDecimalFilter getHotelSurcharge() {
        return hotelSurcharge;
    }

    public Optional<BigDecimalFilter> optionalHotelSurcharge() {
        return Optional.ofNullable(hotelSurcharge);
    }

    public BigDecimalFilter hotelSurcharge() {
        if (hotelSurcharge == null) {
            setHotelSurcharge(new BigDecimalFilter());
        }
        return hotelSurcharge;
    }

    public void setHotelSurcharge(BigDecimalFilter hotelSurcharge) {
        this.hotelSurcharge = hotelSurcharge;
    }

    public BigDecimalFilter getDiscountAmount() {
        return discountAmount;
    }

    public Optional<BigDecimalFilter> optionalDiscountAmount() {
        return Optional.ofNullable(discountAmount);
    }

    public BigDecimalFilter discountAmount() {
        if (discountAmount == null) {
            setDiscountAmount(new BigDecimalFilter());
        }
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimalFilter discountAmount) {
        this.discountAmount = discountAmount;
    }

    public BigDecimalFilter getTotalAmount() {
        return totalAmount;
    }

    public Optional<BigDecimalFilter> optionalTotalAmount() {
        return Optional.ofNullable(totalAmount);
    }

    public BigDecimalFilter totalAmount() {
        if (totalAmount == null) {
            setTotalAmount(new BigDecimalFilter());
        }
        return totalAmount;
    }

    public void setTotalAmount(BigDecimalFilter totalAmount) {
        this.totalAmount = totalAmount;
    }

    public InstantFilter getExpiresAt() {
        return expiresAt;
    }

    public Optional<InstantFilter> optionalExpiresAt() {
        return Optional.ofNullable(expiresAt);
    }

    public InstantFilter expiresAt() {
        if (expiresAt == null) {
            setExpiresAt(new InstantFilter());
        }
        return expiresAt;
    }

    public void setExpiresAt(InstantFilter expiresAt) {
        this.expiresAt = expiresAt;
    }

    public BookingStatusFilter getStatus() {
        return status;
    }

    public Optional<BookingStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public BookingStatusFilter status() {
        if (status == null) {
            setStatus(new BookingStatusFilter());
        }
        return status;
    }

    public void setStatus(BookingStatusFilter status) {
        this.status = status;
    }

    public LongFilter getCustomerId() {
        return customerId;
    }

    public Optional<LongFilter> optionalCustomerId() {
        return Optional.ofNullable(customerId);
    }

    public LongFilter customerId() {
        if (customerId == null) {
            setCustomerId(new LongFilter());
        }
        return customerId;
    }

    public void setCustomerId(LongFilter customerId) {
        this.customerId = customerId;
    }

    public LongFilter getTourId() {
        return tourId;
    }

    public Optional<LongFilter> optionalTourId() {
        return Optional.ofNullable(tourId);
    }

    public LongFilter tourId() {
        if (tourId == null) {
            setTourId(new LongFilter());
        }
        return tourId;
    }

    public void setTourId(LongFilter tourId) {
        this.tourId = tourId;
    }

    public LongFilter getDepartureId() {
        return departureId;
    }

    public Optional<LongFilter> optionalDepartureId() {
        return Optional.ofNullable(departureId);
    }

    public LongFilter departureId() {
        if (departureId == null) {
            setDepartureId(new LongFilter());
        }
        return departureId;
    }

    public void setDepartureId(LongFilter departureId) {
        this.departureId = departureId;
    }

    public LongFilter getSelectedDepartureFlightOptionId() {
        return selectedDepartureFlightOptionId;
    }

    public Optional<LongFilter> optionalSelectedDepartureFlightOptionId() {
        return Optional.ofNullable(selectedDepartureFlightOptionId);
    }

    public LongFilter selectedDepartureFlightOptionId() {
        if (selectedDepartureFlightOptionId == null) {
            setSelectedDepartureFlightOptionId(new LongFilter());
        }
        return selectedDepartureFlightOptionId;
    }

    public void setSelectedDepartureFlightOptionId(LongFilter selectedDepartureFlightOptionId) {
        this.selectedDepartureFlightOptionId = selectedDepartureFlightOptionId;
    }

    public LongFilter getSelectedDepartureRoomOptionId() {
        return selectedDepartureRoomOptionId;
    }

    public Optional<LongFilter> optionalSelectedDepartureRoomOptionId() {
        return Optional.ofNullable(selectedDepartureRoomOptionId);
    }

    public LongFilter selectedDepartureRoomOptionId() {
        if (selectedDepartureRoomOptionId == null) {
            setSelectedDepartureRoomOptionId(new LongFilter());
        }
        return selectedDepartureRoomOptionId;
    }

    public void setSelectedDepartureRoomOptionId(LongFilter selectedDepartureRoomOptionId) {
        this.selectedDepartureRoomOptionId = selectedDepartureRoomOptionId;
    }

    public LongFilter getTourReviewId() {
        return tourReviewId;
    }

    public Optional<LongFilter> optionalTourReviewId() {
        return Optional.ofNullable(tourReviewId);
    }

    public LongFilter tourReviewId() {
        if (tourReviewId == null) {
            setTourReviewId(new LongFilter());
        }
        return tourReviewId;
    }

    public void setTourReviewId(LongFilter tourReviewId) {
        this.tourReviewId = tourReviewId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final BookingCriteria that = (BookingCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(bookingCode, that.bookingCode) &&
            Objects.equals(contactName, that.contactName) &&
            Objects.equals(contactEmail, that.contactEmail) &&
            Objects.equals(contactPhone, that.contactPhone) &&
            Objects.equals(adults, that.adults) &&
            Objects.equals(children, that.children) &&
            Objects.equals(infants, that.infants) &&
            Objects.equals(totalGuests, that.totalGuests) &&
            Objects.equals(subTotal, that.subTotal) &&
            Objects.equals(flightSurcharge, that.flightSurcharge) &&
            Objects.equals(hotelSurcharge, that.hotelSurcharge) &&
            Objects.equals(discountAmount, that.discountAmount) &&
            Objects.equals(totalAmount, that.totalAmount) &&
            Objects.equals(expiresAt, that.expiresAt) &&
            Objects.equals(status, that.status) &&
            Objects.equals(customerId, that.customerId) &&
            Objects.equals(tourId, that.tourId) &&
            Objects.equals(departureId, that.departureId) &&
            Objects.equals(selectedDepartureFlightOptionId, that.selectedDepartureFlightOptionId) &&
            Objects.equals(selectedDepartureRoomOptionId, that.selectedDepartureRoomOptionId) &&
            Objects.equals(tourReviewId, that.tourReviewId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            bookingCode,
            contactName,
            contactEmail,
            contactPhone,
            adults,
            children,
            infants,
            totalGuests,
            subTotal,
            flightSurcharge,
            hotelSurcharge,
            discountAmount,
            totalAmount,
            expiresAt,
            status,
            customerId,
            tourId,
            departureId,
            selectedDepartureFlightOptionId,
            selectedDepartureRoomOptionId,
            tourReviewId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "BookingCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalBookingCode().map(f -> "bookingCode=" + f + ", ").orElse("") +
            optionalContactName().map(f -> "contactName=" + f + ", ").orElse("") +
            optionalContactEmail().map(f -> "contactEmail=" + f + ", ").orElse("") +
            optionalContactPhone().map(f -> "contactPhone=" + f + ", ").orElse("") +
            optionalAdults().map(f -> "adults=" + f + ", ").orElse("") +
            optionalChildren().map(f -> "children=" + f + ", ").orElse("") +
            optionalInfants().map(f -> "infants=" + f + ", ").orElse("") +
            optionalTotalGuests().map(f -> "totalGuests=" + f + ", ").orElse("") +
            optionalSubTotal().map(f -> "subTotal=" + f + ", ").orElse("") +
            optionalFlightSurcharge().map(f -> "flightSurcharge=" + f + ", ").orElse("") +
            optionalHotelSurcharge().map(f -> "hotelSurcharge=" + f + ", ").orElse("") +
            optionalDiscountAmount().map(f -> "discountAmount=" + f + ", ").orElse("") +
            optionalTotalAmount().map(f -> "totalAmount=" + f + ", ").orElse("") +
            optionalExpiresAt().map(f -> "expiresAt=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCustomerId().map(f -> "customerId=" + f + ", ").orElse("") +
            optionalTourId().map(f -> "tourId=" + f + ", ").orElse("") +
            optionalDepartureId().map(f -> "departureId=" + f + ", ").orElse("") +
            optionalSelectedDepartureFlightOptionId().map(f -> "selectedDepartureFlightOptionId=" + f + ", ").orElse("") +
            optionalSelectedDepartureRoomOptionId().map(f -> "selectedDepartureRoomOptionId=" + f + ", ").orElse("") +
            optionalTourReviewId().map(f -> "tourReviewId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
