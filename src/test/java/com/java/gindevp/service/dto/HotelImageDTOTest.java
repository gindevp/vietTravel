package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class HotelImageDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(HotelImageDTO.class);
        HotelImageDTO hotelImageDTO1 = new HotelImageDTO();
        hotelImageDTO1.setId(1L);
        HotelImageDTO hotelImageDTO2 = new HotelImageDTO();
        assertThat(hotelImageDTO1).isNotEqualTo(hotelImageDTO2);
        hotelImageDTO2.setId(hotelImageDTO1.getId());
        assertThat(hotelImageDTO1).isEqualTo(hotelImageDTO2);
        hotelImageDTO2.setId(2L);
        assertThat(hotelImageDTO1).isNotEqualTo(hotelImageDTO2);
        hotelImageDTO1.setId(null);
        assertThat(hotelImageDTO1).isNotEqualTo(hotelImageDTO2);
    }
}
