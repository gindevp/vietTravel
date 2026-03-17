package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.ReviewMediaAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.ReviewMedia;
import com.java.gindevp.domain.TourReview;
import com.java.gindevp.repository.ReviewMediaRepository;
import com.java.gindevp.service.ReviewMediaService;
import com.java.gindevp.service.dto.ReviewMediaDTO;
import com.java.gindevp.service.mapper.ReviewMediaMapper;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link ReviewMediaResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ReviewMediaResourceIT {

    private static final byte[] DEFAULT_IMAGE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_IMAGE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_IMAGE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_IMAGE_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_CAPTION = "AAAAAAAAAA";
    private static final String UPDATED_CAPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_SORT_ORDER = 0;
    private static final Integer UPDATED_SORT_ORDER = 1;

    private static final String ENTITY_API_URL = "/api/review-medias";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ReviewMediaRepository reviewMediaRepository;

    @Mock
    private ReviewMediaRepository reviewMediaRepositoryMock;

    @Autowired
    private ReviewMediaMapper reviewMediaMapper;

    @Mock
    private ReviewMediaService reviewMediaServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restReviewMediaMockMvc;

    private ReviewMedia reviewMedia;

    private ReviewMedia insertedReviewMedia;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReviewMedia createEntity(EntityManager em) {
        ReviewMedia reviewMedia = new ReviewMedia()
            .image(DEFAULT_IMAGE)
            .imageContentType(DEFAULT_IMAGE_CONTENT_TYPE)
            .caption(DEFAULT_CAPTION)
            .sortOrder(DEFAULT_SORT_ORDER);
        // Add required entity
        TourReview tourReview;
        if (TestUtil.findAll(em, TourReview.class).isEmpty()) {
            tourReview = TourReviewResourceIT.createEntity(em);
            em.persist(tourReview);
            em.flush();
        } else {
            tourReview = TestUtil.findAll(em, TourReview.class).get(0);
        }
        reviewMedia.setReview(tourReview);
        return reviewMedia;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ReviewMedia createUpdatedEntity(EntityManager em) {
        ReviewMedia updatedReviewMedia = new ReviewMedia()
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);
        // Add required entity
        TourReview tourReview;
        if (TestUtil.findAll(em, TourReview.class).isEmpty()) {
            tourReview = TourReviewResourceIT.createUpdatedEntity(em);
            em.persist(tourReview);
            em.flush();
        } else {
            tourReview = TestUtil.findAll(em, TourReview.class).get(0);
        }
        updatedReviewMedia.setReview(tourReview);
        return updatedReviewMedia;
    }

    @BeforeEach
    public void initTest() {
        reviewMedia = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedReviewMedia != null) {
            reviewMediaRepository.delete(insertedReviewMedia);
            insertedReviewMedia = null;
        }
    }

    @Test
    @Transactional
    void createReviewMedia() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ReviewMedia
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);
        var returnedReviewMediaDTO = om.readValue(
            restReviewMediaMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reviewMediaDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ReviewMediaDTO.class
        );

        // Validate the ReviewMedia in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedReviewMedia = reviewMediaMapper.toEntity(returnedReviewMediaDTO);
        assertReviewMediaUpdatableFieldsEquals(returnedReviewMedia, getPersistedReviewMedia(returnedReviewMedia));

        insertedReviewMedia = returnedReviewMedia;
    }

    @Test
    @Transactional
    void createReviewMediaWithExistingId() throws Exception {
        // Create the ReviewMedia with an existing ID
        reviewMedia.setId(1L);
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restReviewMediaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reviewMediaDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSortOrderIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        reviewMedia.setSortOrder(null);

        // Create the ReviewMedia, which fails.
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        restReviewMediaMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reviewMediaDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllReviewMedias() throws Exception {
        // Initialize the database
        insertedReviewMedia = reviewMediaRepository.saveAndFlush(reviewMedia);

        // Get all the reviewMediaList
        restReviewMediaMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(reviewMedia.getId().intValue())))
            .andExpect(jsonPath("$.[*].imageContentType").value(hasItem(DEFAULT_IMAGE_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].image").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_IMAGE))))
            .andExpect(jsonPath("$.[*].caption").value(hasItem(DEFAULT_CAPTION)))
            .andExpect(jsonPath("$.[*].sortOrder").value(hasItem(DEFAULT_SORT_ORDER)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllReviewMediasWithEagerRelationshipsIsEnabled() throws Exception {
        when(reviewMediaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restReviewMediaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(reviewMediaServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllReviewMediasWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(reviewMediaServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restReviewMediaMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(reviewMediaRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getReviewMedia() throws Exception {
        // Initialize the database
        insertedReviewMedia = reviewMediaRepository.saveAndFlush(reviewMedia);

        // Get the reviewMedia
        restReviewMediaMockMvc
            .perform(get(ENTITY_API_URL_ID, reviewMedia.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(reviewMedia.getId().intValue()))
            .andExpect(jsonPath("$.imageContentType").value(DEFAULT_IMAGE_CONTENT_TYPE))
            .andExpect(jsonPath("$.image").value(Base64.getEncoder().encodeToString(DEFAULT_IMAGE)))
            .andExpect(jsonPath("$.caption").value(DEFAULT_CAPTION))
            .andExpect(jsonPath("$.sortOrder").value(DEFAULT_SORT_ORDER));
    }

    @Test
    @Transactional
    void getNonExistingReviewMedia() throws Exception {
        // Get the reviewMedia
        restReviewMediaMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingReviewMedia() throws Exception {
        // Initialize the database
        insertedReviewMedia = reviewMediaRepository.saveAndFlush(reviewMedia);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reviewMedia
        ReviewMedia updatedReviewMedia = reviewMediaRepository.findById(reviewMedia.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedReviewMedia are not directly saved in db
        em.detach(updatedReviewMedia);
        updatedReviewMedia
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(updatedReviewMedia);

        restReviewMediaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reviewMediaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reviewMediaDTO))
            )
            .andExpect(status().isOk());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedReviewMediaToMatchAllProperties(updatedReviewMedia);
    }

    @Test
    @Transactional
    void putNonExistingReviewMedia() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reviewMedia.setId(longCount.incrementAndGet());

        // Create the ReviewMedia
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReviewMediaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, reviewMediaDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reviewMediaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchReviewMedia() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reviewMedia.setId(longCount.incrementAndGet());

        // Create the ReviewMedia
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReviewMediaMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(reviewMediaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamReviewMedia() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reviewMedia.setId(longCount.incrementAndGet());

        // Create the ReviewMedia
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReviewMediaMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(reviewMediaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateReviewMediaWithPatch() throws Exception {
        // Initialize the database
        insertedReviewMedia = reviewMediaRepository.saveAndFlush(reviewMedia);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reviewMedia using partial update
        ReviewMedia partialUpdatedReviewMedia = new ReviewMedia();
        partialUpdatedReviewMedia.setId(reviewMedia.getId());

        partialUpdatedReviewMedia.sortOrder(UPDATED_SORT_ORDER);

        restReviewMediaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReviewMedia.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReviewMedia))
            )
            .andExpect(status().isOk());

        // Validate the ReviewMedia in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReviewMediaUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedReviewMedia, reviewMedia),
            getPersistedReviewMedia(reviewMedia)
        );
    }

    @Test
    @Transactional
    void fullUpdateReviewMediaWithPatch() throws Exception {
        // Initialize the database
        insertedReviewMedia = reviewMediaRepository.saveAndFlush(reviewMedia);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the reviewMedia using partial update
        ReviewMedia partialUpdatedReviewMedia = new ReviewMedia();
        partialUpdatedReviewMedia.setId(reviewMedia.getId());

        partialUpdatedReviewMedia
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);

        restReviewMediaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedReviewMedia.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedReviewMedia))
            )
            .andExpect(status().isOk());

        // Validate the ReviewMedia in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertReviewMediaUpdatableFieldsEquals(partialUpdatedReviewMedia, getPersistedReviewMedia(partialUpdatedReviewMedia));
    }

    @Test
    @Transactional
    void patchNonExistingReviewMedia() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reviewMedia.setId(longCount.incrementAndGet());

        // Create the ReviewMedia
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restReviewMediaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, reviewMediaDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reviewMediaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchReviewMedia() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reviewMedia.setId(longCount.incrementAndGet());

        // Create the ReviewMedia
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReviewMediaMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(reviewMediaDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamReviewMedia() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        reviewMedia.setId(longCount.incrementAndGet());

        // Create the ReviewMedia
        ReviewMediaDTO reviewMediaDTO = reviewMediaMapper.toDto(reviewMedia);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restReviewMediaMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(reviewMediaDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ReviewMedia in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteReviewMedia() throws Exception {
        // Initialize the database
        insertedReviewMedia = reviewMediaRepository.saveAndFlush(reviewMedia);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the reviewMedia
        restReviewMediaMockMvc
            .perform(delete(ENTITY_API_URL_ID, reviewMedia.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return reviewMediaRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected ReviewMedia getPersistedReviewMedia(ReviewMedia reviewMedia) {
        return reviewMediaRepository.findById(reviewMedia.getId()).orElseThrow();
    }

    protected void assertPersistedReviewMediaToMatchAllProperties(ReviewMedia expectedReviewMedia) {
        assertReviewMediaAllPropertiesEquals(expectedReviewMedia, getPersistedReviewMedia(expectedReviewMedia));
    }

    protected void assertPersistedReviewMediaToMatchUpdatableProperties(ReviewMedia expectedReviewMedia) {
        assertReviewMediaAllUpdatablePropertiesEquals(expectedReviewMedia, getPersistedReviewMedia(expectedReviewMedia));
    }
}
