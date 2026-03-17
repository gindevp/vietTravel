package com.java.gindevp.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.DepartureRoomOption} entity. This class is used
 * in {@link com.java.gindevp.web.rest.DepartureRoomOptionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /departure-room-options?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DepartureRoomOptionCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private BigDecimalFilter extraPrice;

    private BooleanFilter isDefault;

    private LongFilter departureId;

    private LongFilter hotelRoomId;

    private Boolean distinct;

    public DepartureRoomOptionCriteria() {}

    public DepartureRoomOptionCriteria(DepartureRoomOptionCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.extraPrice = other.optionalExtraPrice().map(BigDecimalFilter::copy).orElse(null);
        this.isDefault = other.optionalIsDefault().map(BooleanFilter::copy).orElse(null);
        this.departureId = other.optionalDepartureId().map(LongFilter::copy).orElse(null);
        this.hotelRoomId = other.optionalHotelRoomId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DepartureRoomOptionCriteria copy() {
        return new DepartureRoomOptionCriteria(this);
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

    public LongFilter getHotelRoomId() {
        return hotelRoomId;
    }

    public Optional<LongFilter> optionalHotelRoomId() {
        return Optional.ofNullable(hotelRoomId);
    }

    public LongFilter hotelRoomId() {
        if (hotelRoomId == null) {
            setHotelRoomId(new LongFilter());
        }
        return hotelRoomId;
    }

    public void setHotelRoomId(LongFilter hotelRoomId) {
        this.hotelRoomId = hotelRoomId;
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
        final DepartureRoomOptionCriteria that = (DepartureRoomOptionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(extraPrice, that.extraPrice) &&
            Objects.equals(isDefault, that.isDefault) &&
            Objects.equals(departureId, that.departureId) &&
            Objects.equals(hotelRoomId, that.hotelRoomId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, extraPrice, isDefault, departureId, hotelRoomId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DepartureRoomOptionCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalExtraPrice().map(f -> "extraPrice=" + f + ", ").orElse("") +
            optionalIsDefault().map(f -> "isDefault=" + f + ", ").orElse("") +
            optionalDepartureId().map(f -> "departureId=" + f + ", ").orElse("") +
            optionalHotelRoomId().map(f -> "hotelRoomId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
