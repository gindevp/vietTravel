package com.java.gindevp.domain;

import static com.java.gindevp.domain.DepartureRoomOptionTestSamples.*;
import static com.java.gindevp.domain.HotelRoomTestSamples.*;
import static com.java.gindevp.domain.TourDepartureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DepartureRoomOptionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DepartureRoomOption.class);
        DepartureRoomOption departureRoomOption1 = getDepartureRoomOptionSample1();
        DepartureRoomOption departureRoomOption2 = new DepartureRoomOption();
        assertThat(departureRoomOption1).isNotEqualTo(departureRoomOption2);

        departureRoomOption2.setId(departureRoomOption1.getId());
        assertThat(departureRoomOption1).isEqualTo(departureRoomOption2);

        departureRoomOption2 = getDepartureRoomOptionSample2();
        assertThat(departureRoomOption1).isNotEqualTo(departureRoomOption2);
    }

    @Test
    void departureTest() {
        DepartureRoomOption departureRoomOption = getDepartureRoomOptionRandomSampleGenerator();
        TourDeparture tourDepartureBack = getTourDepartureRandomSampleGenerator();

        departureRoomOption.setDeparture(tourDepartureBack);
        assertThat(departureRoomOption.getDeparture()).isEqualTo(tourDepartureBack);

        departureRoomOption.departure(null);
        assertThat(departureRoomOption.getDeparture()).isNull();
    }

    @Test
    void hotelRoomTest() {
        DepartureRoomOption departureRoomOption = getDepartureRoomOptionRandomSampleGenerator();
        HotelRoom hotelRoomBack = getHotelRoomRandomSampleGenerator();

        departureRoomOption.setHotelRoom(hotelRoomBack);
        assertThat(departureRoomOption.getHotelRoom()).isEqualTo(hotelRoomBack);

        departureRoomOption.hotelRoom(null);
        assertThat(departureRoomOption.getHotelRoom()).isNull();
    }
}
