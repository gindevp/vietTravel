package com.java.gindevp.domain;

import static com.java.gindevp.domain.BookingTestSamples.*;
import static com.java.gindevp.domain.TourReviewTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourReviewTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourReview.class);
        TourReview tourReview1 = getTourReviewSample1();
        TourReview tourReview2 = new TourReview();
        assertThat(tourReview1).isNotEqualTo(tourReview2);

        tourReview2.setId(tourReview1.getId());
        assertThat(tourReview1).isEqualTo(tourReview2);

        tourReview2 = getTourReviewSample2();
        assertThat(tourReview1).isNotEqualTo(tourReview2);
    }

    @Test
    void bookingTest() {
        TourReview tourReview = getTourReviewRandomSampleGenerator();
        Booking bookingBack = getBookingRandomSampleGenerator();

        tourReview.setBooking(bookingBack);
        assertThat(tourReview.getBooking()).isEqualTo(bookingBack);

        tourReview.booking(null);
        assertThat(tourReview.getBooking()).isNull();
    }

    @Test
    void tourTest() {
        TourReview tourReview = getTourReviewRandomSampleGenerator();
        Tour tourBack = getTourRandomSampleGenerator();

        tourReview.setTour(tourBack);
        assertThat(tourReview.getTour()).isEqualTo(tourBack);

        tourReview.tour(null);
        assertThat(tourReview.getTour()).isNull();
    }
}
