package com.java.gindevp.domain;

import static com.java.gindevp.domain.AirlineTestSamples.*;
import static com.java.gindevp.domain.FlightTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FlightTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Flight.class);
        Flight flight1 = getFlightSample1();
        Flight flight2 = new Flight();
        assertThat(flight1).isNotEqualTo(flight2);

        flight2.setId(flight1.getId());
        assertThat(flight1).isEqualTo(flight2);

        flight2 = getFlightSample2();
        assertThat(flight1).isNotEqualTo(flight2);
    }

    @Test
    void airlineTest() {
        Flight flight = getFlightRandomSampleGenerator();
        Airline airlineBack = getAirlineRandomSampleGenerator();

        flight.setAirline(airlineBack);
        assertThat(flight.getAirline()).isEqualTo(airlineBack);

        flight.airline(null);
        assertThat(flight.getAirline()).isNull();
    }
}
