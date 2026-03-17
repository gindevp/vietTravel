package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.TourReviewAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourReview;
import com.java.gindevp.domain.User;
import com.java.gindevp.repository.TourReviewRepository;
import com.java.gindevp.repository.UserRepository;
import com.java.gindevp.service.TourReviewService;
import com.java.gindevp.service.dto.TourReviewDTO;
import com.java.gindevp.service.mapper.TourReviewMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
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
 * Integration tests for the {@link TourReviewResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TourReviewResourceIT {

    private static final Integer DEFAULT_RATING = 1;
    private static final Integer UPDATED_RATING = 2;
    private static final Integer SMALLER_RATING = 1 - 1;

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final String DEFAULT_CONTENT = "AAAAAAAAAA";
    private static final String UPDATED_CONTENT = "BBBBBBBBBB";

    private static final String DEFAULT_REPLY_CONTENT = "AAAAAAAAAA";
    private static final String UPDATED_REPLY_CONTENT = "BBBBBBBBBB";

    private static final Instant DEFAULT_REVIEWED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_REVIEWED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_REPLIED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_REPLIED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/tour-reviews";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TourReviewRepository tourReviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TourReviewRepository tourReviewRepositoryMock;

    @Autowired
    private TourReviewMapper tourReviewMapper;

    @Mock
    private TourReviewService tourReviewServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTourReviewMockMvc;

    private TourReview tourReview;

    private TourReview insertedTourReview;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourReview createEntity(EntityManager em) {
        TourReview tourReview = new TourReview()
            .rating(DEFAULT_RATING)
            .title(DEFAULT_TITLE)
            .content(DEFAULT_CONTENT)
            .replyContent(DEFAULT_REPLY_CONTENT)
            .reviewedAt(DEFAULT_REVIEWED_AT)
            .repliedAt(DEFAULT_REPLIED_AT);
        // Add required entity
        Booking booking;
        if (TestUtil.findAll(em, Booking.class).isEmpty()) {
            booking = BookingResourceIT.createEntity(em);
            em.persist(booking);
            em.flush();
        } else {
            booking = TestUtil.findAll(em, Booking.class).get(0);
        }
        tourReview.setBooking(booking);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        tourReview.setTour(tour);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        tourReview.setReviewer(user);
        return tourReview;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourReview createUpdatedEntity(EntityManager em) {
        TourReview updatedTourReview = new TourReview()
            .rating(UPDATED_RATING)
            .title(UPDATED_TITLE)
            .content(UPDATED_CONTENT)
            .replyContent(UPDATED_REPLY_CONTENT)
            .reviewedAt(UPDATED_REVIEWED_AT)
            .repliedAt(UPDATED_REPLIED_AT);
        // Add required entity
        Booking booking;
        if (TestUtil.findAll(em, Booking.class).isEmpty()) {
            booking = BookingResourceIT.createUpdatedEntity(em);
            em.persist(booking);
            em.flush();
        } else {
            booking = TestUtil.findAll(em, Booking.class).get(0);
        }
        updatedTourReview.setBooking(booking);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createUpdatedEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        updatedTourReview.setTour(tour);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        updatedTourReview.setReviewer(user);
        return updatedTourReview;
    }

    @BeforeEach
    public void initTest() {
        tourReview = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedTourReview != null) {
            tourReviewRepository.delete(insertedTourReview);
            insertedTourReview = null;
        }
    }

    @Test
    @Transactional
    void createTourReview() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TourReview
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);
        var returnedTourReviewDTO = om.readValue(
            restTourReviewMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourReviewDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TourReviewDTO.class
        );

        // Validate the TourReview in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTourReview = tourReviewMapper.toEntity(returnedTourReviewDTO);
        assertTourReviewUpdatableFieldsEquals(returnedTourReview, getPersistedTourReview(returnedTourReview));

        insertedTourReview = returnedTourReview;
    }

    @Test
    @Transactional
    void createTourReviewWithExistingId() throws Exception {
        // Create the TourReview with an existing ID
        tourReview.setId(1L);
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTourReviewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourReviewDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRatingIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourReview.setRating(null);

        // Create the TourReview, which fails.
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        restTourReviewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourReviewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReviewedAtIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourReview.setReviewedAt(null);

        // Create the TourReview, which fails.
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        restTourReviewMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourReviewDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTourReviews() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList
        restTourReviewMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tourReview.getId().intValue())))
            .andExpect(jsonPath("$.[*].rating").value(hasItem(DEFAULT_RATING)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].content").value(hasItem(DEFAULT_CONTENT)))
            .andExpect(jsonPath("$.[*].replyContent").value(hasItem(DEFAULT_REPLY_CONTENT)))
            .andExpect(jsonPath("$.[*].reviewedAt").value(hasItem(DEFAULT_REVIEWED_AT.toString())))
            .andExpect(jsonPath("$.[*].repliedAt").value(hasItem(DEFAULT_REPLIED_AT.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourReviewsWithEagerRelationshipsIsEnabled() throws Exception {
        when(tourReviewServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourReviewMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tourReviewServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourReviewsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tourReviewServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourReviewMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tourReviewRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTourReview() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get the tourReview
        restTourReviewMockMvc
            .perform(get(ENTITY_API_URL_ID, tourReview.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tourReview.getId().intValue()))
            .andExpect(jsonPath("$.rating").value(DEFAULT_RATING))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.content").value(DEFAULT_CONTENT))
            .andExpect(jsonPath("$.replyContent").value(DEFAULT_REPLY_CONTENT))
            .andExpect(jsonPath("$.reviewedAt").value(DEFAULT_REVIEWED_AT.toString()))
            .andExpect(jsonPath("$.repliedAt").value(DEFAULT_REPLIED_AT.toString()));
    }

    @Test
    @Transactional
    void getTourReviewsByIdFiltering() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        Long id = tourReview.getId();

        defaultTourReviewFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTourReviewFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTourReviewFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTourReviewsByRatingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where rating equals to
        defaultTourReviewFiltering("rating.equals=" + DEFAULT_RATING, "rating.equals=" + UPDATED_RATING);
    }

    @Test
    @Transactional
    void getAllTourReviewsByRatingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where rating in
        defaultTourReviewFiltering("rating.in=" + DEFAULT_RATING + "," + UPDATED_RATING, "rating.in=" + UPDATED_RATING);
    }

    @Test
    @Transactional
    void getAllTourReviewsByRatingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where rating is not null
        defaultTourReviewFiltering("rating.specified=true", "rating.specified=false");
    }

    @Test
    @Transactional
    void getAllTourReviewsByRatingIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where rating is greater than or equal to
        defaultTourReviewFiltering("rating.greaterThanOrEqual=" + DEFAULT_RATING, "rating.greaterThanOrEqual=" + (DEFAULT_RATING + 1));
    }

    @Test
    @Transactional
    void getAllTourReviewsByRatingIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where rating is less than or equal to
        defaultTourReviewFiltering("rating.lessThanOrEqual=" + DEFAULT_RATING, "rating.lessThanOrEqual=" + SMALLER_RATING);
    }

    @Test
    @Transactional
    void getAllTourReviewsByRatingIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where rating is less than
        defaultTourReviewFiltering("rating.lessThan=" + (DEFAULT_RATING + 1), "rating.lessThan=" + DEFAULT_RATING);
    }

    @Test
    @Transactional
    void getAllTourReviewsByRatingIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where rating is greater than
        defaultTourReviewFiltering("rating.greaterThan=" + SMALLER_RATING, "rating.greaterThan=" + DEFAULT_RATING);
    }

    @Test
    @Transactional
    void getAllTourReviewsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where title equals to
        defaultTourReviewFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllTourReviewsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where title in
        defaultTourReviewFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllTourReviewsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where title is not null
        defaultTourReviewFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllTourReviewsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where title contains
        defaultTourReviewFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllTourReviewsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where title does not contain
        defaultTourReviewFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllTourReviewsByReviewedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where reviewedAt equals to
        defaultTourReviewFiltering("reviewedAt.equals=" + DEFAULT_REVIEWED_AT, "reviewedAt.equals=" + UPDATED_REVIEWED_AT);
    }

    @Test
    @Transactional
    void getAllTourReviewsByReviewedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where reviewedAt in
        defaultTourReviewFiltering(
            "reviewedAt.in=" + DEFAULT_REVIEWED_AT + "," + UPDATED_REVIEWED_AT,
            "reviewedAt.in=" + UPDATED_REVIEWED_AT
        );
    }

    @Test
    @Transactional
    void getAllTourReviewsByReviewedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where reviewedAt is not null
        defaultTourReviewFiltering("reviewedAt.specified=true", "reviewedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllTourReviewsByRepliedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where repliedAt equals to
        defaultTourReviewFiltering("repliedAt.equals=" + DEFAULT_REPLIED_AT, "repliedAt.equals=" + UPDATED_REPLIED_AT);
    }

    @Test
    @Transactional
    void getAllTourReviewsByRepliedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where repliedAt in
        defaultTourReviewFiltering("repliedAt.in=" + DEFAULT_REPLIED_AT + "," + UPDATED_REPLIED_AT, "repliedAt.in=" + UPDATED_REPLIED_AT);
    }

    @Test
    @Transactional
    void getAllTourReviewsByRepliedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        // Get all the tourReviewList where repliedAt is not null
        defaultTourReviewFiltering("repliedAt.specified=true", "repliedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllTourReviewsByBookingIsEqualToSomething() throws Exception {
        // Get already existing entity
        Booking booking = tourReview.getBooking();
        tourReviewRepository.saveAndFlush(tourReview);
        Long bookingId = booking.getId();
        // Get all the tourReviewList where booking equals to bookingId
        defaultTourReviewShouldBeFound("bookingId.equals=" + bookingId);

        // Get all the tourReviewList where booking equals to (bookingId + 1)
        defaultTourReviewShouldNotBeFound("bookingId.equals=" + (bookingId + 1));
    }

    @Test
    @Transactional
    void getAllTourReviewsByTourIsEqualToSomething() throws Exception {
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tourReviewRepository.saveAndFlush(tourReview);
            tour = TourResourceIT.createEntity(em);
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        em.persist(tour);
        em.flush();
        tourReview.setTour(tour);
        tourReviewRepository.saveAndFlush(tourReview);
        Long tourId = tour.getId();
        // Get all the tourReviewList where tour equals to tourId
        defaultTourReviewShouldBeFound("tourId.equals=" + tourId);

        // Get all the tourReviewList where tour equals to (tourId + 1)
        defaultTourReviewShouldNotBeFound("tourId.equals=" + (tourId + 1));
    }

    @Test
    @Transactional
    void getAllTourReviewsByReviewerIsEqualToSomething() throws Exception {
        User reviewer;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            tourReviewRepository.saveAndFlush(tourReview);
            reviewer = UserResourceIT.createEntity();
        } else {
            reviewer = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(reviewer);
        em.flush();
        tourReview.setReviewer(reviewer);
        tourReviewRepository.saveAndFlush(tourReview);
        Long reviewerId = reviewer.getId();
        // Get all the tourReviewList where reviewer equals to reviewerId
        defaultTourReviewShouldBeFound("reviewerId.equals=" + reviewerId);

        // Get all the tourReviewList where reviewer equals to (reviewerId + 1)
        defaultTourReviewShouldNotBeFound("reviewerId.equals=" + (reviewerId + 1));
    }

    private void defaultTourReviewFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTourReviewShouldBeFound(shouldBeFound);
        defaultTourReviewShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTourReviewShouldBeFound(String filter) throws Exception {
        restTourReviewMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tourReview.getId().intValue())))
            .andExpect(jsonPath("$.[*].rating").value(hasItem(DEFAULT_RATING)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].content").value(hasItem(DEFAULT_CONTENT)))
            .andExpect(jsonPath("$.[*].replyContent").value(hasItem(DEFAULT_REPLY_CONTENT)))
            .andExpect(jsonPath("$.[*].reviewedAt").value(hasItem(DEFAULT_REVIEWED_AT.toString())))
            .andExpect(jsonPath("$.[*].repliedAt").value(hasItem(DEFAULT_REPLIED_AT.toString())));

        // Check, that the count call also returns 1
        restTourReviewMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTourReviewShouldNotBeFound(String filter) throws Exception {
        restTourReviewMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTourReviewMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTourReview() throws Exception {
        // Get the tourReview
        restTourReviewMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTourReview() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourReview
        TourReview updatedTourReview = tourReviewRepository.findById(tourReview.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTourReview are not directly saved in db
        em.detach(updatedTourReview);
        updatedTourReview
            .rating(UPDATED_RATING)
            .title(UPDATED_TITLE)
            .content(UPDATED_CONTENT)
            .replyContent(UPDATED_REPLY_CONTENT)
            .reviewedAt(UPDATED_REVIEWED_AT)
            .repliedAt(UPDATED_REPLIED_AT);
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(updatedTourReview);

        restTourReviewMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourReviewDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourReviewDTO))
            )
            .andExpect(status().isOk());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTourReviewToMatchAllProperties(updatedTourReview);
    }

    @Test
    @Transactional
    void putNonExistingTourReview() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourReview.setId(longCount.incrementAndGet());

        // Create the TourReview
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourReviewMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourReviewDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourReviewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTourReview() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourReview.setId(longCount.incrementAndGet());

        // Create the TourReview
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourReviewMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourReviewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTourReview() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourReview.setId(longCount.incrementAndGet());

        // Create the TourReview
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourReviewMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourReviewDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTourReviewWithPatch() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourReview using partial update
        TourReview partialUpdatedTourReview = new TourReview();
        partialUpdatedTourReview.setId(tourReview.getId());

        partialUpdatedTourReview.title(UPDATED_TITLE).replyContent(UPDATED_REPLY_CONTENT).repliedAt(UPDATED_REPLIED_AT);

        restTourReviewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourReview.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourReview))
            )
            .andExpect(status().isOk());

        // Validate the TourReview in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourReviewUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTourReview, tourReview),
            getPersistedTourReview(tourReview)
        );
    }

    @Test
    @Transactional
    void fullUpdateTourReviewWithPatch() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourReview using partial update
        TourReview partialUpdatedTourReview = new TourReview();
        partialUpdatedTourReview.setId(tourReview.getId());

        partialUpdatedTourReview
            .rating(UPDATED_RATING)
            .title(UPDATED_TITLE)
            .content(UPDATED_CONTENT)
            .replyContent(UPDATED_REPLY_CONTENT)
            .reviewedAt(UPDATED_REVIEWED_AT)
            .repliedAt(UPDATED_REPLIED_AT);

        restTourReviewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourReview.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourReview))
            )
            .andExpect(status().isOk());

        // Validate the TourReview in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourReviewUpdatableFieldsEquals(partialUpdatedTourReview, getPersistedTourReview(partialUpdatedTourReview));
    }

    @Test
    @Transactional
    void patchNonExistingTourReview() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourReview.setId(longCount.incrementAndGet());

        // Create the TourReview
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourReviewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tourReviewDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourReviewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTourReview() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourReview.setId(longCount.incrementAndGet());

        // Create the TourReview
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourReviewMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourReviewDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTourReview() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourReview.setId(longCount.incrementAndGet());

        // Create the TourReview
        TourReviewDTO tourReviewDTO = tourReviewMapper.toDto(tourReview);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourReviewMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tourReviewDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourReview in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTourReview() throws Exception {
        // Initialize the database
        insertedTourReview = tourReviewRepository.saveAndFlush(tourReview);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tourReview
        restTourReviewMockMvc
            .perform(delete(ENTITY_API_URL_ID, tourReview.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tourReviewRepository.count();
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

    protected TourReview getPersistedTourReview(TourReview tourReview) {
        return tourReviewRepository.findById(tourReview.getId()).orElseThrow();
    }

    protected void assertPersistedTourReviewToMatchAllProperties(TourReview expectedTourReview) {
        assertTourReviewAllPropertiesEquals(expectedTourReview, getPersistedTourReview(expectedTourReview));
    }

    protected void assertPersistedTourReviewToMatchUpdatableProperties(TourReview expectedTourReview) {
        assertTourReviewAllUpdatablePropertiesEquals(expectedTourReview, getPersistedTourReview(expectedTourReview));
    }
}
