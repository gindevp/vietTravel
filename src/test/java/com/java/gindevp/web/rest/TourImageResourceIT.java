package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.TourImageAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourImage;
import com.java.gindevp.repository.TourImageRepository;
import com.java.gindevp.service.TourImageService;
import com.java.gindevp.service.dto.TourImageDTO;
import com.java.gindevp.service.mapper.TourImageMapper;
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
 * Integration tests for the {@link TourImageResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TourImageResourceIT {

    private static final byte[] DEFAULT_IMAGE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_IMAGE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_IMAGE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_IMAGE_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_CAPTION = "AAAAAAAAAA";
    private static final String UPDATED_CAPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_SORT_ORDER = 0;
    private static final Integer UPDATED_SORT_ORDER = 1;

    private static final String ENTITY_API_URL = "/api/tour-images";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TourImageRepository tourImageRepository;

    @Mock
    private TourImageRepository tourImageRepositoryMock;

    @Autowired
    private TourImageMapper tourImageMapper;

    @Mock
    private TourImageService tourImageServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTourImageMockMvc;

    private TourImage tourImage;

    private TourImage insertedTourImage;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourImage createEntity(EntityManager em) {
        TourImage tourImage = new TourImage()
            .image(DEFAULT_IMAGE)
            .imageContentType(DEFAULT_IMAGE_CONTENT_TYPE)
            .caption(DEFAULT_CAPTION)
            .sortOrder(DEFAULT_SORT_ORDER);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        tourImage.setTour(tour);
        return tourImage;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourImage createUpdatedEntity(EntityManager em) {
        TourImage updatedTourImage = new TourImage()
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createUpdatedEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        updatedTourImage.setTour(tour);
        return updatedTourImage;
    }

    @BeforeEach
    public void initTest() {
        tourImage = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedTourImage != null) {
            tourImageRepository.delete(insertedTourImage);
            insertedTourImage = null;
        }
    }

    @Test
    @Transactional
    void createTourImage() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TourImage
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);
        var returnedTourImageDTO = om.readValue(
            restTourImageMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourImageDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TourImageDTO.class
        );

        // Validate the TourImage in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTourImage = tourImageMapper.toEntity(returnedTourImageDTO);
        assertTourImageUpdatableFieldsEquals(returnedTourImage, getPersistedTourImage(returnedTourImage));

        insertedTourImage = returnedTourImage;
    }

    @Test
    @Transactional
    void createTourImageWithExistingId() throws Exception {
        // Create the TourImage with an existing ID
        tourImage.setId(1L);
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTourImageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourImageDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSortOrderIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourImage.setSortOrder(null);

        // Create the TourImage, which fails.
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        restTourImageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourImageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTourImages() throws Exception {
        // Initialize the database
        insertedTourImage = tourImageRepository.saveAndFlush(tourImage);

        // Get all the tourImageList
        restTourImageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tourImage.getId().intValue())))
            .andExpect(jsonPath("$.[*].imageContentType").value(hasItem(DEFAULT_IMAGE_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].image").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_IMAGE))))
            .andExpect(jsonPath("$.[*].caption").value(hasItem(DEFAULT_CAPTION)))
            .andExpect(jsonPath("$.[*].sortOrder").value(hasItem(DEFAULT_SORT_ORDER)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourImagesWithEagerRelationshipsIsEnabled() throws Exception {
        when(tourImageServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourImageMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tourImageServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourImagesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tourImageServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourImageMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tourImageRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTourImage() throws Exception {
        // Initialize the database
        insertedTourImage = tourImageRepository.saveAndFlush(tourImage);

        // Get the tourImage
        restTourImageMockMvc
            .perform(get(ENTITY_API_URL_ID, tourImage.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tourImage.getId().intValue()))
            .andExpect(jsonPath("$.imageContentType").value(DEFAULT_IMAGE_CONTENT_TYPE))
            .andExpect(jsonPath("$.image").value(Base64.getEncoder().encodeToString(DEFAULT_IMAGE)))
            .andExpect(jsonPath("$.caption").value(DEFAULT_CAPTION))
            .andExpect(jsonPath("$.sortOrder").value(DEFAULT_SORT_ORDER));
    }

    @Test
    @Transactional
    void getNonExistingTourImage() throws Exception {
        // Get the tourImage
        restTourImageMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTourImage() throws Exception {
        // Initialize the database
        insertedTourImage = tourImageRepository.saveAndFlush(tourImage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourImage
        TourImage updatedTourImage = tourImageRepository.findById(tourImage.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTourImage are not directly saved in db
        em.detach(updatedTourImage);
        updatedTourImage
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);
        TourImageDTO tourImageDTO = tourImageMapper.toDto(updatedTourImage);

        restTourImageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourImageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourImageDTO))
            )
            .andExpect(status().isOk());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTourImageToMatchAllProperties(updatedTourImage);
    }

    @Test
    @Transactional
    void putNonExistingTourImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourImage.setId(longCount.incrementAndGet());

        // Create the TourImage
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourImageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourImageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTourImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourImage.setId(longCount.incrementAndGet());

        // Create the TourImage
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourImageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTourImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourImage.setId(longCount.incrementAndGet());

        // Create the TourImage
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourImageMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourImageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTourImageWithPatch() throws Exception {
        // Initialize the database
        insertedTourImage = tourImageRepository.saveAndFlush(tourImage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourImage using partial update
        TourImage partialUpdatedTourImage = new TourImage();
        partialUpdatedTourImage.setId(tourImage.getId());

        partialUpdatedTourImage.caption(UPDATED_CAPTION);

        restTourImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourImage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourImage))
            )
            .andExpect(status().isOk());

        // Validate the TourImage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourImageUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTourImage, tourImage),
            getPersistedTourImage(tourImage)
        );
    }

    @Test
    @Transactional
    void fullUpdateTourImageWithPatch() throws Exception {
        // Initialize the database
        insertedTourImage = tourImageRepository.saveAndFlush(tourImage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourImage using partial update
        TourImage partialUpdatedTourImage = new TourImage();
        partialUpdatedTourImage.setId(tourImage.getId());

        partialUpdatedTourImage
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);

        restTourImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourImage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourImage))
            )
            .andExpect(status().isOk());

        // Validate the TourImage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourImageUpdatableFieldsEquals(partialUpdatedTourImage, getPersistedTourImage(partialUpdatedTourImage));
    }

    @Test
    @Transactional
    void patchNonExistingTourImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourImage.setId(longCount.incrementAndGet());

        // Create the TourImage
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tourImageDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTourImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourImage.setId(longCount.incrementAndGet());

        // Create the TourImage
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTourImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourImage.setId(longCount.incrementAndGet());

        // Create the TourImage
        TourImageDTO tourImageDTO = tourImageMapper.toDto(tourImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourImageMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tourImageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTourImage() throws Exception {
        // Initialize the database
        insertedTourImage = tourImageRepository.saveAndFlush(tourImage);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tourImage
        restTourImageMockMvc
            .perform(delete(ENTITY_API_URL_ID, tourImage.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tourImageRepository.count();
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

    protected TourImage getPersistedTourImage(TourImage tourImage) {
        return tourImageRepository.findById(tourImage.getId()).orElseThrow();
    }

    protected void assertPersistedTourImageToMatchAllProperties(TourImage expectedTourImage) {
        assertTourImageAllPropertiesEquals(expectedTourImage, getPersistedTourImage(expectedTourImage));
    }

    protected void assertPersistedTourImageToMatchUpdatableProperties(TourImage expectedTourImage) {
        assertTourImageAllUpdatablePropertiesEquals(expectedTourImage, getPersistedTourImage(expectedTourImage));
    }
}
