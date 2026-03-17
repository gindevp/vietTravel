package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourItineraryDayDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourItineraryDayDTO.class);
        TourItineraryDayDTO tourItineraryDayDTO1 = new TourItineraryDayDTO();
        tourItineraryDayDTO1.setId(1L);
        TourItineraryDayDTO tourItineraryDayDTO2 = new TourItineraryDayDTO();
        assertThat(tourItineraryDayDTO1).isNotEqualTo(tourItineraryDayDTO2);
        tourItineraryDayDTO2.setId(tourItineraryDayDTO1.getId());
        assertThat(tourItineraryDayDTO1).isEqualTo(tourItineraryDayDTO2);
        tourItineraryDayDTO2.setId(2L);
        assertThat(tourItineraryDayDTO1).isNotEqualTo(tourItineraryDayDTO2);
        tourItineraryDayDTO1.setId(null);
        assertThat(tourItineraryDayDTO1).isNotEqualTo(tourItineraryDayDTO2);
    }
}
