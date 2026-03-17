package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DepartureRoomOptionCriteriaTest {

    @Test
    void newDepartureRoomOptionCriteriaHasAllFiltersNullTest() {
        var departureRoomOptionCriteria = new DepartureRoomOptionCriteria();
        assertThat(departureRoomOptionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void departureRoomOptionCriteriaFluentMethodsCreatesFiltersTest() {
        var departureRoomOptionCriteria = new DepartureRoomOptionCriteria();

        setAllFilters(departureRoomOptionCriteria);

        assertThat(departureRoomOptionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void departureRoomOptionCriteriaCopyCreatesNullFilterTest() {
        var departureRoomOptionCriteria = new DepartureRoomOptionCriteria();
        var copy = departureRoomOptionCriteria.copy();

        assertThat(departureRoomOptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(departureRoomOptionCriteria)
        );
    }

    @Test
    void departureRoomOptionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var departureRoomOptionCriteria = new DepartureRoomOptionCriteria();
        setAllFilters(departureRoomOptionCriteria);

        var copy = departureRoomOptionCriteria.copy();

        assertThat(departureRoomOptionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(departureRoomOptionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var departureRoomOptionCriteria = new DepartureRoomOptionCriteria();

        assertThat(departureRoomOptionCriteria).hasToString("DepartureRoomOptionCriteria{}");
    }

    private static void setAllFilters(DepartureRoomOptionCriteria departureRoomOptionCriteria) {
        departureRoomOptionCriteria.id();
        departureRoomOptionCriteria.extraPrice();
        departureRoomOptionCriteria.isDefault();
        departureRoomOptionCriteria.departureId();
        departureRoomOptionCriteria.hotelRoomId();
        departureRoomOptionCriteria.distinct();
    }

    private static Condition<DepartureRoomOptionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getExtraPrice()) &&
                condition.apply(criteria.getIsDefault()) &&
                condition.apply(criteria.getDepartureId()) &&
                condition.apply(criteria.getHotelRoomId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DepartureRoomOptionCriteria> copyFiltersAre(
        DepartureRoomOptionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getExtraPrice(), copy.getExtraPrice()) &&
                condition.apply(criteria.getIsDefault(), copy.getIsDefault()) &&
                condition.apply(criteria.getDepartureId(), copy.getDepartureId()) &&
                condition.apply(criteria.getHotelRoomId(), copy.getHotelRoomId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
