package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.TourDepartureAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.domain.enumeration.DepartureStatus;
import com.java.gindevp.repository.TourDepartureRepository;
import com.java.gindevp.service.TourDepartureService;
import com.java.gindevp.service.dto.TourDepartureDTO;
import com.java.gindevp.service.mapper.TourDepartureMapper;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.ZoneId;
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
 * Integration tests for the {@link TourDepartureResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class TourDepartureResourceIT {

    private static final LocalDate DEFAULT_DEPARTURE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DEPARTURE_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_DEPARTURE_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_RETURN_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_RETURN_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_RETURN_DATE = LocalDate.ofEpochDay(-1L);

    private static final Integer DEFAULT_CAPACITY = 1;
    private static final Integer UPDATED_CAPACITY = 2;
    private static final Integer SMALLER_CAPACITY = 1 - 1;

    private static final Integer DEFAULT_BOOKED_SEATS = 0;
    private static final Integer UPDATED_BOOKED_SEATS = 1;
    private static final Integer SMALLER_BOOKED_SEATS = 0 - 1;

    private static final DepartureStatus DEFAULT_STATUS = DepartureStatus.OPEN;
    private static final DepartureStatus UPDATED_STATUS = DepartureStatus.CLOSED;

    private static final String ENTITY_API_URL = "/api/tour-departures";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private TourDepartureRepository tourDepartureRepository;

    @Mock
    private TourDepartureRepository tourDepartureRepositoryMock;

    @Autowired
    private TourDepartureMapper tourDepartureMapper;

    @Mock
    private TourDepartureService tourDepartureServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restTourDepartureMockMvc;

    private TourDeparture tourDeparture;

    private TourDeparture insertedTourDeparture;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourDeparture createEntity(EntityManager em) {
        TourDeparture tourDeparture = new TourDeparture()
            .departureDate(DEFAULT_DEPARTURE_DATE)
            .returnDate(DEFAULT_RETURN_DATE)
            .capacity(DEFAULT_CAPACITY)
            .bookedSeats(DEFAULT_BOOKED_SEATS)
            .status(DEFAULT_STATUS);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        tourDeparture.setTour(tour);
        return tourDeparture;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static TourDeparture createUpdatedEntity(EntityManager em) {
        TourDeparture updatedTourDeparture = new TourDeparture()
            .departureDate(UPDATED_DEPARTURE_DATE)
            .returnDate(UPDATED_RETURN_DATE)
            .capacity(UPDATED_CAPACITY)
            .bookedSeats(UPDATED_BOOKED_SEATS)
            .status(UPDATED_STATUS);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createUpdatedEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        updatedTourDeparture.setTour(tour);
        return updatedTourDeparture;
    }

    @BeforeEach
    public void initTest() {
        tourDeparture = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedTourDeparture != null) {
            tourDepartureRepository.delete(insertedTourDeparture);
            insertedTourDeparture = null;
        }
    }

    @Test
    @Transactional
    void createTourDeparture() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the TourDeparture
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);
        var returnedTourDepartureDTO = om.readValue(
            restTourDepartureMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            TourDepartureDTO.class
        );

        // Validate the TourDeparture in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedTourDeparture = tourDepartureMapper.toEntity(returnedTourDepartureDTO);
        assertTourDepartureUpdatableFieldsEquals(returnedTourDeparture, getPersistedTourDeparture(returnedTourDeparture));

        insertedTourDeparture = returnedTourDeparture;
    }

    @Test
    @Transactional
    void createTourDepartureWithExistingId() throws Exception {
        // Create the TourDeparture with an existing ID
        tourDeparture.setId(1L);
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restTourDepartureMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isBadRequest());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDepartureDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourDeparture.setDepartureDate(null);

        // Create the TourDeparture, which fails.
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        restTourDepartureMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkReturnDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourDeparture.setReturnDate(null);

        // Create the TourDeparture, which fails.
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        restTourDepartureMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCapacityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourDeparture.setCapacity(null);

        // Create the TourDeparture, which fails.
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        restTourDepartureMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBookedSeatsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourDeparture.setBookedSeats(null);

        // Create the TourDeparture, which fails.
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        restTourDepartureMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        tourDeparture.setStatus(null);

        // Create the TourDeparture, which fails.
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        restTourDepartureMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllTourDepartures() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList
        restTourDepartureMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tourDeparture.getId().intValue())))
            .andExpect(jsonPath("$.[*].departureDate").value(hasItem(DEFAULT_DEPARTURE_DATE.toString())))
            .andExpect(jsonPath("$.[*].returnDate").value(hasItem(DEFAULT_RETURN_DATE.toString())))
            .andExpect(jsonPath("$.[*].capacity").value(hasItem(DEFAULT_CAPACITY)))
            .andExpect(jsonPath("$.[*].bookedSeats").value(hasItem(DEFAULT_BOOKED_SEATS)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourDeparturesWithEagerRelationshipsIsEnabled() throws Exception {
        when(tourDepartureServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourDepartureMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(tourDepartureServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllTourDeparturesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(tourDepartureServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restTourDepartureMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(tourDepartureRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getTourDeparture() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get the tourDeparture
        restTourDepartureMockMvc
            .perform(get(ENTITY_API_URL_ID, tourDeparture.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(tourDeparture.getId().intValue()))
            .andExpect(jsonPath("$.departureDate").value(DEFAULT_DEPARTURE_DATE.toString()))
            .andExpect(jsonPath("$.returnDate").value(DEFAULT_RETURN_DATE.toString()))
            .andExpect(jsonPath("$.capacity").value(DEFAULT_CAPACITY))
            .andExpect(jsonPath("$.bookedSeats").value(DEFAULT_BOOKED_SEATS))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()));
    }

    @Test
    @Transactional
    void getTourDeparturesByIdFiltering() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        Long id = tourDeparture.getId();

        defaultTourDepartureFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultTourDepartureFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultTourDepartureFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByDepartureDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where departureDate equals to
        defaultTourDepartureFiltering("departureDate.equals=" + DEFAULT_DEPARTURE_DATE, "departureDate.equals=" + UPDATED_DEPARTURE_DATE);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByDepartureDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where departureDate in
        defaultTourDepartureFiltering(
            "departureDate.in=" + DEFAULT_DEPARTURE_DATE + "," + UPDATED_DEPARTURE_DATE,
            "departureDate.in=" + UPDATED_DEPARTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByDepartureDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where departureDate is not null
        defaultTourDepartureFiltering("departureDate.specified=true", "departureDate.specified=false");
    }

    @Test
    @Transactional
    void getAllTourDeparturesByDepartureDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where departureDate is greater than or equal to
        defaultTourDepartureFiltering(
            "departureDate.greaterThanOrEqual=" + DEFAULT_DEPARTURE_DATE,
            "departureDate.greaterThanOrEqual=" + UPDATED_DEPARTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByDepartureDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where departureDate is less than or equal to
        defaultTourDepartureFiltering(
            "departureDate.lessThanOrEqual=" + DEFAULT_DEPARTURE_DATE,
            "departureDate.lessThanOrEqual=" + SMALLER_DEPARTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByDepartureDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where departureDate is less than
        defaultTourDepartureFiltering(
            "departureDate.lessThan=" + UPDATED_DEPARTURE_DATE,
            "departureDate.lessThan=" + DEFAULT_DEPARTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByDepartureDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where departureDate is greater than
        defaultTourDepartureFiltering(
            "departureDate.greaterThan=" + SMALLER_DEPARTURE_DATE,
            "departureDate.greaterThan=" + DEFAULT_DEPARTURE_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByReturnDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where returnDate equals to
        defaultTourDepartureFiltering("returnDate.equals=" + DEFAULT_RETURN_DATE, "returnDate.equals=" + UPDATED_RETURN_DATE);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByReturnDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where returnDate in
        defaultTourDepartureFiltering(
            "returnDate.in=" + DEFAULT_RETURN_DATE + "," + UPDATED_RETURN_DATE,
            "returnDate.in=" + UPDATED_RETURN_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByReturnDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where returnDate is not null
        defaultTourDepartureFiltering("returnDate.specified=true", "returnDate.specified=false");
    }

    @Test
    @Transactional
    void getAllTourDeparturesByReturnDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where returnDate is greater than or equal to
        defaultTourDepartureFiltering(
            "returnDate.greaterThanOrEqual=" + DEFAULT_RETURN_DATE,
            "returnDate.greaterThanOrEqual=" + UPDATED_RETURN_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByReturnDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where returnDate is less than or equal to
        defaultTourDepartureFiltering(
            "returnDate.lessThanOrEqual=" + DEFAULT_RETURN_DATE,
            "returnDate.lessThanOrEqual=" + SMALLER_RETURN_DATE
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByReturnDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where returnDate is less than
        defaultTourDepartureFiltering("returnDate.lessThan=" + UPDATED_RETURN_DATE, "returnDate.lessThan=" + DEFAULT_RETURN_DATE);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByReturnDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where returnDate is greater than
        defaultTourDepartureFiltering("returnDate.greaterThan=" + SMALLER_RETURN_DATE, "returnDate.greaterThan=" + DEFAULT_RETURN_DATE);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByCapacityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where capacity equals to
        defaultTourDepartureFiltering("capacity.equals=" + DEFAULT_CAPACITY, "capacity.equals=" + UPDATED_CAPACITY);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByCapacityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where capacity in
        defaultTourDepartureFiltering("capacity.in=" + DEFAULT_CAPACITY + "," + UPDATED_CAPACITY, "capacity.in=" + UPDATED_CAPACITY);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByCapacityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where capacity is not null
        defaultTourDepartureFiltering("capacity.specified=true", "capacity.specified=false");
    }

    @Test
    @Transactional
    void getAllTourDeparturesByCapacityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where capacity is greater than or equal to
        defaultTourDepartureFiltering("capacity.greaterThanOrEqual=" + DEFAULT_CAPACITY, "capacity.greaterThanOrEqual=" + UPDATED_CAPACITY);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByCapacityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where capacity is less than or equal to
        defaultTourDepartureFiltering("capacity.lessThanOrEqual=" + DEFAULT_CAPACITY, "capacity.lessThanOrEqual=" + SMALLER_CAPACITY);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByCapacityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where capacity is less than
        defaultTourDepartureFiltering("capacity.lessThan=" + UPDATED_CAPACITY, "capacity.lessThan=" + DEFAULT_CAPACITY);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByCapacityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where capacity is greater than
        defaultTourDepartureFiltering("capacity.greaterThan=" + SMALLER_CAPACITY, "capacity.greaterThan=" + DEFAULT_CAPACITY);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByBookedSeatsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where bookedSeats equals to
        defaultTourDepartureFiltering("bookedSeats.equals=" + DEFAULT_BOOKED_SEATS, "bookedSeats.equals=" + UPDATED_BOOKED_SEATS);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByBookedSeatsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where bookedSeats in
        defaultTourDepartureFiltering(
            "bookedSeats.in=" + DEFAULT_BOOKED_SEATS + "," + UPDATED_BOOKED_SEATS,
            "bookedSeats.in=" + UPDATED_BOOKED_SEATS
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByBookedSeatsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where bookedSeats is not null
        defaultTourDepartureFiltering("bookedSeats.specified=true", "bookedSeats.specified=false");
    }

    @Test
    @Transactional
    void getAllTourDeparturesByBookedSeatsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where bookedSeats is greater than or equal to
        defaultTourDepartureFiltering(
            "bookedSeats.greaterThanOrEqual=" + DEFAULT_BOOKED_SEATS,
            "bookedSeats.greaterThanOrEqual=" + UPDATED_BOOKED_SEATS
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByBookedSeatsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where bookedSeats is less than or equal to
        defaultTourDepartureFiltering(
            "bookedSeats.lessThanOrEqual=" + DEFAULT_BOOKED_SEATS,
            "bookedSeats.lessThanOrEqual=" + SMALLER_BOOKED_SEATS
        );
    }

    @Test
    @Transactional
    void getAllTourDeparturesByBookedSeatsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where bookedSeats is less than
        defaultTourDepartureFiltering("bookedSeats.lessThan=" + UPDATED_BOOKED_SEATS, "bookedSeats.lessThan=" + DEFAULT_BOOKED_SEATS);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByBookedSeatsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where bookedSeats is greater than
        defaultTourDepartureFiltering("bookedSeats.greaterThan=" + SMALLER_BOOKED_SEATS, "bookedSeats.greaterThan=" + DEFAULT_BOOKED_SEATS);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where status equals to
        defaultTourDepartureFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where status in
        defaultTourDepartureFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllTourDeparturesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        // Get all the tourDepartureList where status is not null
        defaultTourDepartureFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllTourDeparturesByTourIsEqualToSomething() throws Exception {
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tourDepartureRepository.saveAndFlush(tourDeparture);
            tour = TourResourceIT.createEntity(em);
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        em.persist(tour);
        em.flush();
        tourDeparture.setTour(tour);
        tourDepartureRepository.saveAndFlush(tourDeparture);
        Long tourId = tour.getId();
        // Get all the tourDepartureList where tour equals to tourId
        defaultTourDepartureShouldBeFound("tourId.equals=" + tourId);

        // Get all the tourDepartureList where tour equals to (tourId + 1)
        defaultTourDepartureShouldNotBeFound("tourId.equals=" + (tourId + 1));
    }

    private void defaultTourDepartureFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultTourDepartureShouldBeFound(shouldBeFound);
        defaultTourDepartureShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultTourDepartureShouldBeFound(String filter) throws Exception {
        restTourDepartureMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(tourDeparture.getId().intValue())))
            .andExpect(jsonPath("$.[*].departureDate").value(hasItem(DEFAULT_DEPARTURE_DATE.toString())))
            .andExpect(jsonPath("$.[*].returnDate").value(hasItem(DEFAULT_RETURN_DATE.toString())))
            .andExpect(jsonPath("$.[*].capacity").value(hasItem(DEFAULT_CAPACITY)))
            .andExpect(jsonPath("$.[*].bookedSeats").value(hasItem(DEFAULT_BOOKED_SEATS)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));

        // Check, that the count call also returns 1
        restTourDepartureMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultTourDepartureShouldNotBeFound(String filter) throws Exception {
        restTourDepartureMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restTourDepartureMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingTourDeparture() throws Exception {
        // Get the tourDeparture
        restTourDepartureMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingTourDeparture() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourDeparture
        TourDeparture updatedTourDeparture = tourDepartureRepository.findById(tourDeparture.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedTourDeparture are not directly saved in db
        em.detach(updatedTourDeparture);
        updatedTourDeparture
            .departureDate(UPDATED_DEPARTURE_DATE)
            .returnDate(UPDATED_RETURN_DATE)
            .capacity(UPDATED_CAPACITY)
            .bookedSeats(UPDATED_BOOKED_SEATS)
            .status(UPDATED_STATUS);
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(updatedTourDeparture);

        restTourDepartureMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourDepartureDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourDepartureDTO))
            )
            .andExpect(status().isOk());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedTourDepartureToMatchAllProperties(updatedTourDeparture);
    }

    @Test
    @Transactional
    void putNonExistingTourDeparture() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourDeparture.setId(longCount.incrementAndGet());

        // Create the TourDeparture
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourDepartureMockMvc
            .perform(
                put(ENTITY_API_URL_ID, tourDepartureDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourDepartureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchTourDeparture() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourDeparture.setId(longCount.incrementAndGet());

        // Create the TourDeparture
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourDepartureMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(tourDepartureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamTourDeparture() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourDeparture.setId(longCount.incrementAndGet());

        // Create the TourDeparture
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourDepartureMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateTourDepartureWithPatch() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourDeparture using partial update
        TourDeparture partialUpdatedTourDeparture = new TourDeparture();
        partialUpdatedTourDeparture.setId(tourDeparture.getId());

        partialUpdatedTourDeparture.returnDate(UPDATED_RETURN_DATE);

        restTourDepartureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourDeparture.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourDeparture))
            )
            .andExpect(status().isOk());

        // Validate the TourDeparture in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourDepartureUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedTourDeparture, tourDeparture),
            getPersistedTourDeparture(tourDeparture)
        );
    }

    @Test
    @Transactional
    void fullUpdateTourDepartureWithPatch() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the tourDeparture using partial update
        TourDeparture partialUpdatedTourDeparture = new TourDeparture();
        partialUpdatedTourDeparture.setId(tourDeparture.getId());

        partialUpdatedTourDeparture
            .departureDate(UPDATED_DEPARTURE_DATE)
            .returnDate(UPDATED_RETURN_DATE)
            .capacity(UPDATED_CAPACITY)
            .bookedSeats(UPDATED_BOOKED_SEATS)
            .status(UPDATED_STATUS);

        restTourDepartureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedTourDeparture.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedTourDeparture))
            )
            .andExpect(status().isOk());

        // Validate the TourDeparture in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertTourDepartureUpdatableFieldsEquals(partialUpdatedTourDeparture, getPersistedTourDeparture(partialUpdatedTourDeparture));
    }

    @Test
    @Transactional
    void patchNonExistingTourDeparture() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourDeparture.setId(longCount.incrementAndGet());

        // Create the TourDeparture
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restTourDepartureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, tourDepartureDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourDepartureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchTourDeparture() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourDeparture.setId(longCount.incrementAndGet());

        // Create the TourDeparture
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourDepartureMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(tourDepartureDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamTourDeparture() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        tourDeparture.setId(longCount.incrementAndGet());

        // Create the TourDeparture
        TourDepartureDTO tourDepartureDTO = tourDepartureMapper.toDto(tourDeparture);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restTourDepartureMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(tourDepartureDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the TourDeparture in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteTourDeparture() throws Exception {
        // Initialize the database
        insertedTourDeparture = tourDepartureRepository.saveAndFlush(tourDeparture);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the tourDeparture
        restTourDepartureMockMvc
            .perform(delete(ENTITY_API_URL_ID, tourDeparture.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return tourDepartureRepository.count();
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

    protected TourDeparture getPersistedTourDeparture(TourDeparture tourDeparture) {
        return tourDepartureRepository.findById(tourDeparture.getId()).orElseThrow();
    }

    protected void assertPersistedTourDepartureToMatchAllProperties(TourDeparture expectedTourDeparture) {
        assertTourDepartureAllPropertiesEquals(expectedTourDeparture, getPersistedTourDeparture(expectedTourDeparture));
    }

    protected void assertPersistedTourDepartureToMatchUpdatableProperties(TourDeparture expectedTourDeparture) {
        assertTourDepartureAllUpdatablePropertiesEquals(expectedTourDeparture, getPersistedTourDeparture(expectedTourDeparture));
    }
}
