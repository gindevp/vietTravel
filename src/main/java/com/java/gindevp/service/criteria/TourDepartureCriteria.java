package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.DepartureStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.TourDeparture} entity. This class is used
 * in {@link com.java.gindevp.web.rest.TourDepartureResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /tour-departures?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourDepartureCriteria implements Serializable, Criteria {

    /**
     * Class for filtering DepartureStatus
     */
    public static class DepartureStatusFilter extends Filter<DepartureStatus> {

        public DepartureStatusFilter() {}

        public DepartureStatusFilter(DepartureStatusFilter filter) {
            super(filter);
        }

        @Override
        public DepartureStatusFilter copy() {
            return new DepartureStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter departureDate;

    private LocalDateFilter returnDate;

    private IntegerFilter capacity;

    private IntegerFilter bookedSeats;

    private DepartureStatusFilter status;

    private LongFilter tourId;

    private Boolean distinct;

    public TourDepartureCriteria() {}

    public TourDepartureCriteria(TourDepartureCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.departureDate = other.optionalDepartureDate().map(LocalDateFilter::copy).orElse(null);
        this.returnDate = other.optionalReturnDate().map(LocalDateFilter::copy).orElse(null);
        this.capacity = other.optionalCapacity().map(IntegerFilter::copy).orElse(null);
        this.bookedSeats = other.optionalBookedSeats().map(IntegerFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(DepartureStatusFilter::copy).orElse(null);
        this.tourId = other.optionalTourId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TourDepartureCriteria copy() {
        return new TourDepartureCriteria(this);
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

    public LocalDateFilter getDepartureDate() {
        return departureDate;
    }

    public Optional<LocalDateFilter> optionalDepartureDate() {
        return Optional.ofNullable(departureDate);
    }

    public LocalDateFilter departureDate() {
        if (departureDate == null) {
            setDepartureDate(new LocalDateFilter());
        }
        return departureDate;
    }

    public void setDepartureDate(LocalDateFilter departureDate) {
        this.departureDate = departureDate;
    }

    public LocalDateFilter getReturnDate() {
        return returnDate;
    }

    public Optional<LocalDateFilter> optionalReturnDate() {
        return Optional.ofNullable(returnDate);
    }

    public LocalDateFilter returnDate() {
        if (returnDate == null) {
            setReturnDate(new LocalDateFilter());
        }
        return returnDate;
    }

    public void setReturnDate(LocalDateFilter returnDate) {
        this.returnDate = returnDate;
    }

    public IntegerFilter getCapacity() {
        return capacity;
    }

    public Optional<IntegerFilter> optionalCapacity() {
        return Optional.ofNullable(capacity);
    }

    public IntegerFilter capacity() {
        if (capacity == null) {
            setCapacity(new IntegerFilter());
        }
        return capacity;
    }

    public void setCapacity(IntegerFilter capacity) {
        this.capacity = capacity;
    }

    public IntegerFilter getBookedSeats() {
        return bookedSeats;
    }

    public Optional<IntegerFilter> optionalBookedSeats() {
        return Optional.ofNullable(bookedSeats);
    }

    public IntegerFilter bookedSeats() {
        if (bookedSeats == null) {
            setBookedSeats(new IntegerFilter());
        }
        return bookedSeats;
    }

    public void setBookedSeats(IntegerFilter bookedSeats) {
        this.bookedSeats = bookedSeats;
    }

    public DepartureStatusFilter getStatus() {
        return status;
    }

    public Optional<DepartureStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public DepartureStatusFilter status() {
        if (status == null) {
            setStatus(new DepartureStatusFilter());
        }
        return status;
    }

    public void setStatus(DepartureStatusFilter status) {
        this.status = status;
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
        final TourDepartureCriteria that = (TourDepartureCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(departureDate, that.departureDate) &&
            Objects.equals(returnDate, that.returnDate) &&
            Objects.equals(capacity, that.capacity) &&
            Objects.equals(bookedSeats, that.bookedSeats) &&
            Objects.equals(status, that.status) &&
            Objects.equals(tourId, that.tourId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, departureDate, returnDate, capacity, bookedSeats, status, tourId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourDepartureCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDepartureDate().map(f -> "departureDate=" + f + ", ").orElse("") +
            optionalReturnDate().map(f -> "returnDate=" + f + ", ").orElse("") +
            optionalCapacity().map(f -> "capacity=" + f + ", ").orElse("") +
            optionalBookedSeats().map(f -> "bookedSeats=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalTourId().map(f -> "tourId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
