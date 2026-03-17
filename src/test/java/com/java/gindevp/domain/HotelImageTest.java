package com.java.gindevp.domain;

import static com.java.gindevp.domain.HotelImageTestSamples.*;
import static com.java.gindevp.domain.HotelTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HotelImageTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HotelImage.class);
        HotelImage hotelImage1 = getHotelImageSample1();
        HotelImage hotelImage2 = new HotelImage();
        assertThat(hotelImage1).isNotEqualTo(hotelImage2);

        hotelImage2.setId(hotelImage1.getId());
        assertThat(hotelImage1).isEqualTo(hotelImage2);

        hotelImage2 = getHotelImageSample2();
        assertThat(hotelImage1).isNotEqualTo(hotelImage2);
    }

    @Test
    void hotelTest() {
        HotelImage hotelImage = getHotelImageRandomSampleGenerator();
        Hotel hotelBack = getHotelRandomSampleGenerator();

        hotelImage.setHotel(hotelBack);
        assertThat(hotelImage.getHotel()).isEqualTo(hotelBack);

        hotelImage.hotel(null);
        assertThat(hotelImage.getHotel()).isNull();
    }
}
