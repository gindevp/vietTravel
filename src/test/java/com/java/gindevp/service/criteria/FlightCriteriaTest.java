package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class FlightCriteriaTest {

    @Test
    void newFlightCriteriaHasAllFiltersNullTest() {
        var flightCriteria = new FlightCriteria();
        assertThat(flightCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void flightCriteriaFluentMethodsCreatesFiltersTest() {
        var flightCriteria = new FlightCriteria();

        setAllFilters(flightCriteria);

        assertThat(flightCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void flightCriteriaCopyCreatesNullFilterTest() {
        var flightCriteria = new FlightCriteria();
        var copy = flightCriteria.copy();

        assertThat(flightCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(flightCriteria)
        );
    }

    @Test
    void flightCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var flightCriteria = new FlightCriteria();
        setAllFilters(flightCriteria);

        var copy = flightCriteria.copy();

        assertThat(flightCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(flightCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var flightCriteria = new FlightCriteria();

        assertThat(flightCriteria).hasToString("FlightCriteria{}");
    }

    private static void setAllFilters(FlightCriteria flightCriteria) {
        flightCriteria.id();
        flightCriteria.flightNumber();
        flightCriteria.departureAirport();
        flightCriteria.arrivalAirport();
        flightCriteria.departureTime();
        flightCriteria.arrivalTime();
        flightCriteria.status();
        flightCriteria.airlineId();
        flightCriteria.distinct();
    }

    private static Condition<FlightCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getFlightNumber()) &&
                condition.apply(criteria.getDepartureAirport()) &&
                condition.apply(criteria.getArrivalAirport()) &&
                condition.apply(criteria.getDepartureTime()) &&
                condition.apply(criteria.getArrivalTime()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getAirlineId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<FlightCriteria> copyFiltersAre(FlightCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getFlightNumber(), copy.getFlightNumber()) &&
                condition.apply(criteria.getDepartureAirport(), copy.getDepartureAirport()) &&
                condition.apply(criteria.getArrivalAirport(), copy.getArrivalAirport()) &&
                condition.apply(criteria.getDepartureTime(), copy.getDepartureTime()) &&
                condition.apply(criteria.getArrivalTime(), copy.getArrivalTime()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getAirlineId(), copy.getAirlineId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
