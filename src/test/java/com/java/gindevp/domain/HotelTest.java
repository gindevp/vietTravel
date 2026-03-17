package com.java.gindevp.domain;

import static com.java.gindevp.domain.AgencyTestSamples.*;
import static com.java.gindevp.domain.HotelTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HotelTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Hotel.class);
        Hotel hotel1 = getHotelSample1();
        Hotel hotel2 = new Hotel();
        assertThat(hotel1).isNotEqualTo(hotel2);

        hotel2.setId(hotel1.getId());
        assertThat(hotel1).isEqualTo(hotel2);

        hotel2 = getHotelSample2();
        assertThat(hotel1).isNotEqualTo(hotel2);
    }

    @Test
    void agencyTest() {
        Hotel hotel = getHotelRandomSampleGenerator();
        Agency agencyBack = getAgencyRandomSampleGenerator();

        hotel.setAgency(agencyBack);
        assertThat(hotel.getAgency()).isEqualTo(agencyBack);

        hotel.agency(null);
        assertThat(hotel.getAgency()).isNull();
    }
}
