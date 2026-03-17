package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.TourItineraryDayAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourItineraryDay;
import com.java.gindevp.repository.TourItineraryDayRepository;
import com.java.gindevp.service.TourItineraryDayService;
import com.java.gindevp.service.dto.TourItineraryDayDTO;
import com.java.gindevp.service.mapper.TourItineraryDayMapper;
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
 * Integration tests for the {@link TourItineraryDayResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TourItineraryDayResourceIT {

    private static final Integer DEFAULT_DAY_NUMBER = 1;
    private static final Integer UPDATED_DAY_NUMBER = 2;

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final String DEFAULT_MEALS = "AAAAAAAAAA";
    private static final String UPDATED_MEALS = "BBBBBBBBBB";

    private static final String DEFAULT_ACCOMMODATION = "AAAAAAAAAA";
    private static final String UPDATED_ACCOMMODATION = "BBBBBBBBBB";

    private static final byte[] DEFAULT_IMAGE = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_IMAGE = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_IMAGE_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_IMAGE_CONTENT_TYPE = "image/png";

    private static final String ENTITY_API_URL = "/api/tour-itinerary-days";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TourItineraryDayRepository tourItineraryDayRepository;

    @Mock
    private TourItineraryDayRepository tourItineraryDayRepositoryMock;

    @Autowired
    private TourItineraryDayMapper tourItineraryDayMapper;

    @Mock
    private TourItineraryDayService tourItineraryDayServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTourItineraryDayMockMvc;

    private TourItineraryDay tourItineraryDay;

    private TourItineraryDay insertedTourItineraryDay;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourItineraryDay createEntity(EntityManager em) {
        TourItineraryDay tourItineraryDay = new TourItineraryDay()
            .dayNumber(DEFAULT_DAY_NUMBER)
            .title(DEFAULT_TITLE)
            .description(DEFAULT_DESCRIPTION)
            .meals(DEFAULT_MEALS)
            .accommodation(DEFAULT_ACCOMMODATION)
            .image(DEFAULT_IMAGE)
            .imageContentType(DEFAULT_IMAGE_CONTENT_TYPE);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        tourItineraryDay.setTour(tour);
        return tourItineraryDay;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourItineraryDay createUpdatedEntity(EntityManager em) {
        TourItineraryDay updatedTourItineraryDay = new TourItineraryDay()
            .dayNumber(UPDATED_DAY_NUMBER)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .meals(UPDATED_MEALS)
            .accommodation(UPDATED_ACCOMMODATION)
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createUpdatedEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        updatedTourItineraryDay.setTour(tour);
        return updatedTourItineraryDay;
    }

    @BeforeEach
    public void initTest() {
        tourItineraryDay = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedTourItineraryDay != null) {
            tourItineraryDayRepository.delete(insertedTourItineraryDay);
            insertedTourItineraryDay = null;
        }
    }

    @Test
    @Transactional
    void createTourItineraryDay() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TourItineraryDay
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);
        var returnedTourItineraryDayDTO = om.readValue(
            restTourItineraryDayMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourItineraryDayDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TourItineraryDayDTO.class
        );

        // Validate the TourItineraryDay in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTourItineraryDay = tourItineraryDayMapper.toEntity(returnedTourItineraryDayDTO);
        assertTourItineraryDayUpdatableFieldsEquals(returnedTourItineraryDay, getPersistedTourItineraryDay(returnedTourItineraryDay));

        insertedTourItineraryDay = returnedTourItineraryDay;
    }

    @Test
    @Transactional
    void createTourItineraryDayWithExistingId() throws Exception {
        // Create the TourItineraryDay with an existing ID
        tourItineraryDay.setId(1L);
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTourItineraryDayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourItineraryDayDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDayNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourItineraryDay.setDayNumber(null);

        // Create the TourItineraryDay, which fails.
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        restTourItineraryDayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourItineraryDayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourItineraryDay.setTitle(null);

        // Create the TourItineraryDay, which fails.
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        restTourItineraryDayMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourItineraryDayDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTourItineraryDays() throws Exception {
        // Initialize the database
        insertedTourItineraryDay = tourItineraryDayRepository.saveAndFlush(tourItineraryDay);

        // Get all the tourItineraryDayList
        restTourItineraryDayMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tourItineraryDay.getId().intValue())))
            .andExpect(jsonPath("$.[*].dayNumber").value(hasItem(DEFAULT_DAY_NUMBER)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].meals").value(hasItem(DEFAULT_MEALS)))
            .andExpect(jsonPath("$.[*].accommodation").value(hasItem(DEFAULT_ACCOMMODATION)))
            .andExpect(jsonPath("$.[*].imageContentType").value(hasItem(DEFAULT_IMAGE_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].image").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_IMAGE))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourItineraryDaysWithEagerRelationshipsIsEnabled() throws Exception {
        when(tourItineraryDayServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourItineraryDayMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tourItineraryDayServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourItineraryDaysWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tourItineraryDayServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourItineraryDayMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tourItineraryDayRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTourItineraryDay() throws Exception {
        // Initialize the database
        insertedTourItineraryDay = tourItineraryDayRepository.saveAndFlush(tourItineraryDay);

        // Get the tourItineraryDay
        restTourItineraryDayMockMvc
            .perform(get(ENTITY_API_URL_ID, tourItineraryDay.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tourItineraryDay.getId().intValue()))
            .andExpect(jsonPath("$.dayNumber").value(DEFAULT_DAY_NUMBER))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.meals").value(DEFAULT_MEALS))
            .andExpect(jsonPath("$.accommodation").value(DEFAULT_ACCOMMODATION))
            .andExpect(jsonPath("$.imageContentType").value(DEFAULT_IMAGE_CONTENT_TYPE))
            .andExpect(jsonPath("$.image").value(Base64.getEncoder().encodeToString(DEFAULT_IMAGE)));
    }

    @Test
    @Transactional
    void getNonExistingTourItineraryDay() throws Exception {
        // Get the tourItineraryDay
        restTourItineraryDayMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTourItineraryDay() throws Exception {
        // Initialize the database
        insertedTourItineraryDay = tourItineraryDayRepository.saveAndFlush(tourItineraryDay);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourItineraryDay
        TourItineraryDay updatedTourItineraryDay = tourItineraryDayRepository.findById(tourItineraryDay.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTourItineraryDay are not directly saved in db
        em.detach(updatedTourItineraryDay);
        updatedTourItineraryDay
            .dayNumber(UPDATED_DAY_NUMBER)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .meals(UPDATED_MEALS)
            .accommodation(UPDATED_ACCOMMODATION)
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE);
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(updatedTourItineraryDay);

        restTourItineraryDayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourItineraryDayDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourItineraryDayDTO))
            )
            .andExpect(status().isOk());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTourItineraryDayToMatchAllProperties(updatedTourItineraryDay);
    }

    @Test
    @Transactional
    void putNonExistingTourItineraryDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourItineraryDay.setId(longCount.incrementAndGet());

        // Create the TourItineraryDay
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourItineraryDayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourItineraryDayDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourItineraryDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTourItineraryDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourItineraryDay.setId(longCount.incrementAndGet());

        // Create the TourItineraryDay
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourItineraryDayMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourItineraryDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTourItineraryDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourItineraryDay.setId(longCount.incrementAndGet());

        // Create the TourItineraryDay
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourItineraryDayMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourItineraryDayDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTourItineraryDayWithPatch() throws Exception {
        // Initialize the database
        insertedTourItineraryDay = tourItineraryDayRepository.saveAndFlush(tourItineraryDay);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourItineraryDay using partial update
        TourItineraryDay partialUpdatedTourItineraryDay = new TourItineraryDay();
        partialUpdatedTourItineraryDay.setId(tourItineraryDay.getId());

        partialUpdatedTourItineraryDay
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .accommodation(UPDATED_ACCOMMODATION)
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE);

        restTourItineraryDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourItineraryDay.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourItineraryDay))
            )
            .andExpect(status().isOk());

        // Validate the TourItineraryDay in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourItineraryDayUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTourItineraryDay, tourItineraryDay),
            getPersistedTourItineraryDay(tourItineraryDay)
        );
    }

    @Test
    @Transactional
    void fullUpdateTourItineraryDayWithPatch() throws Exception {
        // Initialize the database
        insertedTourItineraryDay = tourItineraryDayRepository.saveAndFlush(tourItineraryDay);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourItineraryDay using partial update
        TourItineraryDay partialUpdatedTourItineraryDay = new TourItineraryDay();
        partialUpdatedTourItineraryDay.setId(tourItineraryDay.getId());

        partialUpdatedTourItineraryDay
            .dayNumber(UPDATED_DAY_NUMBER)
            .title(UPDATED_TITLE)
            .description(UPDATED_DESCRIPTION)
            .meals(UPDATED_MEALS)
            .accommodation(UPDATED_ACCOMMODATION)
            .image(UPDATED_IMAGE)
            .imageContentType(UPDATED_IMAGE_CONTENT_TYPE);

        restTourItineraryDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourItineraryDay.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourItineraryDay))
            )
            .andExpect(status().isOk());

        // Validate the TourItineraryDay in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourItineraryDayUpdatableFieldsEquals(
            partialUpdatedTourItineraryDay,
            getPersistedTourItineraryDay(partialUpdatedTourItineraryDay)
        );
    }

    @Test
    @Transactional
    void patchNonExistingTourItineraryDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourItineraryDay.setId(longCount.incrementAndGet());

        // Create the TourItineraryDay
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourItineraryDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tourItineraryDayDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourItineraryDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTourItineraryDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourItineraryDay.setId(longCount.incrementAndGet());

        // Create the TourItineraryDay
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourItineraryDayMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourItineraryDayDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTourItineraryDay() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourItineraryDay.setId(longCount.incrementAndGet());

        // Create the TourItineraryDay
        TourItineraryDayDTO tourItineraryDayDTO = tourItineraryDayMapper.toDto(tourItineraryDay);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourItineraryDayMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tourItineraryDayDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourItineraryDay in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTourItineraryDay() throws Exception {
        // Initialize the database
        insertedTourItineraryDay = tourItineraryDayRepository.saveAndFlush(tourItineraryDay);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tourItineraryDay
        restTourItineraryDayMockMvc
            .perform(delete(ENTITY_API_URL_ID, tourItineraryDay.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tourItineraryDayRepository.count();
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

    protected TourItineraryDay getPersistedTourItineraryDay(TourItineraryDay tourItineraryDay) {
        return tourItineraryDayRepository.findById(tourItineraryDay.getId()).orElseThrow();
    }

    protected void assertPersistedTourItineraryDayToMatchAllProperties(TourItineraryDay expectedTourItineraryDay) {
        assertTourItineraryDayAllPropertiesEquals(expectedTourItineraryDay, getPersistedTourItineraryDay(expectedTourItineraryDay));
    }

    protected void assertPersistedTourItineraryDayToMatchUpdatableProperties(TourItineraryDay expectedTourItineraryDay) {
        assertTourItineraryDayAllUpdatablePropertiesEquals(
            expectedTourItineraryDay,
            getPersistedTourItineraryDay(expectedTourItineraryDay)
        );
    }
}
