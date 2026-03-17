package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DepartureFlightOptionCriteriaTest {

    @Test
    void newDepartureFlightOptionCriteriaHasAllFiltersNullTest() {
        var departureFlightOptionCriteria = new DepartureFlightOptionCriteria();
        assertThat(departureFlightOptionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void departureFlightOptionCriteriaFluentMethodsCreatesFiltersTest() {
        var departureFlightOptionCriteria = new DepartureFlightOptionCriteria();

        setAllFilters(departureFlightOptionCriteria);

        assertThat(departureFlightOptionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void departureFlightOptionCriteriaCopyCreatesNullFilterTest() {
        var departureFlightOptionCriteria = new DepartureFlightOptionCriteria();
        var copy = departureFlightOptionCriteria.copy();

        assertThat(departureFlightOptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(departureFlightOptionCriteria)
        );
    }

    @Test
    void departureFlightOptionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var departureFlightOptionCriteria = new DepartureFlightOptionCriteria();
        setAllFilters(departureFlightOptionCriteria);

        var copy = departureFlightOptionCriteria.copy();

        assertThat(departureFlightOptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(departureFlightOptionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var departureFlightOptionCriteria = new DepartureFlightOptionCriteria();

        assertThat(departureFlightOptionCriteria).hasToString("DepartureFlightOptionCriteria{}");
    }

    private static void setAllFilters(DepartureFlightOptionCriteria departureFlightOptionCriteria) {
        departureFlightOptionCriteria.id();
        departureFlightOptionCriteria.extraPrice();
        departureFlightOptionCriteria.isDefault();
        departureFlightOptionCriteria.departureId();
        departureFlightOptionCriteria.flightFareId();
        departureFlightOptionCriteria.distinct();
    }

    private static Condition<DepartureFlightOptionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getExtraPrice()) &&
                condition.apply(criteria.getIsDefault()) &&
                condition.apply(criteria.getDepartureId()) &&
                condition.apply(criteria.getFlightFareId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DepartureFlightOptionCriteria> copyFiltersAre(
        DepartureFlightOptionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getExtraPrice(), copy.getExtraPrice()) &&
                condition.apply(criteria.getIsDefault(), copy.getIsDefault()) &&
                condition.apply(criteria.getDepartureId(), copy.getDepartureId()) &&
                condition.apply(criteria.getFlightFareId(), copy.getFlightFareId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
