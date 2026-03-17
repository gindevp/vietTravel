package com.java.gindevp.domain;

import static com.java.gindevp.domain.FavoriteTestSamples.*;
import static com.java.gindevp.domain.TourTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FavoriteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Favorite.class);
        Favorite favorite1 = getFavoriteSample1();
        Favorite favorite2 = new Favorite();
        assertThat(favorite1).isNotEqualTo(favorite2);

        favorite2.setId(favorite1.getId());
        assertThat(favorite1).isEqualTo(favorite2);

        favorite2 = getFavoriteSample2();
        assertThat(favorite1).isNotEqualTo(favorite2);
    }

    @Test
    void tourTest() {
        Favorite favorite = getFavoriteRandomSampleGenerator();
        Tour tourBack = getTourRandomSampleGenerator();

        favorite.setTour(tourBack);
        assertThat(favorite.getTour()).isEqualTo(tourBack);

        favorite.tour(null);
        assertThat(favorite.getTour()).isNull();
    }
}
