package com.java.gindevp.domain;

import static com.java.gindevp.domain.AgencyTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Tour.class);
        Tour tour1 = getTourSample1();
        Tour tour2 = new Tour();
        assertThat(tour1).isNotEqualTo(tour2);

        tour2.setId(tour1.getId());
        assertThat(tour1).isEqualTo(tour2);

        tour2 = getTourSample2();
        assertThat(tour1).isNotEqualTo(tour2);
    }

    @Test
    void agencyTest() {
        Tour tour = getTourRandomSampleGenerator();
        Agency agencyBack = getAgencyRandomSampleGenerator();

        tour.setAgency(agencyBack);
        assertThat(tour.getAgency()).isEqualTo(agencyBack);

        tour.agency(null);
        assertThat(tour.getAgency()).isNull();
    }
}
