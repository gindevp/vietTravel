package com.java.gindevp.domain;

import static com.java.gindevp.domain.FlightFareTestSamples.*;
import static com.java.gindevp.domain.FlightTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FlightFareTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(FlightFare.class);
        FlightFare flightFare1 = getFlightFareSample1();
        FlightFare flightFare2 = new FlightFare();
        assertThat(flightFare1).isNotEqualTo(flightFare2);

        flightFare2.setId(flightFare1.getId());
        assertThat(flightFare1).isEqualTo(flightFare2);

        flightFare2 = getFlightFareSample2();
        assertThat(flightFare1).isNotEqualTo(flightFare2);
    }

    @Test
    void flightTest() {
        FlightFare flightFare = getFlightFareRandomSampleGenerator();
        Flight flightBack = getFlightRandomSampleGenerator();

        flightFare.setFlight(flightBack);
        assertThat(flightFare.getFlight()).isEqualTo(flightBack);

        flightFare.flight(null);
        assertThat(flightFare.getFlight()).isNull();
    }
}
