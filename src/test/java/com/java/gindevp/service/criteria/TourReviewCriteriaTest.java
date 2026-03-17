package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TourReviewCriteriaTest {

    @Test
    void newTourReviewCriteriaHasAllFiltersNullTest() {
        var tourReviewCriteria = new TourReviewCriteria();
        assertThat(tourReviewCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void tourReviewCriteriaFluentMethodsCreatesFiltersTest() {
        var tourReviewCriteria = new TourReviewCriteria();

        setAllFilters(tourReviewCriteria);

        assertThat(tourReviewCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void tourReviewCriteriaCopyCreatesNullFilterTest() {
        var tourReviewCriteria = new TourReviewCriteria();
        var copy = tourReviewCriteria.copy();

        assertThat(tourReviewCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(tourReviewCriteria)
        );
    }

    @Test
    void tourReviewCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var tourReviewCriteria = new TourReviewCriteria();
        setAllFilters(tourReviewCriteria);

        var copy = tourReviewCriteria.copy();

        assertThat(tourReviewCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(tourReviewCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var tourReviewCriteria = new TourReviewCriteria();

        assertThat(tourReviewCriteria).hasToString("TourReviewCriteria{}");
    }

    private static void setAllFilters(TourReviewCriteria tourReviewCriteria) {
        tourReviewCriteria.id();
        tourReviewCriteria.rating();
        tourReviewCriteria.title();
        tourReviewCriteria.reviewedAt();
        tourReviewCriteria.repliedAt();
        tourReviewCriteria.bookingId();
        tourReviewCriteria.tourId();
        tourReviewCriteria.reviewerId();
        tourReviewCriteria.distinct();
    }

    private static Condition<TourReviewCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRating()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getReviewedAt()) &&
                condition.apply(criteria.getRepliedAt()) &&
                condition.apply(criteria.getBookingId()) &&
                condition.apply(criteria.getTourId()) &&
                condition.apply(criteria.getReviewerId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TourReviewCriteria> copyFiltersAre(TourReviewCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRating(), copy.getRating()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getReviewedAt(), copy.getReviewedAt()) &&
                condition.apply(criteria.getRepliedAt(), copy.getRepliedAt()) &&
                condition.apply(criteria.getBookingId(), copy.getBookingId()) &&
                condition.apply(criteria.getTourId(), copy.getTourId()) &&
                condition.apply(criteria.getReviewerId(), copy.getReviewerId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
