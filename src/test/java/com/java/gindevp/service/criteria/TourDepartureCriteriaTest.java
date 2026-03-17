package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TourDepartureCriteriaTest {

    @Test
    void newTourDepartureCriteriaHasAllFiltersNullTest() {
        var tourDepartureCriteria = new TourDepartureCriteria();
        assertThat(tourDepartureCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void tourDepartureCriteriaFluentMethodsCreatesFiltersTest() {
        var tourDepartureCriteria = new TourDepartureCriteria();

        setAllFilters(tourDepartureCriteria);

        assertThat(tourDepartureCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void tourDepartureCriteriaCopyCreatesNullFilterTest() {
        var tourDepartureCriteria = new TourDepartureCriteria();
        var copy = tourDepartureCriteria.copy();

        assertThat(tourDepartureCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(tourDepartureCriteria)
        );
    }

    @Test
    void tourDepartureCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var tourDepartureCriteria = new TourDepartureCriteria();
        setAllFilters(tourDepartureCriteria);

        var copy = tourDepartureCriteria.copy();

        assertThat(tourDepartureCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(tourDepartureCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var tourDepartureCriteria = new TourDepartureCriteria();

        assertThat(tourDepartureCriteria).hasToString("TourDepartureCriteria{}");
    }

    private static void setAllFilters(TourDepartureCriteria tourDepartureCriteria) {
        tourDepartureCriteria.id();
        tourDepartureCriteria.departureDate();
        tourDepartureCriteria.returnDate();
        tourDepartureCriteria.capacity();
        tourDepartureCriteria.bookedSeats();
        tourDepartureCriteria.status();
        tourDepartureCriteria.tourId();
        tourDepartureCriteria.distinct();
    }

    private static Condition<TourDepartureCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDepartureDate()) &&
                condition.apply(criteria.getReturnDate()) &&
                condition.apply(criteria.getCapacity()) &&
                condition.apply(criteria.getBookedSeats()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getTourId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TourDepartureCriteria> copyFiltersAre(
        TourDepartureCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDepartureDate(), copy.getDepartureDate()) &&
                condition.apply(criteria.getReturnDate(), copy.getReturnDate()) &&
                condition.apply(criteria.getCapacity(), copy.getCapacity()) &&
                condition.apply(criteria.getBookedSeats(), copy.getBookedSeats()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getTourId(), copy.getTourId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
