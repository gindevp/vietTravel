package com.java.gindevp.domain;

import static com.java.gindevp.domain.AgencyTestSamples.*;
import static com.java.gindevp.domain.ArticleTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import com.java.gindevp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ArticleTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Article.class);
        Article article1 = getArticleSample1();
        Article article2 = new Article();
        assertThat(article1).isNotEqualTo(article2);

        article2.setId(article1.getId());
        assertThat(article1).isEqualTo(article2);

        article2 = getArticleSample2();
        assertThat(article1).isNotEqualTo(article2);
    }

    @Test
    void agencyTest() {
        Article article = getArticleRandomSampleGenerator();
        Agency agencyBack = getAgencyRandomSampleGenerator();

        article.setAgency(agencyBack);
        assertThat(article.getAgency()).isEqualTo(agencyBack);

        article.agency(null);
        assertThat(article.getAgency()).isNull();
    }
}
