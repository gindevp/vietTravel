package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.TourCategory;
import com.java.gindevp.domain.enumeration.TourRegion;
import com.java.gindevp.domain.enumeration.TourStatus;
import com.java.gindevp.domain.enumeration.TravelStyle;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.Tour} entity. This class is used
 * in {@link com.java.gindevp.web.rest.TourResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /tours?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TourRegion
     */
    public static class TourRegionFilter extends Filter<TourRegion> {

        public TourRegionFilter() {}

        public TourRegionFilter(TourRegionFilter filter) {
            super(filter);
        }

        @Override
        public TourRegionFilter copy() {
            return new TourRegionFilter(this);
        }
    }

    /**
     * Class for filtering TourCategory
     */
    public static class TourCategoryFilter extends Filter<TourCategory> {

        public TourCategoryFilter() {}

        public TourCategoryFilter(TourCategoryFilter filter) {
            super(filter);
        }

        @Override
        public TourCategoryFilter copy() {
            return new TourCategoryFilter(this);
        }
    }

    /**
     * Class for filtering TravelStyle
     */
    public static class TravelStyleFilter extends Filter<TravelStyle> {

        public TravelStyleFilter() {}

        public TravelStyleFilter(TravelStyleFilter filter) {
            super(filter);
        }

        @Override
        public TravelStyleFilter copy() {
            return new TravelStyleFilter(this);
        }
    }

    /**
     * Class for filtering TourStatus
     */
    public static class TourStatusFilter extends Filter<TourStatus> {

        public TourStatusFilter() {}

        public TourStatusFilter(TourStatusFilter filter) {
            super(filter);
        }

        @Override
        public TourStatusFilter copy() {
            return new TourStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter name;

    private StringFilter tourCode;

    private TourRegionFilter region;

    private TourCategoryFilter category;

    private TravelStyleFilter travelStyle;

    private IntegerFilter durationDays;

    private IntegerFilter durationNights;

    private StringFilter departurePoint;

    private StringFilter destination;

    private BigDecimalFilter basePriceAdult;

    private BigDecimalFilter basePriceChild;

    private BigDecimalFilter basePriceInfant;

    private IntegerFilter contactOnlyAbove;

    private TourStatusFilter status;

    private LongFilter agencyId;

    private LongFilter createdById;

    private Boolean distinct;

    public TourCriteria() {}

    public TourCriteria(TourCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.tourCode = other.optionalTourCode().map(StringFilter::copy).orElse(null);
        this.region = other.optionalRegion().map(TourRegionFilter::copy).orElse(null);
        this.category = other.optionalCategory().map(TourCategoryFilter::copy).orElse(null);
        this.travelStyle = other.optionalTravelStyle().map(TravelStyleFilter::copy).orElse(null);
        this.durationDays = other.optionalDurationDays().map(IntegerFilter::copy).orElse(null);
        this.durationNights = other.optionalDurationNights().map(IntegerFilter::copy).orElse(null);
        this.departurePoint = other.optionalDeparturePoint().map(StringFilter::copy).orElse(null);
        this.destination = other.optionalDestination().map(StringFilter::copy).orElse(null);
        this.basePriceAdult = other.optionalBasePriceAdult().map(BigDecimalFilter::copy).orElse(null);
        this.basePriceChild = other.optionalBasePriceChild().map(BigDecimalFilter::copy).orElse(null);
        this.basePriceInfant = other.optionalBasePriceInfant().map(BigDecimalFilter::copy).orElse(null);
        this.contactOnlyAbove = other.optionalContactOnlyAbove().map(IntegerFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(TourStatusFilter::copy).orElse(null);
        this.agencyId = other.optionalAgencyId().map(LongFilter::copy).orElse(null);
        this.createdById = other.optionalCreatedById().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TourCriteria copy() {
        return new TourCriteria(this);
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

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public StringFilter getTourCode() {
        return tourCode;
    }

    public Optional<StringFilter> optionalTourCode() {
        return Optional.ofNullable(tourCode);
    }

    public StringFilter tourCode() {
        if (tourCode == null) {
            setTourCode(new StringFilter());
        }
        return tourCode;
    }

    public void setTourCode(StringFilter tourCode) {
        this.tourCode = tourCode;
    }

    public TourRegionFilter getRegion() {
        return region;
    }

    public Optional<TourRegionFilter> optionalRegion() {
        return Optional.ofNullable(region);
    }

    public TourRegionFilter region() {
        if (region == null) {
            setRegion(new TourRegionFilter());
        }
        return region;
    }

    public void setRegion(TourRegionFilter region) {
        this.region = region;
    }

    public TourCategoryFilter getCategory() {
        return category;
    }

    public Optional<TourCategoryFilter> optionalCategory() {
        return Optional.ofNullable(category);
    }

    public TourCategoryFilter category() {
        if (category == null) {
            setCategory(new TourCategoryFilter());
        }
        return category;
    }

    public void setCategory(TourCategoryFilter category) {
        this.category = category;
    }

    public TravelStyleFilter getTravelStyle() {
        return travelStyle;
    }

    public Optional<TravelStyleFilter> optionalTravelStyle() {
        return Optional.ofNullable(travelStyle);
    }

    public TravelStyleFilter travelStyle() {
        if (travelStyle == null) {
            setTravelStyle(new TravelStyleFilter());
        }
        return travelStyle;
    }

    public void setTravelStyle(TravelStyleFilter travelStyle) {
        this.travelStyle = travelStyle;
    }

    public IntegerFilter getDurationDays() {
        return durationDays;
    }

    public Optional<IntegerFilter> optionalDurationDays() {
        return Optional.ofNullable(durationDays);
    }

    public IntegerFilter durationDays() {
        if (durationDays == null) {
            setDurationDays(new IntegerFilter());
        }
        return durationDays;
    }

    public void setDurationDays(IntegerFilter durationDays) {
        this.durationDays = durationDays;
    }

    public IntegerFilter getDurationNights() {
        return durationNights;
    }

    public Optional<IntegerFilter> optionalDurationNights() {
        return Optional.ofNullable(durationNights);
    }

    public IntegerFilter durationNights() {
        if (durationNights == null) {
            setDurationNights(new IntegerFilter());
        }
        return durationNights;
    }

    public void setDurationNights(IntegerFilter durationNights) {
        this.durationNights = durationNights;
    }

    public StringFilter getDeparturePoint() {
        return departurePoint;
    }

    public Optional<StringFilter> optionalDeparturePoint() {
        return Optional.ofNullable(departurePoint);
    }

    public StringFilter departurePoint() {
        if (departurePoint == null) {
            setDeparturePoint(new StringFilter());
        }
        return departurePoint;
    }

    public void setDeparturePoint(StringFilter departurePoint) {
        this.departurePoint = departurePoint;
    }

    public StringFilter getDestination() {
        return destination;
    }

    public Optional<StringFilter> optionalDestination() {
        return Optional.ofNullable(destination);
    }

    public StringFilter destination() {
        if (destination == null) {
            setDestination(new StringFilter());
        }
        return destination;
    }

    public void setDestination(StringFilter destination) {
        this.destination = destination;
    }

    public BigDecimalFilter getBasePriceAdult() {
        return basePriceAdult;
    }

    public Optional<BigDecimalFilter> optionalBasePriceAdult() {
        return Optional.ofNullable(basePriceAdult);
    }

    public BigDecimalFilter basePriceAdult() {
        if (basePriceAdult == null) {
            setBasePriceAdult(new BigDecimalFilter());
        }
        return basePriceAdult;
    }

    public void setBasePriceAdult(BigDecimalFilter basePriceAdult) {
        this.basePriceAdult = basePriceAdult;
    }

    public BigDecimalFilter getBasePriceChild() {
        return basePriceChild;
    }

    public Optional<BigDecimalFilter> optionalBasePriceChild() {
        return Optional.ofNullable(basePriceChild);
    }

    public BigDecimalFilter basePriceChild() {
        if (basePriceChild == null) {
            setBasePriceChild(new BigDecimalFilter());
        }
        return basePriceChild;
    }

    public void setBasePriceChild(BigDecimalFilter basePriceChild) {
        this.basePriceChild = basePriceChild;
    }

    public BigDecimalFilter getBasePriceInfant() {
        return basePriceInfant;
    }

    public Optional<BigDecimalFilter> optionalBasePriceInfant() {
        return Optional.ofNullable(basePriceInfant);
    }

    public BigDecimalFilter basePriceInfant() {
        if (basePriceInfant == null) {
            setBasePriceInfant(new BigDecimalFilter());
        }
        return basePriceInfant;
    }

    public void setBasePriceInfant(BigDecimalFilter basePriceInfant) {
        this.basePriceInfant = basePriceInfant;
    }

    public IntegerFilter getContactOnlyAbove() {
        return contactOnlyAbove;
    }

    public Optional<IntegerFilter> optionalContactOnlyAbove() {
        return Optional.ofNullable(contactOnlyAbove);
    }

    public IntegerFilter contactOnlyAbove() {
        if (contactOnlyAbove == null) {
            setContactOnlyAbove(new IntegerFilter());
        }
        return contactOnlyAbove;
    }

    public void setContactOnlyAbove(IntegerFilter contactOnlyAbove) {
        this.contactOnlyAbove = contactOnlyAbove;
    }

    public TourStatusFilter getStatus() {
        return status;
    }

    public Optional<TourStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public TourStatusFilter status() {
        if (status == null) {
            setStatus(new TourStatusFilter());
        }
        return status;
    }

    public void setStatus(TourStatusFilter status) {
        this.status = status;
    }

    public LongFilter getAgencyId() {
        return agencyId;
    }

    public Optional<LongFilter> optionalAgencyId() {
        return Optional.ofNullable(agencyId);
    }

    public LongFilter agencyId() {
        if (agencyId == null) {
            setAgencyId(new LongFilter());
        }
        return agencyId;
    }

    public void setAgencyId(LongFilter agencyId) {
        this.agencyId = agencyId;
    }

    public LongFilter getCreatedById() {
        return createdById;
    }

    public Optional<LongFilter> optionalCreatedById() {
        return Optional.ofNullable(createdById);
    }

    public LongFilter createdById() {
        if (createdById == null) {
            setCreatedById(new LongFilter());
        }
        return createdById;
    }

    public void setCreatedById(LongFilter createdById) {
        this.createdById = createdById;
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
        final TourCriteria that = (TourCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(name, that.name) &&
            Objects.equals(tourCode, that.tourCode) &&
            Objects.equals(region, that.region) &&
            Objects.equals(category, that.category) &&
            Objects.equals(travelStyle, that.travelStyle) &&
            Objects.equals(durationDays, that.durationDays) &&
            Objects.equals(durationNights, that.durationNights) &&
            Objects.equals(departurePoint, that.departurePoint) &&
            Objects.equals(destination, that.destination) &&
            Objects.equals(basePriceAdult, that.basePriceAdult) &&
            Objects.equals(basePriceChild, that.basePriceChild) &&
            Objects.equals(basePriceInfant, that.basePriceInfant) &&
            Objects.equals(contactOnlyAbove, that.contactOnlyAbove) &&
            Objects.equals(status, that.status) &&
            Objects.equals(agencyId, that.agencyId) &&
            Objects.equals(createdById, that.createdById) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            name,
            tourCode,
            region,
            category,
            travelStyle,
            durationDays,
            durationNights,
            departurePoint,
            destination,
            basePriceAdult,
            basePriceChild,
            basePriceInfant,
            contactOnlyAbove,
            status,
            agencyId,
            createdById,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalTourCode().map(f -> "tourCode=" + f + ", ").orElse("") +
            optionalRegion().map(f -> "region=" + f + ", ").orElse("") +
            optionalCategory().map(f -> "category=" + f + ", ").orElse("") +
            optionalTravelStyle().map(f -> "travelStyle=" + f + ", ").orElse("") +
            optionalDurationDays().map(f -> "durationDays=" + f + ", ").orElse("") +
            optionalDurationNights().map(f -> "durationNights=" + f + ", ").orElse("") +
            optionalDeparturePoint().map(f -> "departurePoint=" + f + ", ").orElse("") +
            optionalDestination().map(f -> "destination=" + f + ", ").orElse("") +
            optionalBasePriceAdult().map(f -> "basePriceAdult=" + f + ", ").orElse("") +
            optionalBasePriceChild().map(f -> "basePriceChild=" + f + ", ").orElse("") +
            optionalBasePriceInfant().map(f -> "basePriceInfant=" + f + ", ").orElse("") +
            optionalContactOnlyAbove().map(f -> "contactOnlyAbove=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalAgencyId().map(f -> "agencyId=" + f + ", ").orElse("") +
            optionalCreatedById().map(f -> "createdById=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
