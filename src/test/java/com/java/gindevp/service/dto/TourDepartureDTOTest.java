package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourDepartureDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourDepartureDTO.class);
        TourDepartureDTO tourDepartureDTO1 = new TourDepartureDTO();
        tourDepartureDTO1.setId(1L);
        TourDepartureDTO tourDepartureDTO2 = new TourDepartureDTO();
        assertThat(tourDepartureDTO1).isNotEqualTo(tourDepartureDTO2);
        tourDepartureDTO2.setId(tourDepartureDTO1.getId());
        assertThat(tourDepartureDTO1).isEqualTo(tourDepartureDTO2);
        tourDepartureDTO2.setId(2L);
        assertThat(tourDepartureDTO1).isNotEqualTo(tourDepartureDTO2);
        tourDepartureDTO1.setId(null);
        assertThat(tourDepartureDTO1).isNotEqualTo(tourDepartureDTO2);
    }
}
