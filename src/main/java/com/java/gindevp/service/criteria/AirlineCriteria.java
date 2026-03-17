package com.java.gindevp.service.criteria;

import com.java.gindevp.domain.enumeration.AirlineStatus;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.Airline} entity. This class is used
 * in {@link com.java.gindevp.web.rest.AirlineResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /airlines?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AirlineCriteria implements Serializable, Criteria {

    /**
     * Class for filtering AirlineStatus
     */
    public static class AirlineStatusFilter extends Filter<AirlineStatus> {

        public AirlineStatusFilter() {}

        public AirlineStatusFilter(AirlineStatusFilter filter) {
            super(filter);
        }

        @Override
        public AirlineStatusFilter copy() {
            return new AirlineStatusFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter code;

    private StringFilter name;

    private StringFilter country;

    private AirlineStatusFilter status;

    private LongFilter agencyId;

    private Boolean distinct;

    public AirlineCriteria() {}

    public AirlineCriteria(AirlineCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.code = other.optionalCode().map(StringFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.country = other.optionalCountry().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(AirlineStatusFilter::copy).orElse(null);
        this.agencyId = other.optionalAgencyId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public AirlineCriteria copy() {
        return new AirlineCriteria(this);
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

    public StringFilter getCode() {
        return code;
    }

    public Optional<StringFilter> optionalCode() {
        return Optional.ofNullable(code);
    }

    public StringFilter code() {
        if (code == null) {
            setCode(new StringFilter());
        }
        return code;
    }

    public void setCode(StringFilter code) {
        this.code = code;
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

    public StringFilter getCountry() {
        return country;
    }

    public Optional<StringFilter> optionalCountry() {
        return Optional.ofNullable(country);
    }

    public StringFilter country() {
        if (country == null) {
            setCountry(new StringFilter());
        }
        return country;
    }

    public void setCountry(StringFilter country) {
        this.country = country;
    }

    public AirlineStatusFilter getStatus() {
        return status;
    }

    public Optional<AirlineStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public AirlineStatusFilter status() {
        if (status == null) {
            setStatus(new AirlineStatusFilter());
        }
        return status;
    }

    public void setStatus(AirlineStatusFilter status) {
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
        final AirlineCriteria that = (AirlineCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(code, that.code) &&
            Objects.equals(name, that.name) &&
            Objects.equals(country, that.country) &&
            Objects.equals(status, that.status) &&
            Objects.equals(agencyId, that.agencyId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, code, name, country, status, agencyId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AirlineCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCode().map(f -> "code=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalCountry().map(f -> "country=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalAgencyId().map(f -> "agencyId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
