package com.java.gindevp.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class HotelRoomCriteriaTest {

    @Test
    void newHotelRoomCriteriaHasAllFiltersNullTest() {
        var hotelRoomCriteria = new HotelRoomCriteria();
        assertThat(hotelRoomCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void hotelRoomCriteriaFluentMethodsCreatesFiltersTest() {
        var hotelRoomCriteria = new HotelRoomCriteria();

        setAllFilters(hotelRoomCriteria);

        assertThat(hotelRoomCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void hotelRoomCriteriaCopyCreatesNullFilterTest() {
        var hotelRoomCriteria = new HotelRoomCriteria();
        var copy = hotelRoomCriteria.copy();

        assertThat(hotelRoomCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(hotelRoomCriteria)
        );
    }

    @Test
    void hotelRoomCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var hotelRoomCriteria = new HotelRoomCriteria();
        setAllFilters(hotelRoomCriteria);

        var copy = hotelRoomCriteria.copy();

        assertThat(hotelRoomCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(hotelRoomCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var hotelRoomCriteria = new HotelRoomCriteria();

        assertThat(hotelRoomCriteria).hasToString("HotelRoomCriteria{}");
    }

    private static void setAllFilters(HotelRoomCriteria hotelRoomCriteria) {
        hotelRoomCriteria.id();
        hotelRoomCriteria.roomCode();
        hotelRoomCriteria.roomType();
        hotelRoomCriteria.roomName();
        hotelRoomCriteria.maxGuests();
        hotelRoomCriteria.pricePerNight();
        hotelRoomCriteria.totalRooms();
        hotelRoomCriteria.availableRooms();
        hotelRoomCriteria.hotelId();
        hotelRoomCriteria.distinct();
    }

    private static Condition<HotelRoomCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getRoomCode()) &&
                condition.apply(criteria.getRoomType()) &&
                condition.apply(criteria.getRoomName()) &&
                condition.apply(criteria.getMaxGuests()) &&
                condition.apply(criteria.getPricePerNight()) &&
                condition.apply(criteria.getTotalRooms()) &&
                condition.apply(criteria.getAvailableRooms()) &&
                condition.apply(criteria.getHotelId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<HotelRoomCriteria> copyFiltersAre(HotelRoomCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getRoomCode(), copy.getRoomCode()) &&
                condition.apply(criteria.getRoomType(), copy.getRoomType()) &&
                condition.apply(criteria.getRoomName(), copy.getRoomName()) &&
                condition.apply(criteria.getMaxGuests(), copy.getMaxGuests()) &&
                condition.apply(criteria.getPricePerNight(), copy.getPricePerNight()) &&
                condition.apply(criteria.getTotalRooms(), copy.getTotalRooms()) &&
                condition.apply(criteria.getAvailableRooms(), copy.getAvailableRooms()) &&
                condition.apply(criteria.getHotelId(), copy.getHotelId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
