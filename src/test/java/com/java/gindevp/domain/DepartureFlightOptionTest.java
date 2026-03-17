package com.java.gindevp.domain;

import static com.java.gindevp.domain.DepartureFlightOptionTestSamples.*;
import static com.java.gindevp.domain.FlightFareTestSamples.*;
import static com.java.gindevp.domain.TourDepartureTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class DepartureFlightOptionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(DepartureFlightOption.class);
        DepartureFlightOption departureFlightOption1 = getDepartureFlightOptionSample1();
        DepartureFlightOption departureFlightOption2 = new DepartureFlightOption();
        assertThat(departureFlightOption1).isNotEqualTo(departureFlightOption2);

        departureFlightOption2.setId(departureFlightOption1.getId());
        assertThat(departureFlightOption1).isEqualTo(departureFlightOption2);

        departureFlightOption2 = getDepartureFlightOptionSample2();
        assertThat(departureFlightOption1).isNotEqualTo(departureFlightOption2);
    }

    @Test
    void departureTest() {
        DepartureFlightOption departureFlightOption = getDepartureFlightOptionRandomSampleGenerator();
        TourDeparture tourDepartureBack = getTourDepartureRandomSampleGenerator();

        departureFlightOption.setDeparture(tourDepartureBack);
        assertThat(departureFlightOption.getDeparture()).isEqualTo(tourDepartureBack);

        departureFlightOption.departure(null);
        assertThat(departureFlightOption.getDeparture()).isNull();
    }

    @Test
    void flightFareTest() {
        DepartureFlightOption departureFlightOption = getDepartureFlightOptionRandomSampleGenerator();
        FlightFare flightFareBack = getFlightFareRandomSampleGenerator();

        departureFlightOption.setFlightFare(flightFareBack);
        assertThat(departureFlightOption.getFlightFare()).isEqualTo(flightFareBack);

        departureFlightOption.flightFare(null);
        assertThat(departureFlightOption.getFlightFare()).isNull();
    }
}
