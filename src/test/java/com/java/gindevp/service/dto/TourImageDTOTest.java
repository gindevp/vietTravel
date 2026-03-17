package com.java.gindevp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class TourImageDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TourImageDTO.class);
        TourImageDTO tourImageDTO1 = new TourImageDTO();
        tourImageDTO1.setId(1L);
        TourImageDTO tourImageDTO2 = new TourImageDTO();
        assertThat(tourImageDTO1).isNotEqualTo(tourImageDTO2);
        tourImageDTO2.setId(tourImageDTO1.getId());
        assertThat(tourImageDTO1).isEqualTo(tourImageDTO2);
        tourImageDTO2.setId(2L);
        assertThat(tourImageDTO1).isNotEqualTo(tourImageDTO2);
        tourImageDTO1.setId(null);
        assertThat(tourImageDTO1).isNotEqualTo(tourImageDTO2);
    }
}
