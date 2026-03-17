package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.FlightAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Airline;
import com.java.gindevp.domain.Flight;
import com.java.gindevp.domain.enumeration.FlightStatus;
import com.java.gindevp.repository.FlightRepository;
import com.java.gindevp.service.FlightService;
import com.java.gindevp.service.dto.FlightDTO;
import com.java.gindevp.service.mapper.FlightMapper;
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
 * Integration tests for the {@link FlightResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FlightResourceIT {

    private static final String DEFAULT_FLIGHT_NUMBER = "AAAAAAAAAA";
    private static final String UPDATED_FLIGHT_NUMBER = "BBBBBBBBBB";

    private static final String DEFAULT_DEPARTURE_AIRPORT = "AAAAAAAAAA";
    private static final String UPDATED_DEPARTURE_AIRPORT = "BBBBBBBBBB";

    private static final String DEFAULT_ARRIVAL_AIRPORT = "AAAAAAAAAA";
    private static final String UPDATED_ARRIVAL_AIRPORT = "BBBBBBBBBB";

    private static final Instant DEFAULT_DEPARTURE_TIME = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_DEPARTURE_TIME = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_ARRIVAL_TIME = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_ARRIVAL_TIME = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final FlightStatus DEFAULT_STATUS = FlightStatus.SCHEDULED;
    private static final FlightStatus UPDATED_STATUS = FlightStatus.DELAYED;

    private static final String ENTITY_API_URL = "/api/flights";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FlightRepository flightRepository;

    @Mock
    private FlightRepository flightRepositoryMock;

    @Autowired
    private FlightMapper flightMapper;

    @Mock
    private FlightService flightServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFlightMockMvc;

    private Flight flight;

    private Flight insertedFlight;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Flight createEntity(EntityManager em) {
        Flight flight = new Flight()
            .flightNumber(DEFAULT_FLIGHT_NUMBER)
            .departureAirport(DEFAULT_DEPARTURE_AIRPORT)
            .arrivalAirport(DEFAULT_ARRIVAL_AIRPORT)
            .departureTime(DEFAULT_DEPARTURE_TIME)
            .arrivalTime(DEFAULT_ARRIVAL_TIME)
            .status(DEFAULT_STATUS);
        // Add required entity
        Airline airline;
        if (TestUtil.findAll(em, Airline.class).isEmpty()) {
            airline = AirlineResourceIT.createEntity(em);
            em.persist(airline);
            em.flush();
        } else {
            airline = TestUtil.findAll(em, Airline.class).get(0);
        }
        flight.setAirline(airline);
        return flight;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Flight createUpdatedEntity(EntityManager em) {
        Flight updatedFlight = new Flight()
            .flightNumber(UPDATED_FLIGHT_NUMBER)
            .departureAirport(UPDATED_DEPARTURE_AIRPORT)
            .arrivalAirport(UPDATED_ARRIVAL_AIRPORT)
            .departureTime(UPDATED_DEPARTURE_TIME)
            .arrivalTime(UPDATED_ARRIVAL_TIME)
            .status(UPDATED_STATUS);
        // Add required entity
        Airline airline;
        if (TestUtil.findAll(em, Airline.class).isEmpty()) {
            airline = AirlineResourceIT.createUpdatedEntity(em);
            em.persist(airline);
            em.flush();
        } else {
            airline = TestUtil.findAll(em, Airline.class).get(0);
        }
        updatedFlight.setAirline(airline);
        return updatedFlight;
    }

    @BeforeEach
    public void initTest() {
        flight = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedFlight != null) {
            flightRepository.delete(insertedFlight);
            insertedFlight = null;
        }
    }

    @Test
    @Transactional
    void createFlight() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Flight
        FlightDTO flightDTO = flightMapper.toDto(flight);
        var returnedFlightDTO = om.readValue(
            restFlightMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FlightDTO.class
        );

        // Validate the Flight in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFlight = flightMapper.toEntity(returnedFlightDTO);
        assertFlightUpdatableFieldsEquals(returnedFlight, getPersistedFlight(returnedFlight));

        insertedFlight = returnedFlight;
    }

    @Test
    @Transactional
    void createFlightWithExistingId() throws Exception {
        // Create the Flight with an existing ID
        flight.setId(1L);
        FlightDTO flightDTO = flightMapper.toDto(flight);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFlightMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFlightNumberIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flight.setFlightNumber(null);

        // Create the Flight, which fails.
        FlightDTO flightDTO = flightMapper.toDto(flight);

        restFlightMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDepartureAirportIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flight.setDepartureAirport(null);

        // Create the Flight, which fails.
        FlightDTO flightDTO = flightMapper.toDto(flight);

        restFlightMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkArrivalAirportIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flight.setArrivalAirport(null);

        // Create the Flight, which fails.
        FlightDTO flightDTO = flightMapper.toDto(flight);

        restFlightMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDepartureTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flight.setDepartureTime(null);

        // Create the Flight, which fails.
        FlightDTO flightDTO = flightMapper.toDto(flight);

        restFlightMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkArrivalTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flight.setArrivalTime(null);

        // Create the Flight, which fails.
        FlightDTO flightDTO = flightMapper.toDto(flight);

        restFlightMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flight.setStatus(null);

        // Create the Flight, which fails.
        FlightDTO flightDTO = flightMapper.toDto(flight);

        restFlightMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFlights() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList
        restFlightMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(flight.getId().intValue())))
            .andExpect(jsonPath("$.[*].flightNumber").value(hasItem(DEFAULT_FLIGHT_NUMBER)))
            .andExpect(jsonPath("$.[*].departureAirport").value(hasItem(DEFAULT_DEPARTURE_AIRPORT)))
            .andExpect(jsonPath("$.[*].arrivalAirport").value(hasItem(DEFAULT_ARRIVAL_AIRPORT)))
            .andExpect(jsonPath("$.[*].departureTime").value(hasItem(DEFAULT_DEPARTURE_TIME.toString())))
            .andExpect(jsonPath("$.[*].arrivalTime").value(hasItem(DEFAULT_ARRIVAL_TIME.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFlightsWithEagerRelationshipsIsEnabled() throws Exception {
        when(flightServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFlightMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(flightServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFlightsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(flightServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFlightMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(flightRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFlight() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get the flight
        restFlightMockMvc
            .perform(get(ENTITY_API_URL_ID, flight.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(flight.getId().intValue()))
            .andExpect(jsonPath("$.flightNumber").value(DEFAULT_FLIGHT_NUMBER))
            .andExpect(jsonPath("$.departureAirport").value(DEFAULT_DEPARTURE_AIRPORT))
            .andExpect(jsonPath("$.arrivalAirport").value(DEFAULT_ARRIVAL_AIRPORT))
            .andExpect(jsonPath("$.departureTime").value(DEFAULT_DEPARTURE_TIME.toString()))
            .andExpect(jsonPath("$.arrivalTime").value(DEFAULT_ARRIVAL_TIME.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()));
    }

    @Test
    @Transactional
    void getFlightsByIdFiltering() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        Long id = flight.getId();

        defaultFlightFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultFlightFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultFlightFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllFlightsByFlightNumberIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where flightNumber equals to
        defaultFlightFiltering("flightNumber.equals=" + DEFAULT_FLIGHT_NUMBER, "flightNumber.equals=" + UPDATED_FLIGHT_NUMBER);
    }

    @Test
    @Transactional
    void getAllFlightsByFlightNumberIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where flightNumber in
        defaultFlightFiltering(
            "flightNumber.in=" + DEFAULT_FLIGHT_NUMBER + "," + UPDATED_FLIGHT_NUMBER,
            "flightNumber.in=" + UPDATED_FLIGHT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFlightsByFlightNumberIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where flightNumber is not null
        defaultFlightFiltering("flightNumber.specified=true", "flightNumber.specified=false");
    }

    @Test
    @Transactional
    void getAllFlightsByFlightNumberContainsSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where flightNumber contains
        defaultFlightFiltering("flightNumber.contains=" + DEFAULT_FLIGHT_NUMBER, "flightNumber.contains=" + UPDATED_FLIGHT_NUMBER);
    }

    @Test
    @Transactional
    void getAllFlightsByFlightNumberNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where flightNumber does not contain
        defaultFlightFiltering(
            "flightNumber.doesNotContain=" + UPDATED_FLIGHT_NUMBER,
            "flightNumber.doesNotContain=" + DEFAULT_FLIGHT_NUMBER
        );
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureAirportIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureAirport equals to
        defaultFlightFiltering(
            "departureAirport.equals=" + DEFAULT_DEPARTURE_AIRPORT,
            "departureAirport.equals=" + UPDATED_DEPARTURE_AIRPORT
        );
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureAirportIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureAirport in
        defaultFlightFiltering(
            "departureAirport.in=" + DEFAULT_DEPARTURE_AIRPORT + "," + UPDATED_DEPARTURE_AIRPORT,
            "departureAirport.in=" + UPDATED_DEPARTURE_AIRPORT
        );
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureAirportIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureAirport is not null
        defaultFlightFiltering("departureAirport.specified=true", "departureAirport.specified=false");
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureAirportContainsSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureAirport contains
        defaultFlightFiltering(
            "departureAirport.contains=" + DEFAULT_DEPARTURE_AIRPORT,
            "departureAirport.contains=" + UPDATED_DEPARTURE_AIRPORT
        );
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureAirportNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureAirport does not contain
        defaultFlightFiltering(
            "departureAirport.doesNotContain=" + UPDATED_DEPARTURE_AIRPORT,
            "departureAirport.doesNotContain=" + DEFAULT_DEPARTURE_AIRPORT
        );
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalAirportIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalAirport equals to
        defaultFlightFiltering("arrivalAirport.equals=" + DEFAULT_ARRIVAL_AIRPORT, "arrivalAirport.equals=" + UPDATED_ARRIVAL_AIRPORT);
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalAirportIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalAirport in
        defaultFlightFiltering(
            "arrivalAirport.in=" + DEFAULT_ARRIVAL_AIRPORT + "," + UPDATED_ARRIVAL_AIRPORT,
            "arrivalAirport.in=" + UPDATED_ARRIVAL_AIRPORT
        );
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalAirportIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalAirport is not null
        defaultFlightFiltering("arrivalAirport.specified=true", "arrivalAirport.specified=false");
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalAirportContainsSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalAirport contains
        defaultFlightFiltering("arrivalAirport.contains=" + DEFAULT_ARRIVAL_AIRPORT, "arrivalAirport.contains=" + UPDATED_ARRIVAL_AIRPORT);
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalAirportNotContainsSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalAirport does not contain
        defaultFlightFiltering(
            "arrivalAirport.doesNotContain=" + UPDATED_ARRIVAL_AIRPORT,
            "arrivalAirport.doesNotContain=" + DEFAULT_ARRIVAL_AIRPORT
        );
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureTime equals to
        defaultFlightFiltering("departureTime.equals=" + DEFAULT_DEPARTURE_TIME, "departureTime.equals=" + UPDATED_DEPARTURE_TIME);
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureTime in
        defaultFlightFiltering(
            "departureTime.in=" + DEFAULT_DEPARTURE_TIME + "," + UPDATED_DEPARTURE_TIME,
            "departureTime.in=" + UPDATED_DEPARTURE_TIME
        );
    }

    @Test
    @Transactional
    void getAllFlightsByDepartureTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where departureTime is not null
        defaultFlightFiltering("departureTime.specified=true", "departureTime.specified=false");
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalTime equals to
        defaultFlightFiltering("arrivalTime.equals=" + DEFAULT_ARRIVAL_TIME, "arrivalTime.equals=" + UPDATED_ARRIVAL_TIME);
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalTime in
        defaultFlightFiltering(
            "arrivalTime.in=" + DEFAULT_ARRIVAL_TIME + "," + UPDATED_ARRIVAL_TIME,
            "arrivalTime.in=" + UPDATED_ARRIVAL_TIME
        );
    }

    @Test
    @Transactional
    void getAllFlightsByArrivalTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where arrivalTime is not null
        defaultFlightFiltering("arrivalTime.specified=true", "arrivalTime.specified=false");
    }

    @Test
    @Transactional
    void getAllFlightsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where status equals to
        defaultFlightFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllFlightsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where status in
        defaultFlightFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllFlightsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        // Get all the flightList where status is not null
        defaultFlightFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllFlightsByAirlineIsEqualToSomething() throws Exception {
        Airline airline;
        if (TestUtil.findAll(em, Airline.class).isEmpty()) {
            flightRepository.saveAndFlush(flight);
            airline = AirlineResourceIT.createEntity(em);
        } else {
            airline = TestUtil.findAll(em, Airline.class).get(0);
        }
        em.persist(airline);
        em.flush();
        flight.setAirline(airline);
        flightRepository.saveAndFlush(flight);
        Long airlineId = airline.getId();
        // Get all the flightList where airline equals to airlineId
        defaultFlightShouldBeFound("airlineId.equals=" + airlineId);

        // Get all the flightList where airline equals to (airlineId + 1)
        defaultFlightShouldNotBeFound("airlineId.equals=" + (airlineId + 1));
    }

    private void defaultFlightFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultFlightShouldBeFound(shouldBeFound);
        defaultFlightShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultFlightShouldBeFound(String filter) throws Exception {
        restFlightMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(flight.getId().intValue())))
            .andExpect(jsonPath("$.[*].flightNumber").value(hasItem(DEFAULT_FLIGHT_NUMBER)))
            .andExpect(jsonPath("$.[*].departureAirport").value(hasItem(DEFAULT_DEPARTURE_AIRPORT)))
            .andExpect(jsonPath("$.[*].arrivalAirport").value(hasItem(DEFAULT_ARRIVAL_AIRPORT)))
            .andExpect(jsonPath("$.[*].departureTime").value(hasItem(DEFAULT_DEPARTURE_TIME.toString())))
            .andExpect(jsonPath("$.[*].arrivalTime").value(hasItem(DEFAULT_ARRIVAL_TIME.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));

        // Check, that the count call also returns 1
        restFlightMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultFlightShouldNotBeFound(String filter) throws Exception {
        restFlightMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restFlightMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingFlight() throws Exception {
        // Get the flight
        restFlightMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFlight() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the flight
        Flight updatedFlight = flightRepository.findById(flight.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFlight are not directly saved in db
        em.detach(updatedFlight);
        updatedFlight
            .flightNumber(UPDATED_FLIGHT_NUMBER)
            .departureAirport(UPDATED_DEPARTURE_AIRPORT)
            .arrivalAirport(UPDATED_ARRIVAL_AIRPORT)
            .departureTime(UPDATED_DEPARTURE_TIME)
            .arrivalTime(UPDATED_ARRIVAL_TIME)
            .status(UPDATED_STATUS);
        FlightDTO flightDTO = flightMapper.toDto(updatedFlight);

        restFlightMockMvc
            .perform(
                put(ENTITY_API_URL_ID, flightDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO))
            )
            .andExpect(status().isOk());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFlightToMatchAllProperties(updatedFlight);
    }

    @Test
    @Transactional
    void putNonExistingFlight() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flight.setId(longCount.incrementAndGet());

        // Create the Flight
        FlightDTO flightDTO = flightMapper.toDto(flight);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFlightMockMvc
            .perform(
                put(ENTITY_API_URL_ID, flightDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFlight() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flight.setId(longCount.incrementAndGet());

        // Create the Flight
        FlightDTO flightDTO = flightMapper.toDto(flight);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(flightDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFlight() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flight.setId(longCount.incrementAndGet());

        // Create the Flight
        FlightDTO flightDTO = flightMapper.toDto(flight);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFlightWithPatch() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the flight using partial update
        Flight partialUpdatedFlight = new Flight();
        partialUpdatedFlight.setId(flight.getId());

        partialUpdatedFlight.departureAirport(UPDATED_DEPARTURE_AIRPORT).arrivalTime(UPDATED_ARRIVAL_TIME).status(UPDATED_STATUS);

        restFlightMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFlight.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFlight))
            )
            .andExpect(status().isOk());

        // Validate the Flight in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFlightUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedFlight, flight), getPersistedFlight(flight));
    }

    @Test
    @Transactional
    void fullUpdateFlightWithPatch() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the flight using partial update
        Flight partialUpdatedFlight = new Flight();
        partialUpdatedFlight.setId(flight.getId());

        partialUpdatedFlight
            .flightNumber(UPDATED_FLIGHT_NUMBER)
            .departureAirport(UPDATED_DEPARTURE_AIRPORT)
            .arrivalAirport(UPDATED_ARRIVAL_AIRPORT)
            .departureTime(UPDATED_DEPARTURE_TIME)
            .arrivalTime(UPDATED_ARRIVAL_TIME)
            .status(UPDATED_STATUS);

        restFlightMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFlight.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFlight))
            )
            .andExpect(status().isOk());

        // Validate the Flight in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFlightUpdatableFieldsEquals(partialUpdatedFlight, getPersistedFlight(partialUpdatedFlight));
    }

    @Test
    @Transactional
    void patchNonExistingFlight() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flight.setId(longCount.incrementAndGet());

        // Create the Flight
        FlightDTO flightDTO = flightMapper.toDto(flight);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFlightMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, flightDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(flightDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFlight() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flight.setId(longCount.incrementAndGet());

        // Create the Flight
        FlightDTO flightDTO = flightMapper.toDto(flight);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(flightDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFlight() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flight.setId(longCount.incrementAndGet());

        // Create the Flight
        FlightDTO flightDTO = flightMapper.toDto(flight);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(flightDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Flight in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFlight() throws Exception {
        // Initialize the database
        insertedFlight = flightRepository.saveAndFlush(flight);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the flight
        restFlightMockMvc
            .perform(delete(ENTITY_API_URL_ID, flight.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return flightRepository.count();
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

    protected Flight getPersistedFlight(Flight flight) {
        return flightRepository.findById(flight.getId()).orElseThrow();
    }

    protected void assertPersistedFlightToMatchAllProperties(Flight expectedFlight) {
        assertFlightAllPropertiesEquals(expectedFlight, getPersistedFlight(expectedFlight));
    }

    protected void assertPersistedFlightToMatchUpdatableProperties(Flight expectedFlight) {
        assertFlightAllUpdatablePropertiesEquals(expectedFlight, getPersistedFlight(expectedFlight));
    }
}
