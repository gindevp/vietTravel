package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.TourAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.java.gindevp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.User;
import com.java.gindevp.domain.enumeration.TourCategory;
import com.java.gindevp.domain.enumeration.TourRegion;
import com.java.gindevp.domain.enumeration.TourStatus;
import com.java.gindevp.domain.enumeration.TravelStyle;
import com.java.gindevp.repository.TourRepository;
import com.java.gindevp.repository.UserRepository;
import com.java.gindevp.service.TourService;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.mapper.TourMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link TourResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TourResourceIT {

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_TOUR_CODE = "AAAAAAAAAA";
    private static final String UPDATED_TOUR_CODE = "BBBBBBBBBB";

    private static final TourRegion DEFAULT_REGION = TourRegion.ASIA;
    private static final TourRegion UPDATED_REGION = TourRegion.AMERICA;

    private static final TourCategory DEFAULT_CATEGORY = TourCategory.TRENDY;
    private static final TourCategory UPDATED_CATEGORY = TourCategory.SIGNATURE;

    private static final TravelStyle DEFAULT_TRAVEL_STYLE = TravelStyle.DISCOVERY;
    private static final TravelStyle UPDATED_TRAVEL_STYLE = TravelStyle.FAMILY;

    private static final Integer DEFAULT_DURATION_DAYS = 1;
    private static final Integer UPDATED_DURATION_DAYS = 2;
    private static final Integer SMALLER_DURATION_DAYS = 1 - 1;

    private static final Integer DEFAULT_DURATION_NIGHTS = 0;
    private static final Integer UPDATED_DURATION_NIGHTS = 1;
    private static final Integer SMALLER_DURATION_NIGHTS = 0 - 1;

    private static final String DEFAULT_DEPARTURE_POINT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTURE_POINT = "BBBBBBBBBB";

    private static final String DEFAULT_DESTINATION = "AAAAAAAAAA";
    private static final String UPDATED_DESTINATION = "BBBBBBBBBB";

    private static final String DEFAULT_OVERVIEW = "AAAAAAAAAA";
    private static final String UPDATED_OVERVIEW = "BBBBBBBBBB";

    private static final String DEFAULT_THINGS_TO_KNOW = "AAAAAAAAAA";
    private static final String UPDATED_THINGS_TO_KNOW = "BBBBBBBBBB";

    private static final String DEFAULT_CANCELLATION_POLICY = "AAAAAAAAAA";
    private static final String UPDATED_CANCELLATION_POLICY = "BBBBBBBBBB";

    private static final String DEFAULT_PAYMENT_POLICY = "AAAAAAAAAA";
    private static final String UPDATED_PAYMENT_POLICY = "BBBBBBBBBB";

    private static final String DEFAULT_REFUND_POLICY = "AAAAAAAAAA";
    private static final String UPDATED_REFUND_POLICY = "BBBBBBBBBB";

    private static final String DEFAULT_TERMS_AND_CONDITIONS = "AAAAAAAAAA";
    private static final String UPDATED_TERMS_AND_CONDITIONS = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_BASE_PRICE_ADULT = new BigDecimal(0);
    private static final BigDecimal UPDATED_BASE_PRICE_ADULT = new BigDecimal(1);
    private static final BigDecimal SMALLER_BASE_PRICE_ADULT = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_BASE_PRICE_CHILD = new BigDecimal(0);
    private static final BigDecimal UPDATED_BASE_PRICE_CHILD = new BigDecimal(1);
    private static final BigDecimal SMALLER_BASE_PRICE_CHILD = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_BASE_PRICE_INFANT = new BigDecimal(0);
    private static final BigDecimal UPDATED_BASE_PRICE_INFANT = new BigDecimal(1);
    private static final BigDecimal SMALLER_BASE_PRICE_INFANT = new BigDecimal(0 - 1);

    private static final Integer DEFAULT_CONTACT_ONLY_ABOVE = 1;
    private static final Integer UPDATED_CONTACT_ONLY_ABOVE = 2;
    private static final Integer SMALLER_CONTACT_ONLY_ABOVE = 1 - 1;

    private static final TourStatus DEFAULT_STATUS = TourStatus.DRAFT;
    private static final TourStatus UPDATED_STATUS = TourStatus.PUBLISHED;

    private static final String ENTITY_API_URL = "/api/tours";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TourRepository tourRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private TourRepository tourRepositoryMock;

    @Autowired
    private TourMapper tourMapper;

    @Mock
    private TourService tourServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTourMockMvc;

    private Tour tour;

    private Tour insertedTour;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tour createEntity(EntityManager em) {
        Tour tour = new Tour()
            .name(DEFAULT_NAME)
            .tourCode(DEFAULT_TOUR_CODE)
            .region(DEFAULT_REGION)
            .category(DEFAULT_CATEGORY)
            .travelStyle(DEFAULT_TRAVEL_STYLE)
            .durationDays(DEFAULT_DURATION_DAYS)
            .durationNights(DEFAULT_DURATION_NIGHTS)
            .departurePoint(DEFAULT_DEPARTURE_POINT)
            .destination(DEFAULT_DESTINATION)
            .overview(DEFAULT_OVERVIEW)
            .thingsToKnow(DEFAULT_THINGS_TO_KNOW)
            .cancellationPolicy(DEFAULT_CANCELLATION_POLICY)
            .paymentPolicy(DEFAULT_PAYMENT_POLICY)
            .refundPolicy(DEFAULT_REFUND_POLICY)
            .termsAndConditions(DEFAULT_TERMS_AND_CONDITIONS)
            .basePriceAdult(DEFAULT_BASE_PRICE_ADULT)
            .basePriceChild(DEFAULT_BASE_PRICE_CHILD)
            .basePriceInfant(DEFAULT_BASE_PRICE_INFANT)
            .contactOnlyAbove(DEFAULT_CONTACT_ONLY_ABOVE)
            .status(DEFAULT_STATUS);
        // Add required entity
        Agency agency;
        if (TestUtil.findAll(em, Agency.class).isEmpty()) {
            agency = AgencyResourceIT.createEntity(em);
            em.persist(agency);
            em.flush();
        } else {
            agency = TestUtil.findAll(em, Agency.class).get(0);
        }
        tour.setAgency(agency);
        return tour;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Tour createUpdatedEntity(EntityManager em) {
        Tour updatedTour = new Tour()
            .name(UPDATED_NAME)
            .tourCode(UPDATED_TOUR_CODE)
            .region(UPDATED_REGION)
            .category(UPDATED_CATEGORY)
            .travelStyle(UPDATED_TRAVEL_STYLE)
            .durationDays(UPDATED_DURATION_DAYS)
            .durationNights(UPDATED_DURATION_NIGHTS)
            .departurePoint(UPDATED_DEPARTURE_POINT)
            .destination(UPDATED_DESTINATION)
            .overview(UPDATED_OVERVIEW)
            .thingsToKnow(UPDATED_THINGS_TO_KNOW)
            .cancellationPolicy(UPDATED_CANCELLATION_POLICY)
            .paymentPolicy(UPDATED_PAYMENT_POLICY)
            .refundPolicy(UPDATED_REFUND_POLICY)
            .termsAndConditions(UPDATED_TERMS_AND_CONDITIONS)
            .basePriceAdult(UPDATED_BASE_PRICE_ADULT)
            .basePriceChild(UPDATED_BASE_PRICE_CHILD)
            .basePriceInfant(UPDATED_BASE_PRICE_INFANT)
            .contactOnlyAbove(UPDATED_CONTACT_ONLY_ABOVE)
            .status(UPDATED_STATUS);
        // Add required entity
        Agency agency;
        if (TestUtil.findAll(em, Agency.class).isEmpty()) {
            agency = AgencyResourceIT.createUpdatedEntity(em);
            em.persist(agency);
            em.flush();
        } else {
            agency = TestUtil.findAll(em, Agency.class).get(0);
        }
        updatedTour.setAgency(agency);
        return updatedTour;
    }

    @BeforeEach
    public void initTest() {
        tour = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedTour != null) {
            tourRepository.delete(insertedTour);
            insertedTour = null;
        }
    }

    @Test
    @Transactional
    void createTour() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Tour
        TourDTO tourDTO = tourMapper.toDto(tour);
        var returnedTourDTO = om.readValue(
            restTourMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TourDTO.class
        );

        // Validate the Tour in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTour = tourMapper.toEntity(returnedTourDTO);
        assertTourUpdatableFieldsEquals(returnedTour, getPersistedTour(returnedTour));

        insertedTour = returnedTour;
    }

    @Test
    @Transactional
    void createTourWithExistingId() throws Exception {
        // Create the Tour with an existing ID
        tour.setId(1L);
        TourDTO tourDTO = tourMapper.toDto(tour);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setName(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTourCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setTourCode(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRegionIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setRegion(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCategoryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setCategory(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTravelStyleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setTravelStyle(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDurationDaysIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setDurationDays(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDurationNightsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setDurationNights(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDeparturePointIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setDeparturePoint(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDestinationIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setDestination(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBasePriceAdultIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setBasePriceAdult(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBasePriceChildIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setBasePriceChild(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkContactOnlyAboveIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setContactOnlyAbove(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tour.setStatus(null);

        // Create the Tour, which fails.
        TourDTO tourDTO = tourMapper.toDto(tour);

        restTourMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTours() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList
        restTourMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tour.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].tourCode").value(hasItem(DEFAULT_TOUR_CODE)))
            .andExpect(jsonPath("$.[*].region").value(hasItem(DEFAULT_REGION.toString())))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].travelStyle").value(hasItem(DEFAULT_TRAVEL_STYLE.toString())))
            .andExpect(jsonPath("$.[*].durationDays").value(hasItem(DEFAULT_DURATION_DAYS)))
            .andExpect(jsonPath("$.[*].durationNights").value(hasItem(DEFAULT_DURATION_NIGHTS)))
            .andExpect(jsonPath("$.[*].departurePoint").value(hasItem(DEFAULT_DEPARTURE_POINT)))
            .andExpect(jsonPath("$.[*].destination").value(hasItem(DEFAULT_DESTINATION)))
            .andExpect(jsonPath("$.[*].overview").value(hasItem(DEFAULT_OVERVIEW)))
            .andExpect(jsonPath("$.[*].thingsToKnow").value(hasItem(DEFAULT_THINGS_TO_KNOW)))
            .andExpect(jsonPath("$.[*].cancellationPolicy").value(hasItem(DEFAULT_CANCELLATION_POLICY)))
            .andExpect(jsonPath("$.[*].paymentPolicy").value(hasItem(DEFAULT_PAYMENT_POLICY)))
            .andExpect(jsonPath("$.[*].refundPolicy").value(hasItem(DEFAULT_REFUND_POLICY)))
            .andExpect(jsonPath("$.[*].termsAndConditions").value(hasItem(DEFAULT_TERMS_AND_CONDITIONS)))
            .andExpect(jsonPath("$.[*].basePriceAdult").value(hasItem(sameNumber(DEFAULT_BASE_PRICE_ADULT))))
            .andExpect(jsonPath("$.[*].basePriceChild").value(hasItem(sameNumber(DEFAULT_BASE_PRICE_CHILD))))
            .andExpect(jsonPath("$.[*].basePriceInfant").value(hasItem(sameNumber(DEFAULT_BASE_PRICE_INFANT))))
            .andExpect(jsonPath("$.[*].contactOnlyAbove").value(hasItem(DEFAULT_CONTACT_ONLY_ABOVE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllToursWithEagerRelationshipsIsEnabled() throws Exception {
        when(tourServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tourServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllToursWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tourServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tourRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTour() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get the tour
        restTourMockMvc
            .perform(get(ENTITY_API_URL_ID, tour.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tour.getId().intValue()))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.tourCode").value(DEFAULT_TOUR_CODE))
            .andExpect(jsonPath("$.region").value(DEFAULT_REGION.toString()))
            .andExpect(jsonPath("$.category").value(DEFAULT_CATEGORY.toString()))
            .andExpect(jsonPath("$.travelStyle").value(DEFAULT_TRAVEL_STYLE.toString()))
            .andExpect(jsonPath("$.durationDays").value(DEFAULT_DURATION_DAYS))
            .andExpect(jsonPath("$.durationNights").value(DEFAULT_DURATION_NIGHTS))
            .andExpect(jsonPath("$.departurePoint").value(DEFAULT_DEPARTURE_POINT))
            .andExpect(jsonPath("$.destination").value(DEFAULT_DESTINATION))
            .andExpect(jsonPath("$.overview").value(DEFAULT_OVERVIEW))
            .andExpect(jsonPath("$.thingsToKnow").value(DEFAULT_THINGS_TO_KNOW))
            .andExpect(jsonPath("$.cancellationPolicy").value(DEFAULT_CANCELLATION_POLICY))
            .andExpect(jsonPath("$.paymentPolicy").value(DEFAULT_PAYMENT_POLICY))
            .andExpect(jsonPath("$.refundPolicy").value(DEFAULT_REFUND_POLICY))
            .andExpect(jsonPath("$.termsAndConditions").value(DEFAULT_TERMS_AND_CONDITIONS))
            .andExpect(jsonPath("$.basePriceAdult").value(sameNumber(DEFAULT_BASE_PRICE_ADULT)))
            .andExpect(jsonPath("$.basePriceChild").value(sameNumber(DEFAULT_BASE_PRICE_CHILD)))
            .andExpect(jsonPath("$.basePriceInfant").value(sameNumber(DEFAULT_BASE_PRICE_INFANT)))
            .andExpect(jsonPath("$.contactOnlyAbove").value(DEFAULT_CONTACT_ONLY_ABOVE))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()));
    }

    @Test
    @Transactional
    void getToursByIdFiltering() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        Long id = tour.getId();

        defaultTourFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTourFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTourFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllToursByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where name equals to
        defaultTourFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllToursByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where name in
        defaultTourFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllToursByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where name is not null
        defaultTourFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where name contains
        defaultTourFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllToursByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where name does not contain
        defaultTourFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllToursByTourCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where tourCode equals to
        defaultTourFiltering("tourCode.equals=" + DEFAULT_TOUR_CODE, "tourCode.equals=" + UPDATED_TOUR_CODE);
    }

    @Test
    @Transactional
    void getAllToursByTourCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where tourCode in
        defaultTourFiltering("tourCode.in=" + DEFAULT_TOUR_CODE + "," + UPDATED_TOUR_CODE, "tourCode.in=" + UPDATED_TOUR_CODE);
    }

    @Test
    @Transactional
    void getAllToursByTourCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where tourCode is not null
        defaultTourFiltering("tourCode.specified=true", "tourCode.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByTourCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where tourCode contains
        defaultTourFiltering("tourCode.contains=" + DEFAULT_TOUR_CODE, "tourCode.contains=" + UPDATED_TOUR_CODE);
    }

    @Test
    @Transactional
    void getAllToursByTourCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where tourCode does not contain
        defaultTourFiltering("tourCode.doesNotContain=" + UPDATED_TOUR_CODE, "tourCode.doesNotContain=" + DEFAULT_TOUR_CODE);
    }

    @Test
    @Transactional
    void getAllToursByRegionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where region equals to
        defaultTourFiltering("region.equals=" + DEFAULT_REGION, "region.equals=" + UPDATED_REGION);
    }

    @Test
    @Transactional
    void getAllToursByRegionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where region in
        defaultTourFiltering("region.in=" + DEFAULT_REGION + "," + UPDATED_REGION, "region.in=" + UPDATED_REGION);
    }

    @Test
    @Transactional
    void getAllToursByRegionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where region is not null
        defaultTourFiltering("region.specified=true", "region.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where category equals to
        defaultTourFiltering("category.equals=" + DEFAULT_CATEGORY, "category.equals=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllToursByCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where category in
        defaultTourFiltering("category.in=" + DEFAULT_CATEGORY + "," + UPDATED_CATEGORY, "category.in=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllToursByCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where category is not null
        defaultTourFiltering("category.specified=true", "category.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByTravelStyleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where travelStyle equals to
        defaultTourFiltering("travelStyle.equals=" + DEFAULT_TRAVEL_STYLE, "travelStyle.equals=" + UPDATED_TRAVEL_STYLE);
    }

    @Test
    @Transactional
    void getAllToursByTravelStyleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where travelStyle in
        defaultTourFiltering(
            "travelStyle.in=" + DEFAULT_TRAVEL_STYLE + "," + UPDATED_TRAVEL_STYLE,
            "travelStyle.in=" + UPDATED_TRAVEL_STYLE
        );
    }

    @Test
    @Transactional
    void getAllToursByTravelStyleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where travelStyle is not null
        defaultTourFiltering("travelStyle.specified=true", "travelStyle.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByDurationDaysIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationDays equals to
        defaultTourFiltering("durationDays.equals=" + DEFAULT_DURATION_DAYS, "durationDays.equals=" + UPDATED_DURATION_DAYS);
    }

    @Test
    @Transactional
    void getAllToursByDurationDaysIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationDays in
        defaultTourFiltering(
            "durationDays.in=" + DEFAULT_DURATION_DAYS + "," + UPDATED_DURATION_DAYS,
            "durationDays.in=" + UPDATED_DURATION_DAYS
        );
    }

    @Test
    @Transactional
    void getAllToursByDurationDaysIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationDays is not null
        defaultTourFiltering("durationDays.specified=true", "durationDays.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByDurationDaysIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationDays is greater than or equal to
        defaultTourFiltering(
            "durationDays.greaterThanOrEqual=" + DEFAULT_DURATION_DAYS,
            "durationDays.greaterThanOrEqual=" + UPDATED_DURATION_DAYS
        );
    }

    @Test
    @Transactional
    void getAllToursByDurationDaysIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationDays is less than or equal to
        defaultTourFiltering(
            "durationDays.lessThanOrEqual=" + DEFAULT_DURATION_DAYS,
            "durationDays.lessThanOrEqual=" + SMALLER_DURATION_DAYS
        );
    }

    @Test
    @Transactional
    void getAllToursByDurationDaysIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationDays is less than
        defaultTourFiltering("durationDays.lessThan=" + UPDATED_DURATION_DAYS, "durationDays.lessThan=" + DEFAULT_DURATION_DAYS);
    }

    @Test
    @Transactional
    void getAllToursByDurationDaysIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationDays is greater than
        defaultTourFiltering("durationDays.greaterThan=" + SMALLER_DURATION_DAYS, "durationDays.greaterThan=" + DEFAULT_DURATION_DAYS);
    }

    @Test
    @Transactional
    void getAllToursByDurationNightsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationNights equals to
        defaultTourFiltering("durationNights.equals=" + DEFAULT_DURATION_NIGHTS, "durationNights.equals=" + UPDATED_DURATION_NIGHTS);
    }

    @Test
    @Transactional
    void getAllToursByDurationNightsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationNights in
        defaultTourFiltering(
            "durationNights.in=" + DEFAULT_DURATION_NIGHTS + "," + UPDATED_DURATION_NIGHTS,
            "durationNights.in=" + UPDATED_DURATION_NIGHTS
        );
    }

    @Test
    @Transactional
    void getAllToursByDurationNightsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationNights is not null
        defaultTourFiltering("durationNights.specified=true", "durationNights.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByDurationNightsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationNights is greater than or equal to
        defaultTourFiltering(
            "durationNights.greaterThanOrEqual=" + DEFAULT_DURATION_NIGHTS,
            "durationNights.greaterThanOrEqual=" + UPDATED_DURATION_NIGHTS
        );
    }

    @Test
    @Transactional
    void getAllToursByDurationNightsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationNights is less than or equal to
        defaultTourFiltering(
            "durationNights.lessThanOrEqual=" + DEFAULT_DURATION_NIGHTS,
            "durationNights.lessThanOrEqual=" + SMALLER_DURATION_NIGHTS
        );
    }

    @Test
    @Transactional
    void getAllToursByDurationNightsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationNights is less than
        defaultTourFiltering("durationNights.lessThan=" + UPDATED_DURATION_NIGHTS, "durationNights.lessThan=" + DEFAULT_DURATION_NIGHTS);
    }

    @Test
    @Transactional
    void getAllToursByDurationNightsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where durationNights is greater than
        defaultTourFiltering(
            "durationNights.greaterThan=" + SMALLER_DURATION_NIGHTS,
            "durationNights.greaterThan=" + DEFAULT_DURATION_NIGHTS
        );
    }

    @Test
    @Transactional
    void getAllToursByDeparturePointIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where departurePoint equals to
        defaultTourFiltering("departurePoint.equals=" + DEFAULT_DEPARTURE_POINT, "departurePoint.equals=" + UPDATED_DEPARTURE_POINT);
    }

    @Test
    @Transactional
    void getAllToursByDeparturePointIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where departurePoint in
        defaultTourFiltering(
            "departurePoint.in=" + DEFAULT_DEPARTURE_POINT + "," + UPDATED_DEPARTURE_POINT,
            "departurePoint.in=" + UPDATED_DEPARTURE_POINT
        );
    }

    @Test
    @Transactional
    void getAllToursByDeparturePointIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where departurePoint is not null
        defaultTourFiltering("departurePoint.specified=true", "departurePoint.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByDeparturePointContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where departurePoint contains
        defaultTourFiltering("departurePoint.contains=" + DEFAULT_DEPARTURE_POINT, "departurePoint.contains=" + UPDATED_DEPARTURE_POINT);
    }

    @Test
    @Transactional
    void getAllToursByDeparturePointNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where departurePoint does not contain
        defaultTourFiltering(
            "departurePoint.doesNotContain=" + UPDATED_DEPARTURE_POINT,
            "departurePoint.doesNotContain=" + DEFAULT_DEPARTURE_POINT
        );
    }

    @Test
    @Transactional
    void getAllToursByDestinationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where destination equals to
        defaultTourFiltering("destination.equals=" + DEFAULT_DESTINATION, "destination.equals=" + UPDATED_DESTINATION);
    }

    @Test
    @Transactional
    void getAllToursByDestinationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where destination in
        defaultTourFiltering("destination.in=" + DEFAULT_DESTINATION + "," + UPDATED_DESTINATION, "destination.in=" + UPDATED_DESTINATION);
    }

    @Test
    @Transactional
    void getAllToursByDestinationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where destination is not null
        defaultTourFiltering("destination.specified=true", "destination.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByDestinationContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where destination contains
        defaultTourFiltering("destination.contains=" + DEFAULT_DESTINATION, "destination.contains=" + UPDATED_DESTINATION);
    }

    @Test
    @Transactional
    void getAllToursByDestinationNotContainsSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where destination does not contain
        defaultTourFiltering("destination.doesNotContain=" + UPDATED_DESTINATION, "destination.doesNotContain=" + DEFAULT_DESTINATION);
    }

    @Test
    @Transactional
    void getAllToursByBasePriceAdultIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceAdult equals to
        defaultTourFiltering("basePriceAdult.equals=" + DEFAULT_BASE_PRICE_ADULT, "basePriceAdult.equals=" + UPDATED_BASE_PRICE_ADULT);
    }

    @Test
    @Transactional
    void getAllToursByBasePriceAdultIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceAdult in
        defaultTourFiltering(
            "basePriceAdult.in=" + DEFAULT_BASE_PRICE_ADULT + "," + UPDATED_BASE_PRICE_ADULT,
            "basePriceAdult.in=" + UPDATED_BASE_PRICE_ADULT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceAdultIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceAdult is not null
        defaultTourFiltering("basePriceAdult.specified=true", "basePriceAdult.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByBasePriceAdultIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceAdult is greater than or equal to
        defaultTourFiltering(
            "basePriceAdult.greaterThanOrEqual=" + DEFAULT_BASE_PRICE_ADULT,
            "basePriceAdult.greaterThanOrEqual=" + UPDATED_BASE_PRICE_ADULT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceAdultIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceAdult is less than or equal to
        defaultTourFiltering(
            "basePriceAdult.lessThanOrEqual=" + DEFAULT_BASE_PRICE_ADULT,
            "basePriceAdult.lessThanOrEqual=" + SMALLER_BASE_PRICE_ADULT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceAdultIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceAdult is less than
        defaultTourFiltering("basePriceAdult.lessThan=" + UPDATED_BASE_PRICE_ADULT, "basePriceAdult.lessThan=" + DEFAULT_BASE_PRICE_ADULT);
    }

    @Test
    @Transactional
    void getAllToursByBasePriceAdultIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceAdult is greater than
        defaultTourFiltering(
            "basePriceAdult.greaterThan=" + SMALLER_BASE_PRICE_ADULT,
            "basePriceAdult.greaterThan=" + DEFAULT_BASE_PRICE_ADULT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceChildIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceChild equals to
        defaultTourFiltering("basePriceChild.equals=" + DEFAULT_BASE_PRICE_CHILD, "basePriceChild.equals=" + UPDATED_BASE_PRICE_CHILD);
    }

    @Test
    @Transactional
    void getAllToursByBasePriceChildIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceChild in
        defaultTourFiltering(
            "basePriceChild.in=" + DEFAULT_BASE_PRICE_CHILD + "," + UPDATED_BASE_PRICE_CHILD,
            "basePriceChild.in=" + UPDATED_BASE_PRICE_CHILD
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceChildIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceChild is not null
        defaultTourFiltering("basePriceChild.specified=true", "basePriceChild.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByBasePriceChildIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceChild is greater than or equal to
        defaultTourFiltering(
            "basePriceChild.greaterThanOrEqual=" + DEFAULT_BASE_PRICE_CHILD,
            "basePriceChild.greaterThanOrEqual=" + UPDATED_BASE_PRICE_CHILD
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceChildIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceChild is less than or equal to
        defaultTourFiltering(
            "basePriceChild.lessThanOrEqual=" + DEFAULT_BASE_PRICE_CHILD,
            "basePriceChild.lessThanOrEqual=" + SMALLER_BASE_PRICE_CHILD
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceChildIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceChild is less than
        defaultTourFiltering("basePriceChild.lessThan=" + UPDATED_BASE_PRICE_CHILD, "basePriceChild.lessThan=" + DEFAULT_BASE_PRICE_CHILD);
    }

    @Test
    @Transactional
    void getAllToursByBasePriceChildIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceChild is greater than
        defaultTourFiltering(
            "basePriceChild.greaterThan=" + SMALLER_BASE_PRICE_CHILD,
            "basePriceChild.greaterThan=" + DEFAULT_BASE_PRICE_CHILD
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceInfantIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceInfant equals to
        defaultTourFiltering("basePriceInfant.equals=" + DEFAULT_BASE_PRICE_INFANT, "basePriceInfant.equals=" + UPDATED_BASE_PRICE_INFANT);
    }

    @Test
    @Transactional
    void getAllToursByBasePriceInfantIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceInfant in
        defaultTourFiltering(
            "basePriceInfant.in=" + DEFAULT_BASE_PRICE_INFANT + "," + UPDATED_BASE_PRICE_INFANT,
            "basePriceInfant.in=" + UPDATED_BASE_PRICE_INFANT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceInfantIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceInfant is not null
        defaultTourFiltering("basePriceInfant.specified=true", "basePriceInfant.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByBasePriceInfantIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceInfant is greater than or equal to
        defaultTourFiltering(
            "basePriceInfant.greaterThanOrEqual=" + DEFAULT_BASE_PRICE_INFANT,
            "basePriceInfant.greaterThanOrEqual=" + UPDATED_BASE_PRICE_INFANT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceInfantIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceInfant is less than or equal to
        defaultTourFiltering(
            "basePriceInfant.lessThanOrEqual=" + DEFAULT_BASE_PRICE_INFANT,
            "basePriceInfant.lessThanOrEqual=" + SMALLER_BASE_PRICE_INFANT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceInfantIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceInfant is less than
        defaultTourFiltering(
            "basePriceInfant.lessThan=" + UPDATED_BASE_PRICE_INFANT,
            "basePriceInfant.lessThan=" + DEFAULT_BASE_PRICE_INFANT
        );
    }

    @Test
    @Transactional
    void getAllToursByBasePriceInfantIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where basePriceInfant is greater than
        defaultTourFiltering(
            "basePriceInfant.greaterThan=" + SMALLER_BASE_PRICE_INFANT,
            "basePriceInfant.greaterThan=" + DEFAULT_BASE_PRICE_INFANT
        );
    }

    @Test
    @Transactional
    void getAllToursByContactOnlyAboveIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where contactOnlyAbove equals to
        defaultTourFiltering(
            "contactOnlyAbove.equals=" + DEFAULT_CONTACT_ONLY_ABOVE,
            "contactOnlyAbove.equals=" + UPDATED_CONTACT_ONLY_ABOVE
        );
    }

    @Test
    @Transactional
    void getAllToursByContactOnlyAboveIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where contactOnlyAbove in
        defaultTourFiltering(
            "contactOnlyAbove.in=" + DEFAULT_CONTACT_ONLY_ABOVE + "," + UPDATED_CONTACT_ONLY_ABOVE,
            "contactOnlyAbove.in=" + UPDATED_CONTACT_ONLY_ABOVE
        );
    }

    @Test
    @Transactional
    void getAllToursByContactOnlyAboveIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where contactOnlyAbove is not null
        defaultTourFiltering("contactOnlyAbove.specified=true", "contactOnlyAbove.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByContactOnlyAboveIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where contactOnlyAbove is greater than or equal to
        defaultTourFiltering(
            "contactOnlyAbove.greaterThanOrEqual=" + DEFAULT_CONTACT_ONLY_ABOVE,
            "contactOnlyAbove.greaterThanOrEqual=" + UPDATED_CONTACT_ONLY_ABOVE
        );
    }

    @Test
    @Transactional
    void getAllToursByContactOnlyAboveIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where contactOnlyAbove is less than or equal to
        defaultTourFiltering(
            "contactOnlyAbove.lessThanOrEqual=" + DEFAULT_CONTACT_ONLY_ABOVE,
            "contactOnlyAbove.lessThanOrEqual=" + SMALLER_CONTACT_ONLY_ABOVE
        );
    }

    @Test
    @Transactional
    void getAllToursByContactOnlyAboveIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where contactOnlyAbove is less than
        defaultTourFiltering(
            "contactOnlyAbove.lessThan=" + UPDATED_CONTACT_ONLY_ABOVE,
            "contactOnlyAbove.lessThan=" + DEFAULT_CONTACT_ONLY_ABOVE
        );
    }

    @Test
    @Transactional
    void getAllToursByContactOnlyAboveIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where contactOnlyAbove is greater than
        defaultTourFiltering(
            "contactOnlyAbove.greaterThan=" + SMALLER_CONTACT_ONLY_ABOVE,
            "contactOnlyAbove.greaterThan=" + DEFAULT_CONTACT_ONLY_ABOVE
        );
    }

    @Test
    @Transactional
    void getAllToursByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where status equals to
        defaultTourFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllToursByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where status in
        defaultTourFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllToursByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        // Get all the tourList where status is not null
        defaultTourFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllToursByAgencyIsEqualToSomething() throws Exception {
        Agency agency;
        if (TestUtil.findAll(em, Agency.class).isEmpty()) {
            tourRepository.saveAndFlush(tour);
            agency = AgencyResourceIT.createEntity(em);
        } else {
            agency = TestUtil.findAll(em, Agency.class).get(0);
        }
        em.persist(agency);
        em.flush();
        tour.setAgency(agency);
        tourRepository.saveAndFlush(tour);
        Long agencyId = agency.getId();
        // Get all the tourList where agency equals to agencyId
        defaultTourShouldBeFound("agencyId.equals=" + agencyId);

        // Get all the tourList where agency equals to (agencyId + 1)
        defaultTourShouldNotBeFound("agencyId.equals=" + (agencyId + 1));
    }

    @Test
    @Transactional
    void getAllToursByCreatedByIsEqualToSomething() throws Exception {
        User createdBy;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            tourRepository.saveAndFlush(tour);
            createdBy = UserResourceIT.createEntity();
        } else {
            createdBy = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(createdBy);
        em.flush();
        tour.setCreatedBy(createdBy);
        tourRepository.saveAndFlush(tour);
        Long createdById = createdBy.getId();
        // Get all the tourList where createdBy equals to createdById
        defaultTourShouldBeFound("createdById.equals=" + createdById);

        // Get all the tourList where createdBy equals to (createdById + 1)
        defaultTourShouldNotBeFound("createdById.equals=" + (createdById + 1));
    }

    private void defaultTourFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTourShouldBeFound(shouldBeFound);
        defaultTourShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTourShouldBeFound(String filter) throws Exception {
        restTourMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tour.getId().intValue())))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].tourCode").value(hasItem(DEFAULT_TOUR_CODE)))
            .andExpect(jsonPath("$.[*].region").value(hasItem(DEFAULT_REGION.toString())))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].travelStyle").value(hasItem(DEFAULT_TRAVEL_STYLE.toString())))
            .andExpect(jsonPath("$.[*].durationDays").value(hasItem(DEFAULT_DURATION_DAYS)))
            .andExpect(jsonPath("$.[*].durationNights").value(hasItem(DEFAULT_DURATION_NIGHTS)))
            .andExpect(jsonPath("$.[*].departurePoint").value(hasItem(DEFAULT_DEPARTURE_POINT)))
            .andExpect(jsonPath("$.[*].destination").value(hasItem(DEFAULT_DESTINATION)))
            .andExpect(jsonPath("$.[*].overview").value(hasItem(DEFAULT_OVERVIEW)))
            .andExpect(jsonPath("$.[*].thingsToKnow").value(hasItem(DEFAULT_THINGS_TO_KNOW)))
            .andExpect(jsonPath("$.[*].cancellationPolicy").value(hasItem(DEFAULT_CANCELLATION_POLICY)))
            .andExpect(jsonPath("$.[*].paymentPolicy").value(hasItem(DEFAULT_PAYMENT_POLICY)))
            .andExpect(jsonPath("$.[*].refundPolicy").value(hasItem(DEFAULT_REFUND_POLICY)))
            .andExpect(jsonPath("$.[*].termsAndConditions").value(hasItem(DEFAULT_TERMS_AND_CONDITIONS)))
            .andExpect(jsonPath("$.[*].basePriceAdult").value(hasItem(sameNumber(DEFAULT_BASE_PRICE_ADULT))))
            .andExpect(jsonPath("$.[*].basePriceChild").value(hasItem(sameNumber(DEFAULT_BASE_PRICE_CHILD))))
            .andExpect(jsonPath("$.[*].basePriceInfant").value(hasItem(sameNumber(DEFAULT_BASE_PRICE_INFANT))))
            .andExpect(jsonPath("$.[*].contactOnlyAbove").value(hasItem(DEFAULT_CONTACT_ONLY_ABOVE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));

        // Check, that the count call also returns 1
        restTourMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTourShouldNotBeFound(String filter) throws Exception {
        restTourMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTourMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTour() throws Exception {
        // Get the tour
        restTourMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTour() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tour
        Tour updatedTour = tourRepository.findById(tour.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTour are not directly saved in db
        em.detach(updatedTour);
        updatedTour
            .name(UPDATED_NAME)
            .tourCode(UPDATED_TOUR_CODE)
            .region(UPDATED_REGION)
            .category(UPDATED_CATEGORY)
            .travelStyle(UPDATED_TRAVEL_STYLE)
            .durationDays(UPDATED_DURATION_DAYS)
            .durationNights(UPDATED_DURATION_NIGHTS)
            .departurePoint(UPDATED_DEPARTURE_POINT)
            .destination(UPDATED_DESTINATION)
            .overview(UPDATED_OVERVIEW)
            .thingsToKnow(UPDATED_THINGS_TO_KNOW)
            .cancellationPolicy(UPDATED_CANCELLATION_POLICY)
            .paymentPolicy(UPDATED_PAYMENT_POLICY)
            .refundPolicy(UPDATED_REFUND_POLICY)
            .termsAndConditions(UPDATED_TERMS_AND_CONDITIONS)
            .basePriceAdult(UPDATED_BASE_PRICE_ADULT)
            .basePriceChild(UPDATED_BASE_PRICE_CHILD)
            .basePriceInfant(UPDATED_BASE_PRICE_INFANT)
            .contactOnlyAbove(UPDATED_CONTACT_ONLY_ABOVE)
            .status(UPDATED_STATUS);
        TourDTO tourDTO = tourMapper.toDto(updatedTour);

        restTourMockMvc
            .perform(put(ENTITY_API_URL_ID, tourDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isOk());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTourToMatchAllProperties(updatedTour);
    }

    @Test
    @Transactional
    void putNonExistingTour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tour.setId(longCount.incrementAndGet());

        // Create the Tour
        TourDTO tourDTO = tourMapper.toDto(tour);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourMockMvc
            .perform(put(ENTITY_API_URL_ID, tourDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tour.setId(longCount.incrementAndGet());

        // Create the Tour
        TourDTO tourDTO = tourMapper.toDto(tour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tour.setId(longCount.incrementAndGet());

        // Create the Tour
        TourDTO tourDTO = tourMapper.toDto(tour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTourWithPatch() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tour using partial update
        Tour partialUpdatedTour = new Tour();
        partialUpdatedTour.setId(tour.getId());

        partialUpdatedTour
            .name(UPDATED_NAME)
            .tourCode(UPDATED_TOUR_CODE)
            .durationNights(UPDATED_DURATION_NIGHTS)
            .departurePoint(UPDATED_DEPARTURE_POINT)
            .overview(UPDATED_OVERVIEW)
            .thingsToKnow(UPDATED_THINGS_TO_KNOW)
            .refundPolicy(UPDATED_REFUND_POLICY)
            .termsAndConditions(UPDATED_TERMS_AND_CONDITIONS)
            .basePriceChild(UPDATED_BASE_PRICE_CHILD)
            .basePriceInfant(UPDATED_BASE_PRICE_INFANT)
            .status(UPDATED_STATUS);

        restTourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTour.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTour))
            )
            .andExpect(status().isOk());

        // Validate the Tour in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedTour, tour), getPersistedTour(tour));
    }

    @Test
    @Transactional
    void fullUpdateTourWithPatch() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tour using partial update
        Tour partialUpdatedTour = new Tour();
        partialUpdatedTour.setId(tour.getId());

        partialUpdatedTour
            .name(UPDATED_NAME)
            .tourCode(UPDATED_TOUR_CODE)
            .region(UPDATED_REGION)
            .category(UPDATED_CATEGORY)
            .travelStyle(UPDATED_TRAVEL_STYLE)
            .durationDays(UPDATED_DURATION_DAYS)
            .durationNights(UPDATED_DURATION_NIGHTS)
            .departurePoint(UPDATED_DEPARTURE_POINT)
            .destination(UPDATED_DESTINATION)
            .overview(UPDATED_OVERVIEW)
            .thingsToKnow(UPDATED_THINGS_TO_KNOW)
            .cancellationPolicy(UPDATED_CANCELLATION_POLICY)
            .paymentPolicy(UPDATED_PAYMENT_POLICY)
            .refundPolicy(UPDATED_REFUND_POLICY)
            .termsAndConditions(UPDATED_TERMS_AND_CONDITIONS)
            .basePriceAdult(UPDATED_BASE_PRICE_ADULT)
            .basePriceChild(UPDATED_BASE_PRICE_CHILD)
            .basePriceInfant(UPDATED_BASE_PRICE_INFANT)
            .contactOnlyAbove(UPDATED_CONTACT_ONLY_ABOVE)
            .status(UPDATED_STATUS);

        restTourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTour.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTour))
            )
            .andExpect(status().isOk());

        // Validate the Tour in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourUpdatableFieldsEquals(partialUpdatedTour, getPersistedTour(partialUpdatedTour));
    }

    @Test
    @Transactional
    void patchNonExistingTour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tour.setId(longCount.incrementAndGet());

        // Create the Tour
        TourDTO tourDTO = tourMapper.toDto(tour);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tourDTO.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tourDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tour.setId(longCount.incrementAndGet());

        // Create the Tour
        TourDTO tourDTO = tourMapper.toDto(tour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTour() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tour.setId(longCount.incrementAndGet());

        // Create the Tour
        TourDTO tourDTO = tourMapper.toDto(tour);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tourDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Tour in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTour() throws Exception {
        // Initialize the database
        insertedTour = tourRepository.saveAndFlush(tour);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tour
        restTourMockMvc
            .perform(delete(ENTITY_API_URL_ID, tour.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tourRepository.count();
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

    protected Tour getPersistedTour(Tour tour) {
        return tourRepository.findById(tour.getId()).orElseThrow();
    }

    protected void assertPersistedTourToMatchAllProperties(Tour expectedTour) {
        assertTourAllPropertiesEquals(expectedTour, getPersistedTour(expectedTour));
    }

    protected void assertPersistedTourToMatchUpdatableProperties(Tour expectedTour) {
        assertTourAllUpdatablePropertiesEquals(expectedTour, getPersistedTour(expectedTour));
    }
}
