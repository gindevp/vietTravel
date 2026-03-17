package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.FlightStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.Flight} entity. This class is used
 * in {@link com.java.gindevp.web.rest.FlightResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /flights?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class FlightCriteria implements Serializable, Criteria {

    /**
     * Class for filtering FlightStatus
     */
    public static class FlightStatusFilter extends Filter<FlightStatus> {

        public FlightStatusFilter() {}

        public FlightStatusFilter(FlightStatusFilter filter) {
            super(filter);
        }

        @Override
        public FlightStatusFilter copy() {
            return new FlightStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter flightNumber;

    private StringFilter departureAirport;

    private StringFilter arrivalAirport;

    private InstantFilter departureTime;

    private InstantFilter arrivalTime;

    private FlightStatusFilter status;

    private LongFilter airlineId;

    private Boolean distinct;

    public FlightCriteria() {}

    public FlightCriteria(FlightCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.flightNumber = other.optionalFlightNumber().map(StringFilter::copy).orElse(null);
        this.departureAirport = other.optionalDepartureAirport().map(StringFilter::copy).orElse(null);
        this.arrivalAirport = other.optionalArrivalAirport().map(StringFilter::copy).orElse(null);
        this.departureTime = other.optionalDepartureTime().map(InstantFilter::copy).orElse(null);
        this.arrivalTime = other.optionalArrivalTime().map(InstantFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(FlightStatusFilter::copy).orElse(null);
        this.airlineId = other.optionalAirlineId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public FlightCriteria copy() {
        return new FlightCriteria(this);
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

    public StringFilter getFlightNumber() {
        return flightNumber;
    }

    public Optional<StringFilter> optionalFlightNumber() {
        return Optional.ofNullable(flightNumber);
    }

    public StringFilter flightNumber() {
        if (flightNumber == null) {
            setFlightNumber(new StringFilter());
        }
        return flightNumber;
    }

    public void setFlightNumber(StringFilter flightNumber) {
        this.flightNumber = flightNumber;
    }

    public StringFilter getDepartureAirport() {
        return departureAirport;
    }

    public Optional<StringFilter> optionalDepartureAirport() {
        return Optional.ofNullable(departureAirport);
    }

    public StringFilter departureAirport() {
        if (departureAirport == null) {
            setDepartureAirport(new StringFilter());
        }
        return departureAirport;
    }

    public void setDepartureAirport(StringFilter departureAirport) {
        this.departureAirport = departureAirport;
    }

    public StringFilter getArrivalAirport() {
        return arrivalAirport;
    }

    public Optional<StringFilter> optionalArrivalAirport() {
        return Optional.ofNullable(arrivalAirport);
    }

    public StringFilter arrivalAirport() {
        if (arrivalAirport == null) {
            setArrivalAirport(new StringFilter());
        }
        return arrivalAirport;
    }

    public void setArrivalAirport(StringFilter arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }

    public InstantFilter getDepartureTime() {
        return departureTime;
    }

    public Optional<InstantFilter> optionalDepartureTime() {
        return Optional.ofNullable(departureTime);
    }

    public InstantFilter departureTime() {
        if (departureTime == null) {
            setDepartureTime(new InstantFilter());
        }
        return departureTime;
    }

    public void setDepartureTime(InstantFilter departureTime) {
        this.departureTime = departureTime;
    }

    public InstantFilter getArrivalTime() {
        return arrivalTime;
    }

    public Optional<InstantFilter> optionalArrivalTime() {
        return Optional.ofNullable(arrivalTime);
    }

    public InstantFilter arrivalTime() {
        if (arrivalTime == null) {
            setArrivalTime(new InstantFilter());
        }
        return arrivalTime;
    }

    public void setArrivalTime(InstantFilter arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public FlightStatusFilter getStatus() {
        return status;
    }

    public Optional<FlightStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public FlightStatusFilter status() {
        if (status == null) {
            setStatus(new FlightStatusFilter());
        }
        return status;
    }

    public void setStatus(FlightStatusFilter status) {
        this.status = status;
    }

    public LongFilter getAirlineId() {
        return airlineId;
    }

    public Optional<LongFilter> optionalAirlineId() {
        return Optional.ofNullable(airlineId);
    }

    public LongFilter airlineId() {
        if (airlineId == null) {
            setAirlineId(new LongFilter());
        }
        return airlineId;
    }

    public void setAirlineId(LongFilter airlineId) {
        this.airlineId = airlineId;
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
        final FlightCriteria that = (FlightCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(flightNumber, that.flightNumber) &&
            Objects.equals(departureAirport, that.departureAirport) &&
            Objects.equals(arrivalAirport, that.arrivalAirport) &&
            Objects.equals(departureTime, that.departureTime) &&
            Objects.equals(arrivalTime, that.arrivalTime) &&
            Objects.equals(status, that.status) &&
            Objects.equals(airlineId, that.airlineId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, flightNumber, departureAirport, arrivalAirport, departureTime, arrivalTime, status, airlineId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "FlightCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalFlightNumber().map(f -> "flightNumber=" + f + ", ").orElse("") +
            optionalDepartureAirport().map(f -> "departureAirport=" + f + ", ").orElse("") +
            optionalArrivalAirport().map(f -> "arrivalAirport=" + f + ", ").orElse("") +
            optionalDepartureTime().map(f -> "departureTime=" + f + ", ").orElse("") +
            optionalArrivalTime().map(f -> "arrivalTime=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalAirlineId().map(f -> "airlineId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
