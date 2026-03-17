package com.java.gindevp.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.java.gindevp.domain.TourReview} entity. This class is used
 * in {@link com.java.gindevp.web.rest.TourReviewResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /tour-reviews?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TourReviewCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private IntegerFilter rating;

    private StringFilter title;

    private InstantFilter reviewedAt;

    private InstantFilter repliedAt;

    private LongFilter bookingId;

    private LongFilter tourId;

    private LongFilter reviewerId;

    private Boolean distinct;

    public TourReviewCriteria() {}

    public TourReviewCriteria(TourReviewCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.rating = other.optionalRating().map(IntegerFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.reviewedAt = other.optionalReviewedAt().map(InstantFilter::copy).orElse(null);
        this.repliedAt = other.optionalRepliedAt().map(InstantFilter::copy).orElse(null);
        this.bookingId = other.optionalBookingId().map(LongFilter::copy).orElse(null);
        this.tourId = other.optionalTourId().map(LongFilter::copy).orElse(null);
        this.reviewerId = other.optionalReviewerId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TourReviewCriteria copy() {
        return new TourReviewCriteria(this);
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

    public IntegerFilter getRating() {
        return rating;
    }

    public Optional<IntegerFilter> optionalRating() {
        return Optional.ofNullable(rating);
    }

    public IntegerFilter rating() {
        if (rating == null) {
            setRating(new IntegerFilter());
        }
        return rating;
    }

    public void setRating(IntegerFilter rating) {
        this.rating = rating;
    }

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
    }

    public InstantFilter getReviewedAt() {
        return reviewedAt;
    }

    public Optional<InstantFilter> optionalReviewedAt() {
        return Optional.ofNullable(reviewedAt);
    }

    public InstantFilter reviewedAt() {
        if (reviewedAt == null) {
            setReviewedAt(new InstantFilter());
        }
        return reviewedAt;
    }

    public void setReviewedAt(InstantFilter reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public InstantFilter getRepliedAt() {
        return repliedAt;
    }

    public Optional<InstantFilter> optionalRepliedAt() {
        return Optional.ofNullable(repliedAt);
    }

    public InstantFilter repliedAt() {
        if (repliedAt == null) {
            setRepliedAt(new InstantFilter());
        }
        return repliedAt;
    }

    public void setRepliedAt(InstantFilter repliedAt) {
        this.repliedAt = repliedAt;
    }

    public LongFilter getBookingId() {
        return bookingId;
    }

    public Optional<LongFilter> optionalBookingId() {
        return Optional.ofNullable(bookingId);
    }

    public LongFilter bookingId() {
        if (bookingId == null) {
            setBookingId(new LongFilter());
        }
        return bookingId;
    }

    public void setBookingId(LongFilter bookingId) {
        this.bookingId = bookingId;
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

    public LongFilter getReviewerId() {
        return reviewerId;
    }

    public Optional<LongFilter> optionalReviewerId() {
        return Optional.ofNullable(reviewerId);
    }

    public LongFilter reviewerId() {
        if (reviewerId == null) {
            setReviewerId(new LongFilter());
        }
        return reviewerId;
    }

    public void setReviewerId(LongFilter reviewerId) {
        this.reviewerId = reviewerId;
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
        final TourReviewCriteria that = (TourReviewCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(rating, that.rating) &&
            Objects.equals(title, that.title) &&
            Objects.equals(reviewedAt, that.reviewedAt) &&
            Objects.equals(repliedAt, that.repliedAt) &&
            Objects.equals(bookingId, that.bookingId) &&
            Objects.equals(tourId, that.tourId) &&
            Objects.equals(reviewerId, that.reviewerId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, rating, title, reviewedAt, repliedAt, bookingId, tourId, reviewerId, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TourReviewCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalRating().map(f -> "rating=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalReviewedAt().map(f -> "reviewedAt=" + f + ", ").orElse("") +
            optionalRepliedAt().map(f -> "repliedAt=" + f + ", ").orElse("") +
            optionalBookingId().map(f -> "bookingId=" + f + ", ").orElse("") +
            optionalTourId().map(f -> "tourId=" + f + ", ").orElse("") +
            optionalReviewerId().map(f -> "reviewerId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
