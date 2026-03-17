package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.HotelRoomAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.java.gindevp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Hotel;
import com.java.gindevp.domain.HotelRoom;
import com.java.gindevp.domain.enumeration.RoomTypeCode;
import com.java.gindevp.repository.HotelRoomRepository;
import com.java.gindevp.service.HotelRoomService;
import com.java.gindevp.service.dto.HotelRoomDTO;
import com.java.gindevp.service.mapper.HotelRoomMapper;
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
 * Integration tests for the {@link HotelRoomResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class HotelRoomResourceIT {

    private static final String DEFAULT_ROOM_CODE = "AAAAAAAAAA";
    private static final String UPDATED_ROOM_CODE = "BBBBBBBBBB";

    private static final RoomTypeCode DEFAULT_ROOM_TYPE = RoomTypeCode.STANDARD;
    private static final RoomTypeCode UPDATED_ROOM_TYPE = RoomTypeCode.DELUXE;

    private static final String DEFAULT_ROOM_NAME = "AAAAAAAAAA";
    private static final String UPDATED_ROOM_NAME = "BBBBBBBBBB";

    private static final Integer DEFAULT_MAX_GUESTS = 1;
    private static final Integer UPDATED_MAX_GUESTS = 2;
    private static final Integer SMALLER_MAX_GUESTS = 1 - 1;

    private static final String DEFAULT_AMENITIES = "AAAAAAAAAA";
    private static final String UPDATED_AMENITIES = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_PRICE_PER_NIGHT = new BigDecimal(0);
    private static final BigDecimal UPDATED_PRICE_PER_NIGHT = new BigDecimal(1);
    private static final BigDecimal SMALLER_PRICE_PER_NIGHT = new BigDecimal(0 - 1);

    private static final Integer DEFAULT_TOTAL_ROOMS = 0;
    private static final Integer UPDATED_TOTAL_ROOMS = 1;
    private static final Integer SMALLER_TOTAL_ROOMS = 0 - 1;

    private static final Integer DEFAULT_AVAILABLE_ROOMS = 0;
    private static final Integer UPDATED_AVAILABLE_ROOMS = 1;
    private static final Integer SMALLER_AVAILABLE_ROOMS = 0 - 1;

    private static final String ENTITY_API_URL = "/api/hotel-rooms";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private HotelRoomRepository hotelRoomRepository;

    @Mock
    private HotelRoomRepository hotelRoomRepositoryMock;

    @Autowired
    private HotelRoomMapper hotelRoomMapper;

    @Mock
    private HotelRoomService hotelRoomServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restHotelRoomMockMvc;

    private HotelRoom hotelRoom;

    private HotelRoom insertedHotelRoom;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HotelRoom createEntity(EntityManager em) {
        HotelRoom hotelRoom = new HotelRoom()
            .roomCode(DEFAULT_ROOM_CODE)
            .roomType(DEFAULT_ROOM_TYPE)
            .roomName(DEFAULT_ROOM_NAME)
            .maxGuests(DEFAULT_MAX_GUESTS)
            .amenities(DEFAULT_AMENITIES)
            .pricePerNight(DEFAULT_PRICE_PER_NIGHT)
            .totalRooms(DEFAULT_TOTAL_ROOMS)
            .availableRooms(DEFAULT_AVAILABLE_ROOMS);
        // Add required entity
        Hotel hotel;
        if (TestUtil.findAll(em, Hotel.class).isEmpty()) {
            hotel = HotelResourceIT.createEntity(em);
            em.persist(hotel);
            em.flush();
        } else {
            hotel = TestUtil.findAll(em, Hotel.class).get(0);
        }
        hotelRoom.setHotel(hotel);
        return hotelRoom;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static HotelRoom createUpdatedEntity(EntityManager em) {
        HotelRoom updatedHotelRoom = new HotelRoom()
            .roomCode(UPDATED_ROOM_CODE)
            .roomType(UPDATED_ROOM_TYPE)
            .roomName(UPDATED_ROOM_NAME)
            .maxGuests(UPDATED_MAX_GUESTS)
            .amenities(UPDATED_AMENITIES)
            .pricePerNight(UPDATED_PRICE_PER_NIGHT)
            .totalRooms(UPDATED_TOTAL_ROOMS)
            .availableRooms(UPDATED_AVAILABLE_ROOMS);
        // Add required entity
        Hotel hotel;
        if (TestUtil.findAll(em, Hotel.class).isEmpty()) {
            hotel = HotelResourceIT.createUpdatedEntity(em);
            em.persist(hotel);
            em.flush();
        } else {
            hotel = TestUtil.findAll(em, Hotel.class).get(0);
        }
        updatedHotelRoom.setHotel(hotel);
        return updatedHotelRoom;
    }

    @BeforeEach
    public void initTest() {
        hotelRoom = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedHotelRoom != null) {
            hotelRoomRepository.delete(insertedHotelRoom);
            insertedHotelRoom = null;
        }
    }

    @Test
    @Transactional
    void createHotelRoom() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the HotelRoom
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);
        var returnedHotelRoomDTO = om.readValue(
            restHotelRoomMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            HotelRoomDTO.class
        );

        // Validate the HotelRoom in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedHotelRoom = hotelRoomMapper.toEntity(returnedHotelRoomDTO);
        assertHotelRoomUpdatableFieldsEquals(returnedHotelRoom, getPersistedHotelRoom(returnedHotelRoom));

        insertedHotelRoom = returnedHotelRoom;
    }

    @Test
    @Transactional
    void createHotelRoomWithExistingId() throws Exception {
        // Create the HotelRoom with an existing ID
        hotelRoom.setId(1L);
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restHotelRoomMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isBadRequest());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkRoomTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotelRoom.setRoomType(null);

        // Create the HotelRoom, which fails.
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        restHotelRoomMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkRoomNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotelRoom.setRoomName(null);

        // Create the HotelRoom, which fails.
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        restHotelRoomMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMaxGuestsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotelRoom.setMaxGuests(null);

        // Create the HotelRoom, which fails.
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        restHotelRoomMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPricePerNightIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotelRoom.setPricePerNight(null);

        // Create the HotelRoom, which fails.
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        restHotelRoomMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTotalRoomsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotelRoom.setTotalRooms(null);

        // Create the HotelRoom, which fails.
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        restHotelRoomMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAvailableRoomsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        hotelRoom.setAvailableRooms(null);

        // Create the HotelRoom, which fails.
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        restHotelRoomMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllHotelRooms() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList
        restHotelRoomMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(hotelRoom.getId().intValue())))
            .andExpect(jsonPath("$.[*].roomCode").value(hasItem(DEFAULT_ROOM_CODE)))
            .andExpect(jsonPath("$.[*].roomType").value(hasItem(DEFAULT_ROOM_TYPE.toString())))
            .andExpect(jsonPath("$.[*].roomName").value(hasItem(DEFAULT_ROOM_NAME)))
            .andExpect(jsonPath("$.[*].maxGuests").value(hasItem(DEFAULT_MAX_GUESTS)))
            .andExpect(jsonPath("$.[*].amenities").value(hasItem(DEFAULT_AMENITIES)))
            .andExpect(jsonPath("$.[*].pricePerNight").value(hasItem(sameNumber(DEFAULT_PRICE_PER_NIGHT))))
            .andExpect(jsonPath("$.[*].totalRooms").value(hasItem(DEFAULT_TOTAL_ROOMS)))
            .andExpect(jsonPath("$.[*].availableRooms").value(hasItem(DEFAULT_AVAILABLE_ROOMS)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotelRoomsWithEagerRelationshipsIsEnabled() throws Exception {
        when(hotelRoomServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotelRoomMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(hotelRoomServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllHotelRoomsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(hotelRoomServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restHotelRoomMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(hotelRoomRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getHotelRoom() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get the hotelRoom
        restHotelRoomMockMvc
            .perform(get(ENTITY_API_URL_ID, hotelRoom.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(hotelRoom.getId().intValue()))
            .andExpect(jsonPath("$.roomCode").value(DEFAULT_ROOM_CODE))
            .andExpect(jsonPath("$.roomType").value(DEFAULT_ROOM_TYPE.toString()))
            .andExpect(jsonPath("$.roomName").value(DEFAULT_ROOM_NAME))
            .andExpect(jsonPath("$.maxGuests").value(DEFAULT_MAX_GUESTS))
            .andExpect(jsonPath("$.amenities").value(DEFAULT_AMENITIES))
            .andExpect(jsonPath("$.pricePerNight").value(sameNumber(DEFAULT_PRICE_PER_NIGHT)))
            .andExpect(jsonPath("$.totalRooms").value(DEFAULT_TOTAL_ROOMS))
            .andExpect(jsonPath("$.availableRooms").value(DEFAULT_AVAILABLE_ROOMS));
    }

    @Test
    @Transactional
    void getHotelRoomsByIdFiltering() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        Long id = hotelRoom.getId();

        defaultHotelRoomFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultHotelRoomFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultHotelRoomFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomCode equals to
        defaultHotelRoomFiltering("roomCode.equals=" + DEFAULT_ROOM_CODE, "roomCode.equals=" + UPDATED_ROOM_CODE);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomCode in
        defaultHotelRoomFiltering("roomCode.in=" + DEFAULT_ROOM_CODE + "," + UPDATED_ROOM_CODE, "roomCode.in=" + UPDATED_ROOM_CODE);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomCode is not null
        defaultHotelRoomFiltering("roomCode.specified=true", "roomCode.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomCode contains
        defaultHotelRoomFiltering("roomCode.contains=" + DEFAULT_ROOM_CODE, "roomCode.contains=" + UPDATED_ROOM_CODE);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomCode does not contain
        defaultHotelRoomFiltering("roomCode.doesNotContain=" + UPDATED_ROOM_CODE, "roomCode.doesNotContain=" + DEFAULT_ROOM_CODE);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomType equals to
        defaultHotelRoomFiltering("roomType.equals=" + DEFAULT_ROOM_TYPE, "roomType.equals=" + UPDATED_ROOM_TYPE);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomType in
        defaultHotelRoomFiltering("roomType.in=" + DEFAULT_ROOM_TYPE + "," + UPDATED_ROOM_TYPE, "roomType.in=" + UPDATED_ROOM_TYPE);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomType is not null
        defaultHotelRoomFiltering("roomType.specified=true", "roomType.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomName equals to
        defaultHotelRoomFiltering("roomName.equals=" + DEFAULT_ROOM_NAME, "roomName.equals=" + UPDATED_ROOM_NAME);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomName in
        defaultHotelRoomFiltering("roomName.in=" + DEFAULT_ROOM_NAME + "," + UPDATED_ROOM_NAME, "roomName.in=" + UPDATED_ROOM_NAME);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomName is not null
        defaultHotelRoomFiltering("roomName.specified=true", "roomName.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomNameContainsSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomName contains
        defaultHotelRoomFiltering("roomName.contains=" + DEFAULT_ROOM_NAME, "roomName.contains=" + UPDATED_ROOM_NAME);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByRoomNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where roomName does not contain
        defaultHotelRoomFiltering("roomName.doesNotContain=" + UPDATED_ROOM_NAME, "roomName.doesNotContain=" + DEFAULT_ROOM_NAME);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByMaxGuestsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where maxGuests equals to
        defaultHotelRoomFiltering("maxGuests.equals=" + DEFAULT_MAX_GUESTS, "maxGuests.equals=" + UPDATED_MAX_GUESTS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByMaxGuestsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where maxGuests in
        defaultHotelRoomFiltering("maxGuests.in=" + DEFAULT_MAX_GUESTS + "," + UPDATED_MAX_GUESTS, "maxGuests.in=" + UPDATED_MAX_GUESTS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByMaxGuestsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where maxGuests is not null
        defaultHotelRoomFiltering("maxGuests.specified=true", "maxGuests.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelRoomsByMaxGuestsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where maxGuests is greater than or equal to
        defaultHotelRoomFiltering(
            "maxGuests.greaterThanOrEqual=" + DEFAULT_MAX_GUESTS,
            "maxGuests.greaterThanOrEqual=" + UPDATED_MAX_GUESTS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByMaxGuestsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where maxGuests is less than or equal to
        defaultHotelRoomFiltering("maxGuests.lessThanOrEqual=" + DEFAULT_MAX_GUESTS, "maxGuests.lessThanOrEqual=" + SMALLER_MAX_GUESTS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByMaxGuestsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where maxGuests is less than
        defaultHotelRoomFiltering("maxGuests.lessThan=" + UPDATED_MAX_GUESTS, "maxGuests.lessThan=" + DEFAULT_MAX_GUESTS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByMaxGuestsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where maxGuests is greater than
        defaultHotelRoomFiltering("maxGuests.greaterThan=" + SMALLER_MAX_GUESTS, "maxGuests.greaterThan=" + DEFAULT_MAX_GUESTS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByPricePerNightIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where pricePerNight equals to
        defaultHotelRoomFiltering("pricePerNight.equals=" + DEFAULT_PRICE_PER_NIGHT, "pricePerNight.equals=" + UPDATED_PRICE_PER_NIGHT);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByPricePerNightIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where pricePerNight in
        defaultHotelRoomFiltering(
            "pricePerNight.in=" + DEFAULT_PRICE_PER_NIGHT + "," + UPDATED_PRICE_PER_NIGHT,
            "pricePerNight.in=" + UPDATED_PRICE_PER_NIGHT
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByPricePerNightIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where pricePerNight is not null
        defaultHotelRoomFiltering("pricePerNight.specified=true", "pricePerNight.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelRoomsByPricePerNightIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where pricePerNight is greater than or equal to
        defaultHotelRoomFiltering(
            "pricePerNight.greaterThanOrEqual=" + DEFAULT_PRICE_PER_NIGHT,
            "pricePerNight.greaterThanOrEqual=" + UPDATED_PRICE_PER_NIGHT
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByPricePerNightIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where pricePerNight is less than or equal to
        defaultHotelRoomFiltering(
            "pricePerNight.lessThanOrEqual=" + DEFAULT_PRICE_PER_NIGHT,
            "pricePerNight.lessThanOrEqual=" + SMALLER_PRICE_PER_NIGHT
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByPricePerNightIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where pricePerNight is less than
        defaultHotelRoomFiltering("pricePerNight.lessThan=" + UPDATED_PRICE_PER_NIGHT, "pricePerNight.lessThan=" + DEFAULT_PRICE_PER_NIGHT);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByPricePerNightIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where pricePerNight is greater than
        defaultHotelRoomFiltering(
            "pricePerNight.greaterThan=" + SMALLER_PRICE_PER_NIGHT,
            "pricePerNight.greaterThan=" + DEFAULT_PRICE_PER_NIGHT
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByTotalRoomsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where totalRooms equals to
        defaultHotelRoomFiltering("totalRooms.equals=" + DEFAULT_TOTAL_ROOMS, "totalRooms.equals=" + UPDATED_TOTAL_ROOMS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByTotalRoomsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where totalRooms in
        defaultHotelRoomFiltering(
            "totalRooms.in=" + DEFAULT_TOTAL_ROOMS + "," + UPDATED_TOTAL_ROOMS,
            "totalRooms.in=" + UPDATED_TOTAL_ROOMS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByTotalRoomsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where totalRooms is not null
        defaultHotelRoomFiltering("totalRooms.specified=true", "totalRooms.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelRoomsByTotalRoomsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where totalRooms is greater than or equal to
        defaultHotelRoomFiltering(
            "totalRooms.greaterThanOrEqual=" + DEFAULT_TOTAL_ROOMS,
            "totalRooms.greaterThanOrEqual=" + UPDATED_TOTAL_ROOMS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByTotalRoomsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where totalRooms is less than or equal to
        defaultHotelRoomFiltering("totalRooms.lessThanOrEqual=" + DEFAULT_TOTAL_ROOMS, "totalRooms.lessThanOrEqual=" + SMALLER_TOTAL_ROOMS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByTotalRoomsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where totalRooms is less than
        defaultHotelRoomFiltering("totalRooms.lessThan=" + UPDATED_TOTAL_ROOMS, "totalRooms.lessThan=" + DEFAULT_TOTAL_ROOMS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByTotalRoomsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where totalRooms is greater than
        defaultHotelRoomFiltering("totalRooms.greaterThan=" + SMALLER_TOTAL_ROOMS, "totalRooms.greaterThan=" + DEFAULT_TOTAL_ROOMS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByAvailableRoomsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where availableRooms equals to
        defaultHotelRoomFiltering("availableRooms.equals=" + DEFAULT_AVAILABLE_ROOMS, "availableRooms.equals=" + UPDATED_AVAILABLE_ROOMS);
    }

    @Test
    @Transactional
    void getAllHotelRoomsByAvailableRoomsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where availableRooms in
        defaultHotelRoomFiltering(
            "availableRooms.in=" + DEFAULT_AVAILABLE_ROOMS + "," + UPDATED_AVAILABLE_ROOMS,
            "availableRooms.in=" + UPDATED_AVAILABLE_ROOMS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByAvailableRoomsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where availableRooms is not null
        defaultHotelRoomFiltering("availableRooms.specified=true", "availableRooms.specified=false");
    }

    @Test
    @Transactional
    void getAllHotelRoomsByAvailableRoomsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where availableRooms is greater than or equal to
        defaultHotelRoomFiltering(
            "availableRooms.greaterThanOrEqual=" + DEFAULT_AVAILABLE_ROOMS,
            "availableRooms.greaterThanOrEqual=" + UPDATED_AVAILABLE_ROOMS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByAvailableRoomsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where availableRooms is less than or equal to
        defaultHotelRoomFiltering(
            "availableRooms.lessThanOrEqual=" + DEFAULT_AVAILABLE_ROOMS,
            "availableRooms.lessThanOrEqual=" + SMALLER_AVAILABLE_ROOMS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByAvailableRoomsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where availableRooms is less than
        defaultHotelRoomFiltering(
            "availableRooms.lessThan=" + UPDATED_AVAILABLE_ROOMS,
            "availableRooms.lessThan=" + DEFAULT_AVAILABLE_ROOMS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByAvailableRoomsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        // Get all the hotelRoomList where availableRooms is greater than
        defaultHotelRoomFiltering(
            "availableRooms.greaterThan=" + SMALLER_AVAILABLE_ROOMS,
            "availableRooms.greaterThan=" + DEFAULT_AVAILABLE_ROOMS
        );
    }

    @Test
    @Transactional
    void getAllHotelRoomsByHotelIsEqualToSomething() throws Exception {
        Hotel hotel;
        if (TestUtil.findAll(em, Hotel.class).isEmpty()) {
            hotelRoomRepository.saveAndFlush(hotelRoom);
            hotel = HotelResourceIT.createEntity(em);
        } else {
            hotel = TestUtil.findAll(em, Hotel.class).get(0);
        }
        em.persist(hotel);
        em.flush();
        hotelRoom.setHotel(hotel);
        hotelRoomRepository.saveAndFlush(hotelRoom);
        Long hotelId = hotel.getId();
        // Get all the hotelRoomList where hotel equals to hotelId
        defaultHotelRoomShouldBeFound("hotelId.equals=" + hotelId);

        // Get all the hotelRoomList where hotel equals to (hotelId + 1)
        defaultHotelRoomShouldNotBeFound("hotelId.equals=" + (hotelId + 1));
    }

    private void defaultHotelRoomFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultHotelRoomShouldBeFound(shouldBeFound);
        defaultHotelRoomShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultHotelRoomShouldBeFound(String filter) throws Exception {
        restHotelRoomMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(hotelRoom.getId().intValue())))
            .andExpect(jsonPath("$.[*].roomCode").value(hasItem(DEFAULT_ROOM_CODE)))
            .andExpect(jsonPath("$.[*].roomType").value(hasItem(DEFAULT_ROOM_TYPE.toString())))
            .andExpect(jsonPath("$.[*].roomName").value(hasItem(DEFAULT_ROOM_NAME)))
            .andExpect(jsonPath("$.[*].maxGuests").value(hasItem(DEFAULT_MAX_GUESTS)))
            .andExpect(jsonPath("$.[*].amenities").value(hasItem(DEFAULT_AMENITIES)))
            .andExpect(jsonPath("$.[*].pricePerNight").value(hasItem(sameNumber(DEFAULT_PRICE_PER_NIGHT))))
            .andExpect(jsonPath("$.[*].totalRooms").value(hasItem(DEFAULT_TOTAL_ROOMS)))
            .andExpect(jsonPath("$.[*].availableRooms").value(hasItem(DEFAULT_AVAILABLE_ROOMS)));

        // Check, that the count call also returns 1
        restHotelRoomMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultHotelRoomShouldNotBeFound(String filter) throws Exception {
        restHotelRoomMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restHotelRoomMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingHotelRoom() throws Exception {
        // Get the hotelRoom
        restHotelRoomMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingHotelRoom() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotelRoom
        HotelRoom updatedHotelRoom = hotelRoomRepository.findById(hotelRoom.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedHotelRoom are not directly saved in db
        em.detach(updatedHotelRoom);
        updatedHotelRoom
            .roomCode(UPDATED_ROOM_CODE)
            .roomType(UPDATED_ROOM_TYPE)
            .roomName(UPDATED_ROOM_NAME)
            .maxGuests(UPDATED_MAX_GUESTS)
            .amenities(UPDATED_AMENITIES)
            .pricePerNight(UPDATED_PRICE_PER_NIGHT)
            .totalRooms(UPDATED_TOTAL_ROOMS)
            .availableRooms(UPDATED_AVAILABLE_ROOMS);
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(updatedHotelRoom);

        restHotelRoomMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotelRoomDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotelRoomDTO))
            )
            .andExpect(status().isOk());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedHotelRoomToMatchAllProperties(updatedHotelRoom);
    }

    @Test
    @Transactional
    void putNonExistingHotelRoom() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelRoom.setId(longCount.incrementAndGet());

        // Create the HotelRoom
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotelRoomMockMvc
            .perform(
                put(ENTITY_API_URL_ID, hotelRoomDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotelRoomDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchHotelRoom() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelRoom.setId(longCount.incrementAndGet());

        // Create the HotelRoom
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelRoomMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(hotelRoomDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamHotelRoom() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelRoom.setId(longCount.incrementAndGet());

        // Create the HotelRoom
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelRoomMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateHotelRoomWithPatch() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotelRoom using partial update
        HotelRoom partialUpdatedHotelRoom = new HotelRoom();
        partialUpdatedHotelRoom.setId(hotelRoom.getId());

        partialUpdatedHotelRoom.roomType(UPDATED_ROOM_TYPE).roomName(UPDATED_ROOM_NAME).pricePerNight(UPDATED_PRICE_PER_NIGHT);

        restHotelRoomMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotelRoom.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotelRoom))
            )
            .andExpect(status().isOk());

        // Validate the HotelRoom in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotelRoomUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedHotelRoom, hotelRoom),
            getPersistedHotelRoom(hotelRoom)
        );
    }

    @Test
    @Transactional
    void fullUpdateHotelRoomWithPatch() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the hotelRoom using partial update
        HotelRoom partialUpdatedHotelRoom = new HotelRoom();
        partialUpdatedHotelRoom.setId(hotelRoom.getId());

        partialUpdatedHotelRoom
            .roomCode(UPDATED_ROOM_CODE)
            .roomType(UPDATED_ROOM_TYPE)
            .roomName(UPDATED_ROOM_NAME)
            .maxGuests(UPDATED_MAX_GUESTS)
            .amenities(UPDATED_AMENITIES)
            .pricePerNight(UPDATED_PRICE_PER_NIGHT)
            .totalRooms(UPDATED_TOTAL_ROOMS)
            .availableRooms(UPDATED_AVAILABLE_ROOMS);

        restHotelRoomMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedHotelRoom.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedHotelRoom))
            )
            .andExpect(status().isOk());

        // Validate the HotelRoom in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertHotelRoomUpdatableFieldsEquals(partialUpdatedHotelRoom, getPersistedHotelRoom(partialUpdatedHotelRoom));
    }

    @Test
    @Transactional
    void patchNonExistingHotelRoom() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelRoom.setId(longCount.incrementAndGet());

        // Create the HotelRoom
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restHotelRoomMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, hotelRoomDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotelRoomDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchHotelRoom() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelRoom.setId(longCount.incrementAndGet());

        // Create the HotelRoom
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelRoomMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(hotelRoomDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamHotelRoom() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        hotelRoom.setId(longCount.incrementAndGet());

        // Create the HotelRoom
        HotelRoomDTO hotelRoomDTO = hotelRoomMapper.toDto(hotelRoom);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restHotelRoomMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(hotelRoomDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the HotelRoom in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteHotelRoom() throws Exception {
        // Initialize the database
        insertedHotelRoom = hotelRoomRepository.saveAndFlush(hotelRoom);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the hotelRoom
        restHotelRoomMockMvc
            .perform(delete(ENTITY_API_URL_ID, hotelRoom.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return hotelRoomRepository.count();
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

    protected HotelRoom getPersistedHotelRoom(HotelRoom hotelRoom) {
        return hotelRoomRepository.findById(hotelRoom.getId()).orElseThrow();
    }

    protected void assertPersistedHotelRoomToMatchAllProperties(HotelRoom expectedHotelRoom) {
        assertHotelRoomAllPropertiesEquals(expectedHotelRoom, getPersistedHotelRoom(expectedHotelRoom));
    }

    protected void assertPersistedHotelRoomToMatchUpdatableProperties(HotelRoom expectedHotelRoom) {
        assertHotelRoomAllUpdatablePropertiesEquals(expectedHotelRoom, getPersistedHotelRoom(expectedHotelRoom));
    }
}
