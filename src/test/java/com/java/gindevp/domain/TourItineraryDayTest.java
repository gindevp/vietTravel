package com.java.gindevp.domain;

import static com.java.gindevp.domain.TourItineraryDayTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourItineraryDayTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourItineraryDay.class);
        TourItineraryDay tourItineraryDay1 = getTourItineraryDaySample1();
        TourItineraryDay tourItineraryDay2 = new TourItineraryDay();
        assertThat(tourItineraryDay1).isNotEqualTo(tourItineraryDay2);

        tourItineraryDay2.setId(tourItineraryDay1.getId());
        assertThat(tourItineraryDay1).isEqualTo(tourItineraryDay2);

        tourItineraryDay2 = getTourItineraryDaySample2();
        assertThat(tourItineraryDay1).isNotEqualTo(tourItineraryDay2);
    }

    @Test
    void tourTest() {
        TourItineraryDay tourItineraryDay = getTourItineraryDayRandomSampleGenerator();
        Tour tourBack = getTourRandomSampleGenerator();

        tourItineraryDay.setTour(tourBack);
        assertThat(tourItineraryDay.getTour()).isEqualTo(tourBack);

        tourItineraryDay.tour(null);
        assertThat(tourItineraryDay.getTour()).isNull();
    }
}
