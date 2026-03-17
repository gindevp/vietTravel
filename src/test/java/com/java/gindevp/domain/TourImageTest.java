package com.java.gindevp.domain;

import static com.java.gindevp.domain.TourImageTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourImageTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourImage.class);
        TourImage tourImage1 = getTourImageSample1();
        TourImage tourImage2 = new TourImage();
        assertThat(tourImage1).isNotEqualTo(tourImage2);

        tourImage2.setId(tourImage1.getId());
        assertThat(tourImage1).isEqualTo(tourImage2);

        tourImage2 = getTourImageSample2();
        assertThat(tourImage1).isNotEqualTo(tourImage2);
    }

    @Test
    void tourTest() {
        TourImage tourImage = getTourImageRandomSampleGenerator();
        Tour tourBack = getTourRandomSampleGenerator();

        tourImage.setTour(tourBack);
        assertThat(tourImage.getTour()).isEqualTo(tourBack);

        tourImage.tour(null);
        assertThat(tourImage.getTour()).isNull();
    }
}
