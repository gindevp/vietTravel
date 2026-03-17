package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.HotelImageAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Hotel;
import com.java.gindevp.domain.HotelImage;
import com.java.gindevp.repository.HotelImageRepository;
import com.java.gindevp.service.HotelImageService;
import com.java.gindevp.service.dto.HotelImageDTO;
import com.java.gindevp.service.mapper.HotelImageMapper;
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
 * Integration tests for the {@link HotelImageResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class HotelImageResourceIT {

    private static final byte[] DEFAULT_IMAGE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_IMAGE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_IMAGE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_IMAGE_CONTENT_TYPE = "image/png";

    private static final String DEFAULT_CAPTION = "AAAAAAAAAA";
    private static final String UPDATED_CAPTION = "BBBBBBBBBB";

    private static final Integer DEFAULT_SORT_ORDER = 0;
    private static final Integer UPDATED_SORT_ORDER = 1;

    private static final String ENTITY_API_URL = "/api/hotel-images";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HotelImageRepository hotelImageRepository;

    @Mock
    private HotelImageRepository hotelImageRepositoryMock;

    @Autowired
    private HotelImageMapper hotelImageMapper;

    @Mock
    private HotelImageService hotelImageServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHotelImageMockMvc;

    private HotelImage hotelImage;

    private HotelImage insertedHotelImage;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HotelImage createEntity(EntityManager em) {
        HotelImage hotelImage = new HotelImage()
            .image(DEFAULT_IMAGE)
            .imageContentType(DEFAULT_IMAGE_CONTENT_TYPE)
            .caption(DEFAULT_CAPTION)
            .sortOrder(DEFAULT_SORT_ORDER);
        // Add required entity
        Hotel hotel;
        if (TestUtil.findAll(em, Hotel.class).isEmpty()) {
            hotel = HotelResourceIT.createEntity(em);
            em.persist(hotel);
            em.flush();
        } else {
            hotel = TestUtil.findAll(em, Hotel.class).get(0);
        }
        hotelImage.setHotel(hotel);
        return hotelImage;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HotelImage createUpdatedEntity(EntityManager em) {
        HotelImage updatedHotelImage = new HotelImage()
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);
        // Add required entity
        Hotel hotel;
        if (TestUtil.findAll(em, Hotel.class).isEmpty()) {
            hotel = HotelResourceIT.createUpdatedEntity(em);
            em.persist(hotel);
            em.flush();
        } else {
            hotel = TestUtil.findAll(em, Hotel.class).get(0);
        }
        updatedHotelImage.setHotel(hotel);
        return updatedHotelImage;
    }

    @BeforeEach
    public void initTest() {
        hotelImage = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedHotelImage != null) {
            hotelImageRepository.delete(insertedHotelImage);
            insertedHotelImage = null;
        }
    }

    @Test
    @Transactional
    void createHotelImage() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HotelImage
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);
        var returnedHotelImageDTO = om.readValue(
            restHotelImageMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelImageDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HotelImageDTO.class
        );

        // Validate the HotelImage in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHotelImage = hotelImageMapper.toEntity(returnedHotelImageDTO);
        assertHotelImageUpdatableFieldsEquals(returnedHotelImage, getPersistedHotelImage(returnedHotelImage));

        insertedHotelImage = returnedHotelImage;
    }

    @Test
    @Transactional
    void createHotelImageWithExistingId() throws Exception {
        // Create the HotelImage with an existing ID
        hotelImage.setId(1L);
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHotelImageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelImageDTO)))
            .andExpect(status().isBadRequest());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkSortOrderIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotelImage.setSortOrder(null);

        // Create the HotelImage, which fails.
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        restHotelImageMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelImageDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHotelImages() throws Exception {
        // Initialize the database
        insertedHotelImage = hotelImageRepository.saveAndFlush(hotelImage);

        // Get all the hotelImageList
        restHotelImageMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(hotelImage.getId().intValue())))
            .andExpect(jsonPath("$.[*].imageContentType").value(hasItem(DEFAULT_IMAGE_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].image").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_IMAGE))))
            .andExpect(jsonPath("$.[*].caption").value(hasItem(DEFAULT_CAPTION)))
            .andExpect(jsonPath("$.[*].sortOrder").value(hasItem(DEFAULT_SORT_ORDER)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotelImagesWithEagerRelationshipsIsEnabled() throws Exception {
        when(hotelImageServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotelImageMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(hotelImageServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotelImagesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(hotelImageServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotelImageMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(hotelImageRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHotelImage() throws Exception {
        // Initialize the database
        insertedHotelImage = hotelImageRepository.saveAndFlush(hotelImage);

        // Get the hotelImage
        restHotelImageMockMvc
            .perform(get(ENTITY_API_URL_ID, hotelImage.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(hotelImage.getId().intValue()))
            .andExpect(jsonPath("$.imageContentType").value(DEFAULT_IMAGE_CONTENT_TYPE))
            .andExpect(jsonPath("$.image").value(Base64.getEncoder().encodeToString(DEFAULT_IMAGE)))
            .andExpect(jsonPath("$.caption").value(DEFAULT_CAPTION))
            .andExpect(jsonPath("$.sortOrder").value(DEFAULT_SORT_ORDER));
    }

    @Test
    @Transactional
    void getNonExistingHotelImage() throws Exception {
        // Get the hotelImage
        restHotelImageMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHotelImage() throws Exception {
        // Initialize the database
        insertedHotelImage = hotelImageRepository.saveAndFlush(hotelImage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotelImage
        HotelImage updatedHotelImage = hotelImageRepository.findById(hotelImage.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHotelImage are not directly saved in db
        em.detach(updatedHotelImage);
        updatedHotelImage
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(updatedHotelImage);

        restHotelImageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotelImageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotelImageDTO))
            )
            .andExpect(status().isOk());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHotelImageToMatchAllProperties(updatedHotelImage);
    }

    @Test
    @Transactional
    void putNonExistingHotelImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelImage.setId(longCount.incrementAndGet());

        // Create the HotelImage
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotelImageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotelImageDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotelImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHotelImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelImage.setId(longCount.incrementAndGet());

        // Create the HotelImage
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelImageMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotelImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHotelImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelImage.setId(longCount.incrementAndGet());

        // Create the HotelImage
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelImageMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelImageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHotelImageWithPatch() throws Exception {
        // Initialize the database
        insertedHotelImage = hotelImageRepository.saveAndFlush(hotelImage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotelImage using partial update
        HotelImage partialUpdatedHotelImage = new HotelImage();
        partialUpdatedHotelImage.setId(hotelImage.getId());

        partialUpdatedHotelImage.image(UPDATED_IMAGE).imageContentType(UPDATED_IMAGE_CONTENT_TYPE).sortOrder(UPDATED_SORT_ORDER);

        restHotelImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotelImage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotelImage))
            )
            .andExpect(status().isOk());

        // Validate the HotelImage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotelImageUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHotelImage, hotelImage),
            getPersistedHotelImage(hotelImage)
        );
    }

    @Test
    @Transactional
    void fullUpdateHotelImageWithPatch() throws Exception {
        // Initialize the database
        insertedHotelImage = hotelImageRepository.saveAndFlush(hotelImage);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotelImage using partial update
        HotelImage partialUpdatedHotelImage = new HotelImage();
        partialUpdatedHotelImage.setId(hotelImage.getId());

        partialUpdatedHotelImage
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE)
            .caption(UPDATED_CAPTION)
            .sortOrder(UPDATED_SORT_ORDER);

        restHotelImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotelImage.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotelImage))
            )
            .andExpect(status().isOk());

        // Validate the HotelImage in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotelImageUpdatableFieldsEquals(partialUpdatedHotelImage, getPersistedHotelImage(partialUpdatedHotelImage));
    }

    @Test
    @Transactional
    void patchNonExistingHotelImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelImage.setId(longCount.incrementAndGet());

        // Create the HotelImage
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotelImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, hotelImageDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotelImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHotelImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelImage.setId(longCount.incrementAndGet());

        // Create the HotelImage
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelImageMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotelImageDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHotelImage() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelImage.setId(longCount.incrementAndGet());

        // Create the HotelImage
        HotelImageDTO hotelImageDTO = hotelImageMapper.toDto(hotelImage);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelImageMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(hotelImageDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HotelImage in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHotelImage() throws Exception {
        // Initialize the database
        insertedHotelImage = hotelImageRepository.saveAndFlush(hotelImage);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the hotelImage
        restHotelImageMockMvc
            .perform(delete(ENTITY_API_URL_ID, hotelImage.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return hotelImageRepository.count();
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

    protected HotelImage getPersistedHotelImage(HotelImage hotelImage) {
        return hotelImageRepository.findById(hotelImage.getId()).orElseThrow();
    }

    protected void assertPersistedHotelImageToMatchAllProperties(HotelImage expectedHotelImage) {
        assertHotelImageAllPropertiesEquals(expectedHotelImage, getPersistedHotelImage(expectedHotelImage));
    }

    protected void assertPersistedHotelImageToMatchUpdatableProperties(HotelImage expectedHotelImage) {
        assertHotelImageAllUpdatablePropertiesEquals(expectedHotelImage, getPersistedHotelImage(expectedHotelImage));
    }
}
