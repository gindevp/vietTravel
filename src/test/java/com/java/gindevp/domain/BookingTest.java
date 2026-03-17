package com.java.gindevp.domain;

import static com.java.gindevp.domain.BookingTestSamples.*;
import static com.java.gindevp.domain.DepartureFlightOptionTestSamples.*;
import static com.java.gindevp.domain.DepartureRoomOptionTestSamples.*;
import static com.java.gindevp.domain.TourDepartureTestSamples.*;
import static com.java.gindevp.domain.TourReviewTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class BookingTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Booking.class);
        Booking booking1 = getBookingSample1();
        Booking booking2 = new Booking();
        assertThat(booking1).isNotEqualTo(booking2);

        booking2.setId(booking1.getId());
        assertThat(booking1).isEqualTo(booking2);

        booking2 = getBookingSample2();
        assertThat(booking1).isNotEqualTo(booking2);
    }

    @Test
    void tourTest() {
        Booking booking = getBookingRandomSampleGenerator();
        Tour tourBack = getTourRandomSampleGenerator();

        booking.setTour(tourBack);
        assertThat(booking.getTour()).isEqualTo(tourBack);

        booking.tour(null);
        assertThat(booking.getTour()).isNull();
    }

    @Test
    void departureTest() {
        Booking booking = getBookingRandomSampleGenerator();
        TourDeparture tourDepartureBack = getTourDepartureRandomSampleGenerator();

        booking.setDeparture(tourDepartureBack);
        assertThat(booking.getDeparture()).isEqualTo(tourDepartureBack);

        booking.departure(null);
        assertThat(booking.getDeparture()).isNull();
    }

    @Test
    void selectedDepartureFlightOptionTest() {
        Booking booking = getBookingRandomSampleGenerator();
        DepartureFlightOption departureFlightOptionBack = getDepartureFlightOptionRandomSampleGenerator();

        booking.setSelectedDepartureFlightOption(departureFlightOptionBack);
        assertThat(booking.getSelectedDepartureFlightOption()).isEqualTo(departureFlightOptionBack);

        booking.selectedDepartureFlightOption(null);
        assertThat(booking.getSelectedDepartureFlightOption()).isNull();
    }

    @Test
    void selectedDepartureRoomOptionTest() {
        Booking booking = getBookingRandomSampleGenerator();
        DepartureRoomOption departureRoomOptionBack = getDepartureRoomOptionRandomSampleGenerator();

        booking.setSelectedDepartureRoomOption(departureRoomOptionBack);
        assertThat(booking.getSelectedDepartureRoomOption()).isEqualTo(departureRoomOptionBack);

        booking.selectedDepartureRoomOption(null);
        assertThat(booking.getSelectedDepartureRoomOption()).isNull();
    }

    @Test
    void tourReviewTest() {
        Booking booking = getBookingRandomSampleGenerator();
        TourReview tourReviewBack = getTourReviewRandomSampleGenerator();

        booking.setTourReview(tourReviewBack);
        assertThat(booking.getTourReview()).isEqualTo(tourReviewBack);
        assertThat(tourReviewBack.getBooking()).isEqualTo(booking);

        booking.tourReview(null);
        assertThat(booking.getTourReview()).isNull();
        assertThat(tourReviewBack.getBooking()).isNull();
    }
}
