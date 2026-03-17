package com.java.gindevp.domain;

import static com.java.gindevp.domain.HotelRoomTestSamples.*;
import static com.java.gindevp.domain.HotelTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HotelRoomTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HotelRoom.class);
        HotelRoom hotelRoom1 = getHotelRoomSample1();
        HotelRoom hotelRoom2 = new HotelRoom();
        assertThat(hotelRoom1).isNotEqualTo(hotelRoom2);

        hotelRoom2.setId(hotelRoom1.getId());
        assertThat(hotelRoom1).isEqualTo(hotelRoom2);

        hotelRoom2 = getHotelRoomSample2();
        assertThat(hotelRoom1).isNotEqualTo(hotelRoom2);
    }

    @Test
    void hotelTest() {
        HotelRoom hotelRoom = getHotelRoomRandomSampleGenerator();
        Hotel hotelBack = getHotelRandomSampleGenerator();

        hotelRoom.setHotel(hotelBack);
        assertThat(hotelRoom.getHotel()).isEqualTo(hotelBack);

        hotelRoom.hotel(null);
        assertThat(hotelRoom.getHotel()).isNull();
    }
}
