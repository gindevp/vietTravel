package com.java.gindevp.domain;

import static com.java.gindevp.domain.TourDepartureTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourDepartureTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourDeparture.class);
        TourDeparture tourDeparture1 = getTourDepartureSample1();
        TourDeparture tourDeparture2 = new TourDeparture();
        assertThat(tourDeparture1).isNotEqualTo(tourDeparture2);

        tourDeparture2.setId(tourDeparture1.getId());
        assertThat(tourDeparture1).isEqualTo(tourDeparture2);

        tourDeparture2 = getTourDepartureSample2();
        assertThat(tourDeparture1).isNotEqualTo(tourDeparture2);
    }

    @Test
    void tourTest() {
        TourDeparture tourDeparture = getTourDepartureRandomSampleGenerator();
        Tour tourBack = getTourRandomSampleGenerator();

        tourDeparture.setTour(tourBack);
        assertThat(tourDeparture.getTour()).isEqualTo(tourBack);

        tourDeparture.tour(null);
        assertThat(tourDeparture.getTour()).isNull();
    }
}
