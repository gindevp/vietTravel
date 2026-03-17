package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AirlineCriteriaTest {

    @Test
    void newAirlineCriteriaHasAllFiltersNullTest() {
        var airlineCriteria = new AirlineCriteria();
        assertThat(airlineCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void airlineCriteriaFluentMethodsCreatesFiltersTest() {
        var airlineCriteria = new AirlineCriteria();

        setAllFilters(airlineCriteria);

        assertThat(airlineCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void airlineCriteriaCopyCreatesNullFilterTest() {
        var airlineCriteria = new AirlineCriteria();
        var copy = airlineCriteria.copy();

        assertThat(airlineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(airlineCriteria)
        );
    }

    @Test
    void airlineCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var airlineCriteria = new AirlineCriteria();
        setAllFilters(airlineCriteria);

        var copy = airlineCriteria.copy();

        assertThat(airlineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(airlineCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var airlineCriteria = new AirlineCriteria();

        assertThat(airlineCriteria).hasToString("AirlineCriteria{}");
    }

    private static void setAllFilters(AirlineCriteria airlineCriteria) {
        airlineCriteria.id();
        airlineCriteria.code();
        airlineCriteria.name();
        airlineCriteria.country();
        airlineCriteria.status();
        airlineCriteria.agencyId();
        airlineCriteria.distinct();
    }

    private static Condition<AirlineCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCode()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getCountry()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getAgencyId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AirlineCriteria> copyFiltersAre(AirlineCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCode(), copy.getCode()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getCountry(), copy.getCountry()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getAgencyId(), copy.getAgencyId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
