package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TourCriteriaTest {

    @Test
    void newTourCriteriaHasAllFiltersNullTest() {
        var tourCriteria = new TourCriteria();
        assertThat(tourCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void tourCriteriaFluentMethodsCreatesFiltersTest() {
        var tourCriteria = new TourCriteria();

        setAllFilters(tourCriteria);

        assertThat(tourCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void tourCriteriaCopyCreatesNullFilterTest() {
        var tourCriteria = new TourCriteria();
        var copy = tourCriteria.copy();

        assertThat(tourCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(tourCriteria)
        );
    }

    @Test
    void tourCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var tourCriteria = new TourCriteria();
        setAllFilters(tourCriteria);

        var copy = tourCriteria.copy();

        assertThat(tourCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(tourCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var tourCriteria = new TourCriteria();

        assertThat(tourCriteria).hasToString("TourCriteria{}");
    }

    private static void setAllFilters(TourCriteria tourCriteria) {
        tourCriteria.id();
        tourCriteria.name();
        tourCriteria.tourCode();
        tourCriteria.region();
        tourCriteria.category();
        tourCriteria.travelStyle();
        tourCriteria.durationDays();
        tourCriteria.durationNights();
        tourCriteria.departurePoint();
        tourCriteria.destination();
        tourCriteria.basePriceAdult();
        tourCriteria.basePriceChild();
        tourCriteria.basePriceInfant();
        tourCriteria.contactOnlyAbove();
        tourCriteria.status();
        tourCriteria.agencyId();
        tourCriteria.createdById();
        tourCriteria.distinct();
    }

    private static Condition<TourCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getTourCode()) &&
                condition.apply(criteria.getRegion()) &&
                condition.apply(criteria.getCategory()) &&
                condition.apply(criteria.getTravelStyle()) &&
                condition.apply(criteria.getDurationDays()) &&
                condition.apply(criteria.getDurationNights()) &&
                condition.apply(criteria.getDeparturePoint()) &&
                condition.apply(criteria.getDestination()) &&
                condition.apply(criteria.getBasePriceAdult()) &&
                condition.apply(criteria.getBasePriceChild()) &&
                condition.apply(criteria.getBasePriceInfant()) &&
                condition.apply(criteria.getContactOnlyAbove()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getAgencyId()) &&
                condition.apply(criteria.getCreatedById()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TourCriteria> copyFiltersAre(TourCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getTourCode(), copy.getTourCode()) &&
                condition.apply(criteria.getRegion(), copy.getRegion()) &&
                condition.apply(criteria.getCategory(), copy.getCategory()) &&
                condition.apply(criteria.getTravelStyle(), copy.getTravelStyle()) &&
                condition.apply(criteria.getDurationDays(), copy.getDurationDays()) &&
                condition.apply(criteria.getDurationNights(), copy.getDurationNights()) &&
                condition.apply(criteria.getDeparturePoint(), copy.getDeparturePoint()) &&
                condition.apply(criteria.getDestination(), copy.getDestination()) &&
                condition.apply(criteria.getBasePriceAdult(), copy.getBasePriceAdult()) &&
                condition.apply(criteria.getBasePriceChild(), copy.getBasePriceChild()) &&
                condition.apply(criteria.getBasePriceInfant(), copy.getBasePriceInfant()) &&
                condition.apply(criteria.getContactOnlyAbove(), copy.getContactOnlyAbove()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getAgencyId(), copy.getAgencyId()) &&
                condition.apply(criteria.getCreatedById(), copy.getCreatedById()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
