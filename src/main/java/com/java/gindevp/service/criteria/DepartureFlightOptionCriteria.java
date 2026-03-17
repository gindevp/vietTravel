package com.java.gindevp.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.DepartureFlightOption} entity. This class is used
 * in {@link com.java.gindevp.web.rest.DepartureFlightOptionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /departure-flight-options?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DepartureFlightOptionCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BigDecimalFilter extraPrice;

    private BooleanFilter isDefault;

    private LongFilter departureId;

    private LongFilter flightFareId;

    private Boolean distinct;

    public DepartureFlightOptionCriteria() {}

    public DepartureFlightOptionCriteria(DepartureFlightOptionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.extraPrice = other.optionalExtraPrice().map(BigDecimalFilter::copy).orElse(null);
        this.isDefault = other.optionalIsDefault().map(BooleanFilter::copy).orElse(null);
        this.departureId = other.optionalDepartureId().map(LongFilter::copy).orElse(null);
        this.flightFareId = other.optionalFlightFareId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DepartureFlightOptionCriteria copy() {
        return new DepartureFlightOptionCriteria(this);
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

    public BigDecimalFilter getExtraPrice() {
        return extraPrice;
    }

    public Optional<BigDecimalFilter> optionalExtraPrice() {
        return Optional.ofNullable(extraPrice);
    }

    public BigDecimalFilter extraPrice() {
        if (extraPrice == null) {
            setExtraPrice(new BigDecimalFilter());
        }
        return extraPrice;
    }

    public void setExtraPrice(BigDecimalFilter extraPrice) {
        this.extraPrice = extraPrice;
    }

    public BooleanFilter getIsDefault() {
        return isDefault;
    }

    public Optional<BooleanFilter> optionalIsDefault() {
        return Optional.ofNullable(isDefault);
    }

    public BooleanFilter isDefault() {
        if (isDefault == null) {
            setIsDefault(new BooleanFilter());
        }
        return isDefault;
    }

    public void setIsDefault(BooleanFilter isDefault) {
        this.isDefault = isDefault;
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

    public LongFilter getFlightFareId() {
        return flightFareId;
    }

    public Optional<LongFilter> optionalFlightFareId() {
        return Optional.ofNullable(flightFareId);
    }

    public LongFilter flightFareId() {
        if (flightFareId == null) {
            setFlightFareId(new LongFilter());
        }
        return flightFareId;
    }

    public void setFlightFareId(LongFilter flightFareId) {
        this.flightFareId = flightFareId;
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
        final DepartureFlightOptionCriteria that = (DepartureFlightOptionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(extraPrice, that.extraPrice) &&
            Objects.equals(isDefault, that.isDefault) &&
            Objects.equals(departureId, that.departureId) &&
            Objects.equals(flightFareId, that.flightFareId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, extraPrice, isDefault, departureId, flightFareId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DepartureFlightOptionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalExtraPrice().map(f -> "extraPrice=" + f + ", ").orElse("") +
            optionalIsDefault().map(f -> "isDefault=" + f + ", ").orElse("") +
            optionalDepartureId().map(f -> "departureId=" + f + ", ").orElse("") +
            optionalFlightFareId().map(f -> "flightFareId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
