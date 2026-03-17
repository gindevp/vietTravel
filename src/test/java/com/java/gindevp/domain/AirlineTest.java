package com.java.gindevp.domain;

import static com.java.gindevp.domain.AgencyTestSamples.*;
import static com.java.gindevp.domain.AirlineTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class AirlineTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Airline.class);
        Airline airline1 = getAirlineSample1();
        Airline airline2 = new Airline();
        assertThat(airline1).isNotEqualTo(airline2);

        airline2.setId(airline1.getId());
        assertThat(airline1).isEqualTo(airline2);

        airline2 = getAirlineSample2();
        assertThat(airline1).isNotEqualTo(airline2);
    }

    @Test
    void agencyTest() {
        Airline airline = getAirlineRandomSampleGenerator();
        Agency agencyBack = getAgencyRandomSampleGenerator();

        airline.setAgency(agencyBack);
        assertThat(airline.getAgency()).isEqualTo(agencyBack);

        airline.agency(null);
        assertThat(airline.getAgency()).isNull();
    }
}
