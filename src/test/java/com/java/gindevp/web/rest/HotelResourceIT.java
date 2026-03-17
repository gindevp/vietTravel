package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.HotelAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Hotel;
import com.java.gindevp.domain.enumeration.HotelStatus;
import com.java.gindevp.repository.HotelRepository;
import com.java.gindevp.service.HotelService;
import com.java.gindevp.service.dto.HotelDTO;
import com.java.gindevp.service.mapper.HotelMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link HotelResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class HotelResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_CITY = "AAAAAAAAAA";
    private static final String UPDATED_CITY = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final Integer DEFAULT_STAR_RATING = 1;
    private static final Integer UPDATED_STAR_RATING = 2;
    private static final Integer SMALLER_STAR_RATING = 1 - 1;

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final HotelStatus DEFAULT_STATUS = HotelStatus.ACTIVE;
    private static final HotelStatus UPDATED_STATUS = HotelStatus.INACTIVE;

    private static final String ENTITY_API_URL = "/api/hotels";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HotelRepository hotelRepository;

    @Mock
    private HotelRepository hotelRepositoryMock;

    @Autowired
    private HotelMapper hotelMapper;

    @Mock
    private HotelService hotelServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHotelMockMvc;

    private Hotel hotel;

    private Hotel insertedHotel;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Hotel createEntity(EntityManager em) {
        Hotel hotel = new Hotel()
            .code(DEFAULT_CODE)
            .name(DEFAULT_NAME)
            .city(DEFAULT_CITY)
            .address(DEFAULT_ADDRESS)
            .starRating(DEFAULT_STAR_RATING)
            .description(DEFAULT_DESCRIPTION)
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
        hotel.setAgency(agency);
        return hotel;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Hotel createUpdatedEntity(EntityManager em) {
        Hotel updatedHotel = new Hotel()
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .city(UPDATED_CITY)
            .address(UPDATED_ADDRESS)
            .starRating(UPDATED_STAR_RATING)
            .description(UPDATED_DESCRIPTION)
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
        updatedHotel.setAgency(agency);
        return updatedHotel;
    }

    @BeforeEach
    public void initTest() {
        hotel = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedHotel != null) {
            hotelRepository.delete(insertedHotel);
            insertedHotel = null;
        }
    }

    @Test
    @Transactional
    void createHotel() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Hotel
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);
        var returnedHotelDTO = om.readValue(
            restHotelMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HotelDTO.class
        );

        // Validate the Hotel in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHotel = hotelMapper.toEntity(returnedHotelDTO);
        assertHotelUpdatableFieldsEquals(returnedHotel, getPersistedHotel(returnedHotel));

        insertedHotel = returnedHotel;
    }

    @Test
    @Transactional
    void createHotelWithExistingId() throws Exception {
        // Create the Hotel with an existing ID
        hotel.setId(1L);
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHotelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotel.setName(null);

        // Create the Hotel, which fails.
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        restHotelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkCityIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotel.setCity(null);

        // Create the Hotel, which fails.
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        restHotelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAddressIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotel.setAddress(null);

        // Create the Hotel, which fails.
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        restHotelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStarRatingIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotel.setStarRating(null);

        // Create the Hotel, which fails.
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        restHotelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotel.setStatus(null);

        // Create the Hotel, which fails.
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        restHotelMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHotels() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList
        restHotelMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(hotel.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].city").value(hasItem(DEFAULT_CITY)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].starRating").value(hasItem(DEFAULT_STAR_RATING)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotelsWithEagerRelationshipsIsEnabled() throws Exception {
        when(hotelServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotelMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(hotelServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotelsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(hotelServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotelMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(hotelRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHotel() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get the hotel
        restHotelMockMvc
            .perform(get(ENTITY_API_URL_ID, hotel.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(hotel.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.city").value(DEFAULT_CITY))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.starRating").value(DEFAULT_STAR_RATING))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()));
    }

    @Test
    @Transactional
    void getHotelsByIdFiltering() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        Long id = hotel.getId();

        defaultHotelFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultHotelFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultHotelFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllHotelsByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where code equals to
        defaultHotelFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllHotelsByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where code in
        defaultHotelFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllHotelsByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where code is not null
        defaultHotelFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelsByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where code contains
        defaultHotelFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllHotelsByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where code does not contain
        defaultHotelFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllHotelsByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where name equals to
        defaultHotelFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllHotelsByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where name in
        defaultHotelFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllHotelsByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where name is not null
        defaultHotelFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelsByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where name contains
        defaultHotelFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllHotelsByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where name does not contain
        defaultHotelFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllHotelsByCityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where city equals to
        defaultHotelFiltering("city.equals=" + DEFAULT_CITY, "city.equals=" + UPDATED_CITY);
    }

    @Test
    @Transactional
    void getAllHotelsByCityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where city in
        defaultHotelFiltering("city.in=" + DEFAULT_CITY + "," + UPDATED_CITY, "city.in=" + UPDATED_CITY);
    }

    @Test
    @Transactional
    void getAllHotelsByCityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where city is not null
        defaultHotelFiltering("city.specified=true", "city.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelsByCityContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where city contains
        defaultHotelFiltering("city.contains=" + DEFAULT_CITY, "city.contains=" + UPDATED_CITY);
    }

    @Test
    @Transactional
    void getAllHotelsByCityNotContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where city does not contain
        defaultHotelFiltering("city.doesNotContain=" + UPDATED_CITY, "city.doesNotContain=" + DEFAULT_CITY);
    }

    @Test
    @Transactional
    void getAllHotelsByAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where address equals to
        defaultHotelFiltering("address.equals=" + DEFAULT_ADDRESS, "address.equals=" + UPDATED_ADDRESS);
    }

    @Test
    @Transactional
    void getAllHotelsByAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where address in
        defaultHotelFiltering("address.in=" + DEFAULT_ADDRESS + "," + UPDATED_ADDRESS, "address.in=" + UPDATED_ADDRESS);
    }

    @Test
    @Transactional
    void getAllHotelsByAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where address is not null
        defaultHotelFiltering("address.specified=true", "address.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelsByAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where address contains
        defaultHotelFiltering("address.contains=" + DEFAULT_ADDRESS, "address.contains=" + UPDATED_ADDRESS);
    }

    @Test
    @Transactional
    void getAllHotelsByAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where address does not contain
        defaultHotelFiltering("address.doesNotContain=" + UPDATED_ADDRESS, "address.doesNotContain=" + DEFAULT_ADDRESS);
    }

    @Test
    @Transactional
    void getAllHotelsByStarRatingIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where starRating equals to
        defaultHotelFiltering("starRating.equals=" + DEFAULT_STAR_RATING, "starRating.equals=" + UPDATED_STAR_RATING);
    }

    @Test
    @Transactional
    void getAllHotelsByStarRatingIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where starRating in
        defaultHotelFiltering("starRating.in=" + DEFAULT_STAR_RATING + "," + UPDATED_STAR_RATING, "starRating.in=" + UPDATED_STAR_RATING);
    }

    @Test
    @Transactional
    void getAllHotelsByStarRatingIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where starRating is not null
        defaultHotelFiltering("starRating.specified=true", "starRating.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelsByStarRatingIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where starRating is greater than or equal to
        defaultHotelFiltering(
            "starRating.greaterThanOrEqual=" + DEFAULT_STAR_RATING,
            "starRating.greaterThanOrEqual=" + (DEFAULT_STAR_RATING + 1)
        );
    }

    @Test
    @Transactional
    void getAllHotelsByStarRatingIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where starRating is less than or equal to
        defaultHotelFiltering("starRating.lessThanOrEqual=" + DEFAULT_STAR_RATING, "starRating.lessThanOrEqual=" + SMALLER_STAR_RATING);
    }

    @Test
    @Transactional
    void getAllHotelsByStarRatingIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where starRating is less than
        defaultHotelFiltering("starRating.lessThan=" + (DEFAULT_STAR_RATING + 1), "starRating.lessThan=" + DEFAULT_STAR_RATING);
    }

    @Test
    @Transactional
    void getAllHotelsByStarRatingIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where starRating is greater than
        defaultHotelFiltering("starRating.greaterThan=" + SMALLER_STAR_RATING, "starRating.greaterThan=" + DEFAULT_STAR_RATING);
    }

    @Test
    @Transactional
    void getAllHotelsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where status equals to
        defaultHotelFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllHotelsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where status in
        defaultHotelFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllHotelsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        // Get all the hotelList where status is not null
        defaultHotelFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelsByAgencyIsEqualToSomething() throws Exception {
        Agency agency;
        if (TestUtil.findAll(em, Agency.class).isEmpty()) {
            hotelRepository.saveAndFlush(hotel);
            agency = AgencyResourceIT.createEntity(em);
        } else {
            agency = TestUtil.findAll(em, Agency.class).get(0);
        }
        em.persist(agency);
        em.flush();
        hotel.setAgency(agency);
        hotelRepository.saveAndFlush(hotel);
        Long agencyId = agency.getId();
        // Get all the hotelList where agency equals to agencyId
        defaultHotelShouldBeFound("agencyId.equals=" + agencyId);

        // Get all the hotelList where agency equals to (agencyId + 1)
        defaultHotelShouldNotBeFound("agencyId.equals=" + (agencyId + 1));
    }

    private void defaultHotelFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultHotelShouldBeFound(shouldBeFound);
        defaultHotelShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultHotelShouldBeFound(String filter) throws Exception {
        restHotelMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(hotel.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].city").value(hasItem(DEFAULT_CITY)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].starRating").value(hasItem(DEFAULT_STAR_RATING)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));

        // Check, that the count call also returns 1
        restHotelMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultHotelShouldNotBeFound(String filter) throws Exception {
        restHotelMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restHotelMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingHotel() throws Exception {
        // Get the hotel
        restHotelMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHotel() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotel
        Hotel updatedHotel = hotelRepository.findById(hotel.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHotel are not directly saved in db
        em.detach(updatedHotel);
        updatedHotel
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .city(UPDATED_CITY)
            .address(UPDATED_ADDRESS)
            .starRating(UPDATED_STAR_RATING)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS);
        HotelDTO hotelDTO = hotelMapper.toDto(updatedHotel);

        restHotelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotelDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO))
            )
            .andExpect(status().isOk());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHotelToMatchAllProperties(updatedHotel);
    }

    @Test
    @Transactional
    void putNonExistingHotel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotel.setId(longCount.incrementAndGet());

        // Create the Hotel
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotelDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHotel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotel.setId(longCount.incrementAndGet());

        // Create the Hotel
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHotel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotel.setId(longCount.incrementAndGet());

        // Create the Hotel
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHotelWithPatch() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotel using partial update
        Hotel partialUpdatedHotel = new Hotel();
        partialUpdatedHotel.setId(hotel.getId());

        partialUpdatedHotel
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .starRating(UPDATED_STAR_RATING)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS);

        restHotelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotel.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotel))
            )
            .andExpect(status().isOk());

        // Validate the Hotel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotelUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedHotel, hotel), getPersistedHotel(hotel));
    }

    @Test
    @Transactional
    void fullUpdateHotelWithPatch() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotel using partial update
        Hotel partialUpdatedHotel = new Hotel();
        partialUpdatedHotel.setId(hotel.getId());

        partialUpdatedHotel
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .city(UPDATED_CITY)
            .address(UPDATED_ADDRESS)
            .starRating(UPDATED_STAR_RATING)
            .description(UPDATED_DESCRIPTION)
            .status(UPDATED_STATUS);

        restHotelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotel.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotel))
            )
            .andExpect(status().isOk());

        // Validate the Hotel in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotelUpdatableFieldsEquals(partialUpdatedHotel, getPersistedHotel(partialUpdatedHotel));
    }

    @Test
    @Transactional
    void patchNonExistingHotel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotel.setId(longCount.incrementAndGet());

        // Create the Hotel
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, hotelDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHotel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotel.setId(longCount.incrementAndGet());

        // Create the Hotel
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotelDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHotel() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotel.setId(longCount.incrementAndGet());

        // Create the Hotel
        HotelDTO hotelDTO = hotelMapper.toDto(hotel);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(hotelDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Hotel in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHotel() throws Exception {
        // Initialize the database
        insertedHotel = hotelRepository.saveAndFlush(hotel);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the hotel
        restHotelMockMvc
            .perform(delete(ENTITY_API_URL_ID, hotel.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return hotelRepository.count();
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

    protected Hotel getPersistedHotel(Hotel hotel) {
        return hotelRepository.findById(hotel.getId()).orElseThrow();
    }

    protected void assertPersistedHotelToMatchAllProperties(Hotel expectedHotel) {
        assertHotelAllPropertiesEquals(expectedHotel, getPersistedHotel(expectedHotel));
    }

    protected void assertPersistedHotelToMatchUpdatableProperties(Hotel expectedHotel) {
        assertHotelAllUpdatablePropertiesEquals(expectedHotel, getPersistedHotel(expectedHotel));
    }
}
