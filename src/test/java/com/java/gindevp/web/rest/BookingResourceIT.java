package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.BookingAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.java.gindevp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Booking;
import com.java.gindevp.domain.DepartureFlightOption;
import com.java.gindevp.domain.DepartureRoomOption;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.domain.User;
import com.java.gindevp.domain.enumeration.BookingStatus;
import com.java.gindevp.repository.BookingRepository;
import com.java.gindevp.repository.UserRepository;
import com.java.gindevp.service.BookingService;
import com.java.gindevp.service.dto.BookingDTO;
import com.java.gindevp.service.mapper.BookingMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link BookingResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class BookingResourceIT {

    private static final String DEFAULT_BOOKING_CODE = "AAAAAAAAAA";
    private static final String UPDATED_BOOKING_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_CONTACT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_CONTACT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_CONTACT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_CONTACT_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_CONTACT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_CONTACT_PHONE = "BBBBBBBBBB";

    private static final Integer DEFAULT_ADULTS = 0;
    private static final Integer UPDATED_ADULTS = 1;
    private static final Integer SMALLER_ADULTS = 0 - 1;

    private static final Integer DEFAULT_CHILDREN = 0;
    private static final Integer UPDATED_CHILDREN = 1;
    private static final Integer SMALLER_CHILDREN = 0 - 1;

    private static final Integer DEFAULT_INFANTS = 0;
    private static final Integer UPDATED_INFANTS = 1;
    private static final Integer SMALLER_INFANTS = 0 - 1;

    private static final Integer DEFAULT_TOTAL_GUESTS = 1;
    private static final Integer UPDATED_TOTAL_GUESTS = 2;
    private static final Integer SMALLER_TOTAL_GUESTS = 1 - 1;

    private static final BigDecimal DEFAULT_SUB_TOTAL = new BigDecimal(0);
    private static final BigDecimal UPDATED_SUB_TOTAL = new BigDecimal(1);
    private static final BigDecimal SMALLER_SUB_TOTAL = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_FLIGHT_SURCHARGE = new BigDecimal(0);
    private static final BigDecimal UPDATED_FLIGHT_SURCHARGE = new BigDecimal(1);
    private static final BigDecimal SMALLER_FLIGHT_SURCHARGE = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_HOTEL_SURCHARGE = new BigDecimal(0);
    private static final BigDecimal UPDATED_HOTEL_SURCHARGE = new BigDecimal(1);
    private static final BigDecimal SMALLER_HOTEL_SURCHARGE = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_DISCOUNT_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_DISCOUNT_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_DISCOUNT_AMOUNT = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_TOTAL_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_TOTAL_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_TOTAL_AMOUNT = new BigDecimal(0 - 1);

    private static final String DEFAULT_SPECIAL_REQUEST = "AAAAAAAAAA";
    private static final String UPDATED_SPECIAL_REQUEST = "BBBBBBBBBB";

    private static final Instant DEFAULT_EXPIRES_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EXPIRES_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final BookingStatus DEFAULT_STATUS = BookingStatus.PENDING_PAYMENT;
    private static final BookingStatus UPDATED_STATUS = BookingStatus.PAID;

    private static final String ENTITY_API_URL = "/api/bookings";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private BookingRepository bookingRepositoryMock;

    @Autowired
    private BookingMapper bookingMapper;

    @Mock
    private BookingService bookingServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restBookingMockMvc;

    private Booking booking;

    private Booking insertedBooking;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Booking createEntity(EntityManager em) {
        Booking booking = new Booking()
            .bookingCode(DEFAULT_BOOKING_CODE)
            .contactName(DEFAULT_CONTACT_NAME)
            .contactEmail(DEFAULT_CONTACT_EMAIL)
            .contactPhone(DEFAULT_CONTACT_PHONE)
            .adults(DEFAULT_ADULTS)
            .children(DEFAULT_CHILDREN)
            .infants(DEFAULT_INFANTS)
            .totalGuests(DEFAULT_TOTAL_GUESTS)
            .subTotal(DEFAULT_SUB_TOTAL)
            .flightSurcharge(DEFAULT_FLIGHT_SURCHARGE)
            .hotelSurcharge(DEFAULT_HOTEL_SURCHARGE)
            .discountAmount(DEFAULT_DISCOUNT_AMOUNT)
            .totalAmount(DEFAULT_TOTAL_AMOUNT)
            .specialRequest(DEFAULT_SPECIAL_REQUEST)
            .expiresAt(DEFAULT_EXPIRES_AT)
            .status(DEFAULT_STATUS);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        booking.setCustomer(user);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        booking.setTour(tour);
        // Add required entity
        TourDeparture tourDeparture;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            tourDeparture = TourDepartureResourceIT.createEntity(em);
            em.persist(tourDeparture);
            em.flush();
        } else {
            tourDeparture = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        booking.setDeparture(tourDeparture);
        return booking;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Booking createUpdatedEntity(EntityManager em) {
        Booking updatedBooking = new Booking()
            .bookingCode(UPDATED_BOOKING_CODE)
            .contactName(UPDATED_CONTACT_NAME)
            .contactEmail(UPDATED_CONTACT_EMAIL)
            .contactPhone(UPDATED_CONTACT_PHONE)
            .adults(UPDATED_ADULTS)
            .children(UPDATED_CHILDREN)
            .infants(UPDATED_INFANTS)
            .totalGuests(UPDATED_TOTAL_GUESTS)
            .subTotal(UPDATED_SUB_TOTAL)
            .flightSurcharge(UPDATED_FLIGHT_SURCHARGE)
            .hotelSurcharge(UPDATED_HOTEL_SURCHARGE)
            .discountAmount(UPDATED_DISCOUNT_AMOUNT)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .specialRequest(UPDATED_SPECIAL_REQUEST)
            .expiresAt(UPDATED_EXPIRES_AT)
            .status(UPDATED_STATUS);
        // Add required entity
        User user = UserResourceIT.createEntity();
        em.persist(user);
        em.flush();
        updatedBooking.setCustomer(user);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createUpdatedEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        updatedBooking.setTour(tour);
        // Add required entity
        TourDeparture tourDeparture;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            tourDeparture = TourDepartureResourceIT.createUpdatedEntity(em);
            em.persist(tourDeparture);
            em.flush();
        } else {
            tourDeparture = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        updatedBooking.setDeparture(tourDeparture);
        return updatedBooking;
    }

    @BeforeEach
    public void initTest() {
        booking = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedBooking != null) {
            bookingRepository.delete(insertedBooking);
            insertedBooking = null;
        }
    }

    @Test
    @Transactional
    void createBooking() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Booking
        BookingDTO bookingDTO = bookingMapper.toDto(booking);
        var returnedBookingDTO = om.readValue(
            restBookingMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            BookingDTO.class
        );

        // Validate the Booking in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedBooking = bookingMapper.toEntity(returnedBookingDTO);
        assertBookingUpdatableFieldsEquals(returnedBooking, getPersistedBooking(returnedBooking));

        insertedBooking = returnedBooking;
    }

    @Test
    @Transactional
    void createBookingWithExistingId() throws Exception {
        // Create the Booking with an existing ID
        booking.setId(1L);
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkBookingCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setBookingCode(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkContactNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setContactName(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkContactEmailIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setContactEmail(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkContactPhoneIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setContactPhone(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAdultsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setAdults(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkChildrenIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setChildren(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkInfantsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setInfants(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTotalGuestsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setTotalGuests(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkSubTotalIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setSubTotal(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFlightSurchargeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setFlightSurcharge(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkHotelSurchargeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setHotelSurcharge(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDiscountAmountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setDiscountAmount(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTotalAmountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setTotalAmount(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        booking.setStatus(null);

        // Create the Booking, which fails.
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        restBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllBookings() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList
        restBookingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(booking.getId().intValue())))
            .andExpect(jsonPath("$.[*].bookingCode").value(hasItem(DEFAULT_BOOKING_CODE)))
            .andExpect(jsonPath("$.[*].contactName").value(hasItem(DEFAULT_CONTACT_NAME)))
            .andExpect(jsonPath("$.[*].contactEmail").value(hasItem(DEFAULT_CONTACT_EMAIL)))
            .andExpect(jsonPath("$.[*].contactPhone").value(hasItem(DEFAULT_CONTACT_PHONE)))
            .andExpect(jsonPath("$.[*].adults").value(hasItem(DEFAULT_ADULTS)))
            .andExpect(jsonPath("$.[*].children").value(hasItem(DEFAULT_CHILDREN)))
            .andExpect(jsonPath("$.[*].infants").value(hasItem(DEFAULT_INFANTS)))
            .andExpect(jsonPath("$.[*].totalGuests").value(hasItem(DEFAULT_TOTAL_GUESTS)))
            .andExpect(jsonPath("$.[*].subTotal").value(hasItem(sameNumber(DEFAULT_SUB_TOTAL))))
            .andExpect(jsonPath("$.[*].flightSurcharge").value(hasItem(sameNumber(DEFAULT_FLIGHT_SURCHARGE))))
            .andExpect(jsonPath("$.[*].hotelSurcharge").value(hasItem(sameNumber(DEFAULT_HOTEL_SURCHARGE))))
            .andExpect(jsonPath("$.[*].discountAmount").value(hasItem(sameNumber(DEFAULT_DISCOUNT_AMOUNT))))
            .andExpect(jsonPath("$.[*].totalAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_AMOUNT))))
            .andExpect(jsonPath("$.[*].specialRequest").value(hasItem(DEFAULT_SPECIAL_REQUEST)))
            .andExpect(jsonPath("$.[*].expiresAt").value(hasItem(DEFAULT_EXPIRES_AT.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllBookingsWithEagerRelationshipsIsEnabled() throws Exception {
        when(bookingServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restBookingMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(bookingServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllBookingsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(bookingServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restBookingMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(bookingRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getBooking() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get the booking
        restBookingMockMvc
            .perform(get(ENTITY_API_URL_ID, booking.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(booking.getId().intValue()))
            .andExpect(jsonPath("$.bookingCode").value(DEFAULT_BOOKING_CODE))
            .andExpect(jsonPath("$.contactName").value(DEFAULT_CONTACT_NAME))
            .andExpect(jsonPath("$.contactEmail").value(DEFAULT_CONTACT_EMAIL))
            .andExpect(jsonPath("$.contactPhone").value(DEFAULT_CONTACT_PHONE))
            .andExpect(jsonPath("$.adults").value(DEFAULT_ADULTS))
            .andExpect(jsonPath("$.children").value(DEFAULT_CHILDREN))
            .andExpect(jsonPath("$.infants").value(DEFAULT_INFANTS))
            .andExpect(jsonPath("$.totalGuests").value(DEFAULT_TOTAL_GUESTS))
            .andExpect(jsonPath("$.subTotal").value(sameNumber(DEFAULT_SUB_TOTAL)))
            .andExpect(jsonPath("$.flightSurcharge").value(sameNumber(DEFAULT_FLIGHT_SURCHARGE)))
            .andExpect(jsonPath("$.hotelSurcharge").value(sameNumber(DEFAULT_HOTEL_SURCHARGE)))
            .andExpect(jsonPath("$.discountAmount").value(sameNumber(DEFAULT_DISCOUNT_AMOUNT)))
            .andExpect(jsonPath("$.totalAmount").value(sameNumber(DEFAULT_TOTAL_AMOUNT)))
            .andExpect(jsonPath("$.specialRequest").value(DEFAULT_SPECIAL_REQUEST))
            .andExpect(jsonPath("$.expiresAt").value(DEFAULT_EXPIRES_AT.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()));
    }

    @Test
    @Transactional
    void getBookingsByIdFiltering() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        Long id = booking.getId();

        defaultBookingFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultBookingFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultBookingFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllBookingsByBookingCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where bookingCode equals to
        defaultBookingFiltering("bookingCode.equals=" + DEFAULT_BOOKING_CODE, "bookingCode.equals=" + UPDATED_BOOKING_CODE);
    }

    @Test
    @Transactional
    void getAllBookingsByBookingCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where bookingCode in
        defaultBookingFiltering(
            "bookingCode.in=" + DEFAULT_BOOKING_CODE + "," + UPDATED_BOOKING_CODE,
            "bookingCode.in=" + UPDATED_BOOKING_CODE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByBookingCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where bookingCode is not null
        defaultBookingFiltering("bookingCode.specified=true", "bookingCode.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByBookingCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where bookingCode contains
        defaultBookingFiltering("bookingCode.contains=" + DEFAULT_BOOKING_CODE, "bookingCode.contains=" + UPDATED_BOOKING_CODE);
    }

    @Test
    @Transactional
    void getAllBookingsByBookingCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where bookingCode does not contain
        defaultBookingFiltering("bookingCode.doesNotContain=" + UPDATED_BOOKING_CODE, "bookingCode.doesNotContain=" + DEFAULT_BOOKING_CODE);
    }

    @Test
    @Transactional
    void getAllBookingsByContactNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactName equals to
        defaultBookingFiltering("contactName.equals=" + DEFAULT_CONTACT_NAME, "contactName.equals=" + UPDATED_CONTACT_NAME);
    }

    @Test
    @Transactional
    void getAllBookingsByContactNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactName in
        defaultBookingFiltering(
            "contactName.in=" + DEFAULT_CONTACT_NAME + "," + UPDATED_CONTACT_NAME,
            "contactName.in=" + UPDATED_CONTACT_NAME
        );
    }

    @Test
    @Transactional
    void getAllBookingsByContactNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactName is not null
        defaultBookingFiltering("contactName.specified=true", "contactName.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByContactNameContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactName contains
        defaultBookingFiltering("contactName.contains=" + DEFAULT_CONTACT_NAME, "contactName.contains=" + UPDATED_CONTACT_NAME);
    }

    @Test
    @Transactional
    void getAllBookingsByContactNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactName does not contain
        defaultBookingFiltering("contactName.doesNotContain=" + UPDATED_CONTACT_NAME, "contactName.doesNotContain=" + DEFAULT_CONTACT_NAME);
    }

    @Test
    @Transactional
    void getAllBookingsByContactEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactEmail equals to
        defaultBookingFiltering("contactEmail.equals=" + DEFAULT_CONTACT_EMAIL, "contactEmail.equals=" + UPDATED_CONTACT_EMAIL);
    }

    @Test
    @Transactional
    void getAllBookingsByContactEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactEmail in
        defaultBookingFiltering(
            "contactEmail.in=" + DEFAULT_CONTACT_EMAIL + "," + UPDATED_CONTACT_EMAIL,
            "contactEmail.in=" + UPDATED_CONTACT_EMAIL
        );
    }

    @Test
    @Transactional
    void getAllBookingsByContactEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactEmail is not null
        defaultBookingFiltering("contactEmail.specified=true", "contactEmail.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByContactEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactEmail contains
        defaultBookingFiltering("contactEmail.contains=" + DEFAULT_CONTACT_EMAIL, "contactEmail.contains=" + UPDATED_CONTACT_EMAIL);
    }

    @Test
    @Transactional
    void getAllBookingsByContactEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactEmail does not contain
        defaultBookingFiltering(
            "contactEmail.doesNotContain=" + UPDATED_CONTACT_EMAIL,
            "contactEmail.doesNotContain=" + DEFAULT_CONTACT_EMAIL
        );
    }

    @Test
    @Transactional
    void getAllBookingsByContactPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactPhone equals to
        defaultBookingFiltering("contactPhone.equals=" + DEFAULT_CONTACT_PHONE, "contactPhone.equals=" + UPDATED_CONTACT_PHONE);
    }

    @Test
    @Transactional
    void getAllBookingsByContactPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactPhone in
        defaultBookingFiltering(
            "contactPhone.in=" + DEFAULT_CONTACT_PHONE + "," + UPDATED_CONTACT_PHONE,
            "contactPhone.in=" + UPDATED_CONTACT_PHONE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByContactPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactPhone is not null
        defaultBookingFiltering("contactPhone.specified=true", "contactPhone.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByContactPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactPhone contains
        defaultBookingFiltering("contactPhone.contains=" + DEFAULT_CONTACT_PHONE, "contactPhone.contains=" + UPDATED_CONTACT_PHONE);
    }

    @Test
    @Transactional
    void getAllBookingsByContactPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where contactPhone does not contain
        defaultBookingFiltering(
            "contactPhone.doesNotContain=" + UPDATED_CONTACT_PHONE,
            "contactPhone.doesNotContain=" + DEFAULT_CONTACT_PHONE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByAdultsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where adults equals to
        defaultBookingFiltering("adults.equals=" + DEFAULT_ADULTS, "adults.equals=" + UPDATED_ADULTS);
    }

    @Test
    @Transactional
    void getAllBookingsByAdultsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where adults in
        defaultBookingFiltering("adults.in=" + DEFAULT_ADULTS + "," + UPDATED_ADULTS, "adults.in=" + UPDATED_ADULTS);
    }

    @Test
    @Transactional
    void getAllBookingsByAdultsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where adults is not null
        defaultBookingFiltering("adults.specified=true", "adults.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByAdultsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where adults is greater than or equal to
        defaultBookingFiltering("adults.greaterThanOrEqual=" + DEFAULT_ADULTS, "adults.greaterThanOrEqual=" + UPDATED_ADULTS);
    }

    @Test
    @Transactional
    void getAllBookingsByAdultsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where adults is less than or equal to
        defaultBookingFiltering("adults.lessThanOrEqual=" + DEFAULT_ADULTS, "adults.lessThanOrEqual=" + SMALLER_ADULTS);
    }

    @Test
    @Transactional
    void getAllBookingsByAdultsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where adults is less than
        defaultBookingFiltering("adults.lessThan=" + UPDATED_ADULTS, "adults.lessThan=" + DEFAULT_ADULTS);
    }

    @Test
    @Transactional
    void getAllBookingsByAdultsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where adults is greater than
        defaultBookingFiltering("adults.greaterThan=" + SMALLER_ADULTS, "adults.greaterThan=" + DEFAULT_ADULTS);
    }

    @Test
    @Transactional
    void getAllBookingsByChildrenIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where children equals to
        defaultBookingFiltering("children.equals=" + DEFAULT_CHILDREN, "children.equals=" + UPDATED_CHILDREN);
    }

    @Test
    @Transactional
    void getAllBookingsByChildrenIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where children in
        defaultBookingFiltering("children.in=" + DEFAULT_CHILDREN + "," + UPDATED_CHILDREN, "children.in=" + UPDATED_CHILDREN);
    }

    @Test
    @Transactional
    void getAllBookingsByChildrenIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where children is not null
        defaultBookingFiltering("children.specified=true", "children.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByChildrenIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where children is greater than or equal to
        defaultBookingFiltering("children.greaterThanOrEqual=" + DEFAULT_CHILDREN, "children.greaterThanOrEqual=" + UPDATED_CHILDREN);
    }

    @Test
    @Transactional
    void getAllBookingsByChildrenIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where children is less than or equal to
        defaultBookingFiltering("children.lessThanOrEqual=" + DEFAULT_CHILDREN, "children.lessThanOrEqual=" + SMALLER_CHILDREN);
    }

    @Test
    @Transactional
    void getAllBookingsByChildrenIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where children is less than
        defaultBookingFiltering("children.lessThan=" + UPDATED_CHILDREN, "children.lessThan=" + DEFAULT_CHILDREN);
    }

    @Test
    @Transactional
    void getAllBookingsByChildrenIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where children is greater than
        defaultBookingFiltering("children.greaterThan=" + SMALLER_CHILDREN, "children.greaterThan=" + DEFAULT_CHILDREN);
    }

    @Test
    @Transactional
    void getAllBookingsByInfantsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where infants equals to
        defaultBookingFiltering("infants.equals=" + DEFAULT_INFANTS, "infants.equals=" + UPDATED_INFANTS);
    }

    @Test
    @Transactional
    void getAllBookingsByInfantsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where infants in
        defaultBookingFiltering("infants.in=" + DEFAULT_INFANTS + "," + UPDATED_INFANTS, "infants.in=" + UPDATED_INFANTS);
    }

    @Test
    @Transactional
    void getAllBookingsByInfantsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where infants is not null
        defaultBookingFiltering("infants.specified=true", "infants.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByInfantsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where infants is greater than or equal to
        defaultBookingFiltering("infants.greaterThanOrEqual=" + DEFAULT_INFANTS, "infants.greaterThanOrEqual=" + UPDATED_INFANTS);
    }

    @Test
    @Transactional
    void getAllBookingsByInfantsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where infants is less than or equal to
        defaultBookingFiltering("infants.lessThanOrEqual=" + DEFAULT_INFANTS, "infants.lessThanOrEqual=" + SMALLER_INFANTS);
    }

    @Test
    @Transactional
    void getAllBookingsByInfantsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where infants is less than
        defaultBookingFiltering("infants.lessThan=" + UPDATED_INFANTS, "infants.lessThan=" + DEFAULT_INFANTS);
    }

    @Test
    @Transactional
    void getAllBookingsByInfantsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where infants is greater than
        defaultBookingFiltering("infants.greaterThan=" + SMALLER_INFANTS, "infants.greaterThan=" + DEFAULT_INFANTS);
    }

    @Test
    @Transactional
    void getAllBookingsByTotalGuestsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalGuests equals to
        defaultBookingFiltering("totalGuests.equals=" + DEFAULT_TOTAL_GUESTS, "totalGuests.equals=" + UPDATED_TOTAL_GUESTS);
    }

    @Test
    @Transactional
    void getAllBookingsByTotalGuestsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalGuests in
        defaultBookingFiltering(
            "totalGuests.in=" + DEFAULT_TOTAL_GUESTS + "," + UPDATED_TOTAL_GUESTS,
            "totalGuests.in=" + UPDATED_TOTAL_GUESTS
        );
    }

    @Test
    @Transactional
    void getAllBookingsByTotalGuestsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalGuests is not null
        defaultBookingFiltering("totalGuests.specified=true", "totalGuests.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByTotalGuestsIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalGuests is greater than or equal to
        defaultBookingFiltering(
            "totalGuests.greaterThanOrEqual=" + DEFAULT_TOTAL_GUESTS,
            "totalGuests.greaterThanOrEqual=" + UPDATED_TOTAL_GUESTS
        );
    }

    @Test
    @Transactional
    void getAllBookingsByTotalGuestsIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalGuests is less than or equal to
        defaultBookingFiltering(
            "totalGuests.lessThanOrEqual=" + DEFAULT_TOTAL_GUESTS,
            "totalGuests.lessThanOrEqual=" + SMALLER_TOTAL_GUESTS
        );
    }

    @Test
    @Transactional
    void getAllBookingsByTotalGuestsIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalGuests is less than
        defaultBookingFiltering("totalGuests.lessThan=" + UPDATED_TOTAL_GUESTS, "totalGuests.lessThan=" + DEFAULT_TOTAL_GUESTS);
    }

    @Test
    @Transactional
    void getAllBookingsByTotalGuestsIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalGuests is greater than
        defaultBookingFiltering("totalGuests.greaterThan=" + SMALLER_TOTAL_GUESTS, "totalGuests.greaterThan=" + DEFAULT_TOTAL_GUESTS);
    }

    @Test
    @Transactional
    void getAllBookingsBySubTotalIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where subTotal equals to
        defaultBookingFiltering("subTotal.equals=" + DEFAULT_SUB_TOTAL, "subTotal.equals=" + UPDATED_SUB_TOTAL);
    }

    @Test
    @Transactional
    void getAllBookingsBySubTotalIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where subTotal in
        defaultBookingFiltering("subTotal.in=" + DEFAULT_SUB_TOTAL + "," + UPDATED_SUB_TOTAL, "subTotal.in=" + UPDATED_SUB_TOTAL);
    }

    @Test
    @Transactional
    void getAllBookingsBySubTotalIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where subTotal is not null
        defaultBookingFiltering("subTotal.specified=true", "subTotal.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsBySubTotalIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where subTotal is greater than or equal to
        defaultBookingFiltering("subTotal.greaterThanOrEqual=" + DEFAULT_SUB_TOTAL, "subTotal.greaterThanOrEqual=" + UPDATED_SUB_TOTAL);
    }

    @Test
    @Transactional
    void getAllBookingsBySubTotalIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where subTotal is less than or equal to
        defaultBookingFiltering("subTotal.lessThanOrEqual=" + DEFAULT_SUB_TOTAL, "subTotal.lessThanOrEqual=" + SMALLER_SUB_TOTAL);
    }

    @Test
    @Transactional
    void getAllBookingsBySubTotalIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where subTotal is less than
        defaultBookingFiltering("subTotal.lessThan=" + UPDATED_SUB_TOTAL, "subTotal.lessThan=" + DEFAULT_SUB_TOTAL);
    }

    @Test
    @Transactional
    void getAllBookingsBySubTotalIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where subTotal is greater than
        defaultBookingFiltering("subTotal.greaterThan=" + SMALLER_SUB_TOTAL, "subTotal.greaterThan=" + DEFAULT_SUB_TOTAL);
    }

    @Test
    @Transactional
    void getAllBookingsByFlightSurchargeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where flightSurcharge equals to
        defaultBookingFiltering("flightSurcharge.equals=" + DEFAULT_FLIGHT_SURCHARGE, "flightSurcharge.equals=" + UPDATED_FLIGHT_SURCHARGE);
    }

    @Test
    @Transactional
    void getAllBookingsByFlightSurchargeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where flightSurcharge in
        defaultBookingFiltering(
            "flightSurcharge.in=" + DEFAULT_FLIGHT_SURCHARGE + "," + UPDATED_FLIGHT_SURCHARGE,
            "flightSurcharge.in=" + UPDATED_FLIGHT_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByFlightSurchargeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where flightSurcharge is not null
        defaultBookingFiltering("flightSurcharge.specified=true", "flightSurcharge.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByFlightSurchargeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where flightSurcharge is greater than or equal to
        defaultBookingFiltering(
            "flightSurcharge.greaterThanOrEqual=" + DEFAULT_FLIGHT_SURCHARGE,
            "flightSurcharge.greaterThanOrEqual=" + UPDATED_FLIGHT_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByFlightSurchargeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where flightSurcharge is less than or equal to
        defaultBookingFiltering(
            "flightSurcharge.lessThanOrEqual=" + DEFAULT_FLIGHT_SURCHARGE,
            "flightSurcharge.lessThanOrEqual=" + SMALLER_FLIGHT_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByFlightSurchargeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where flightSurcharge is less than
        defaultBookingFiltering(
            "flightSurcharge.lessThan=" + UPDATED_FLIGHT_SURCHARGE,
            "flightSurcharge.lessThan=" + DEFAULT_FLIGHT_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByFlightSurchargeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where flightSurcharge is greater than
        defaultBookingFiltering(
            "flightSurcharge.greaterThan=" + SMALLER_FLIGHT_SURCHARGE,
            "flightSurcharge.greaterThan=" + DEFAULT_FLIGHT_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByHotelSurchargeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where hotelSurcharge equals to
        defaultBookingFiltering("hotelSurcharge.equals=" + DEFAULT_HOTEL_SURCHARGE, "hotelSurcharge.equals=" + UPDATED_HOTEL_SURCHARGE);
    }

    @Test
    @Transactional
    void getAllBookingsByHotelSurchargeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where hotelSurcharge in
        defaultBookingFiltering(
            "hotelSurcharge.in=" + DEFAULT_HOTEL_SURCHARGE + "," + UPDATED_HOTEL_SURCHARGE,
            "hotelSurcharge.in=" + UPDATED_HOTEL_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByHotelSurchargeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where hotelSurcharge is not null
        defaultBookingFiltering("hotelSurcharge.specified=true", "hotelSurcharge.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByHotelSurchargeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where hotelSurcharge is greater than or equal to
        defaultBookingFiltering(
            "hotelSurcharge.greaterThanOrEqual=" + DEFAULT_HOTEL_SURCHARGE,
            "hotelSurcharge.greaterThanOrEqual=" + UPDATED_HOTEL_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByHotelSurchargeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where hotelSurcharge is less than or equal to
        defaultBookingFiltering(
            "hotelSurcharge.lessThanOrEqual=" + DEFAULT_HOTEL_SURCHARGE,
            "hotelSurcharge.lessThanOrEqual=" + SMALLER_HOTEL_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByHotelSurchargeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where hotelSurcharge is less than
        defaultBookingFiltering("hotelSurcharge.lessThan=" + UPDATED_HOTEL_SURCHARGE, "hotelSurcharge.lessThan=" + DEFAULT_HOTEL_SURCHARGE);
    }

    @Test
    @Transactional
    void getAllBookingsByHotelSurchargeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where hotelSurcharge is greater than
        defaultBookingFiltering(
            "hotelSurcharge.greaterThan=" + SMALLER_HOTEL_SURCHARGE,
            "hotelSurcharge.greaterThan=" + DEFAULT_HOTEL_SURCHARGE
        );
    }

    @Test
    @Transactional
    void getAllBookingsByDiscountAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where discountAmount equals to
        defaultBookingFiltering("discountAmount.equals=" + DEFAULT_DISCOUNT_AMOUNT, "discountAmount.equals=" + UPDATED_DISCOUNT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllBookingsByDiscountAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where discountAmount in
        defaultBookingFiltering(
            "discountAmount.in=" + DEFAULT_DISCOUNT_AMOUNT + "," + UPDATED_DISCOUNT_AMOUNT,
            "discountAmount.in=" + UPDATED_DISCOUNT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllBookingsByDiscountAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where discountAmount is not null
        defaultBookingFiltering("discountAmount.specified=true", "discountAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByDiscountAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where discountAmount is greater than or equal to
        defaultBookingFiltering(
            "discountAmount.greaterThanOrEqual=" + DEFAULT_DISCOUNT_AMOUNT,
            "discountAmount.greaterThanOrEqual=" + UPDATED_DISCOUNT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllBookingsByDiscountAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where discountAmount is less than or equal to
        defaultBookingFiltering(
            "discountAmount.lessThanOrEqual=" + DEFAULT_DISCOUNT_AMOUNT,
            "discountAmount.lessThanOrEqual=" + SMALLER_DISCOUNT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllBookingsByDiscountAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where discountAmount is less than
        defaultBookingFiltering("discountAmount.lessThan=" + UPDATED_DISCOUNT_AMOUNT, "discountAmount.lessThan=" + DEFAULT_DISCOUNT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllBookingsByDiscountAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where discountAmount is greater than
        defaultBookingFiltering(
            "discountAmount.greaterThan=" + SMALLER_DISCOUNT_AMOUNT,
            "discountAmount.greaterThan=" + DEFAULT_DISCOUNT_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllBookingsByTotalAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalAmount equals to
        defaultBookingFiltering("totalAmount.equals=" + DEFAULT_TOTAL_AMOUNT, "totalAmount.equals=" + UPDATED_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllBookingsByTotalAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalAmount in
        defaultBookingFiltering(
            "totalAmount.in=" + DEFAULT_TOTAL_AMOUNT + "," + UPDATED_TOTAL_AMOUNT,
            "totalAmount.in=" + UPDATED_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllBookingsByTotalAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalAmount is not null
        defaultBookingFiltering("totalAmount.specified=true", "totalAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByTotalAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalAmount is greater than or equal to
        defaultBookingFiltering(
            "totalAmount.greaterThanOrEqual=" + DEFAULT_TOTAL_AMOUNT,
            "totalAmount.greaterThanOrEqual=" + UPDATED_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllBookingsByTotalAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalAmount is less than or equal to
        defaultBookingFiltering(
            "totalAmount.lessThanOrEqual=" + DEFAULT_TOTAL_AMOUNT,
            "totalAmount.lessThanOrEqual=" + SMALLER_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllBookingsByTotalAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalAmount is less than
        defaultBookingFiltering("totalAmount.lessThan=" + UPDATED_TOTAL_AMOUNT, "totalAmount.lessThan=" + DEFAULT_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllBookingsByTotalAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where totalAmount is greater than
        defaultBookingFiltering("totalAmount.greaterThan=" + SMALLER_TOTAL_AMOUNT, "totalAmount.greaterThan=" + DEFAULT_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllBookingsByExpiresAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where expiresAt equals to
        defaultBookingFiltering("expiresAt.equals=" + DEFAULT_EXPIRES_AT, "expiresAt.equals=" + UPDATED_EXPIRES_AT);
    }

    @Test
    @Transactional
    void getAllBookingsByExpiresAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where expiresAt in
        defaultBookingFiltering("expiresAt.in=" + DEFAULT_EXPIRES_AT + "," + UPDATED_EXPIRES_AT, "expiresAt.in=" + UPDATED_EXPIRES_AT);
    }

    @Test
    @Transactional
    void getAllBookingsByExpiresAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where expiresAt is not null
        defaultBookingFiltering("expiresAt.specified=true", "expiresAt.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where status equals to
        defaultBookingFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllBookingsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where status in
        defaultBookingFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllBookingsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        // Get all the bookingList where status is not null
        defaultBookingFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllBookingsByCustomerIsEqualToSomething() throws Exception {
        User customer;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            bookingRepository.saveAndFlush(booking);
            customer = UserResourceIT.createEntity();
        } else {
            customer = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(customer);
        em.flush();
        booking.setCustomer(customer);
        bookingRepository.saveAndFlush(booking);
        Long customerId = customer.getId();
        // Get all the bookingList where customer equals to customerId
        defaultBookingShouldBeFound("customerId.equals=" + customerId);

        // Get all the bookingList where customer equals to (customerId + 1)
        defaultBookingShouldNotBeFound("customerId.equals=" + (customerId + 1));
    }

    @Test
    @Transactional
    void getAllBookingsByTourIsEqualToSomething() throws Exception {
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            bookingRepository.saveAndFlush(booking);
            tour = TourResourceIT.createEntity(em);
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        em.persist(tour);
        em.flush();
        booking.setTour(tour);
        bookingRepository.saveAndFlush(booking);
        Long tourId = tour.getId();
        // Get all the bookingList where tour equals to tourId
        defaultBookingShouldBeFound("tourId.equals=" + tourId);

        // Get all the bookingList where tour equals to (tourId + 1)
        defaultBookingShouldNotBeFound("tourId.equals=" + (tourId + 1));
    }

    @Test
    @Transactional
    void getAllBookingsByDepartureIsEqualToSomething() throws Exception {
        TourDeparture departure;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            bookingRepository.saveAndFlush(booking);
            departure = TourDepartureResourceIT.createEntity(em);
        } else {
            departure = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        em.persist(departure);
        em.flush();
        booking.setDeparture(departure);
        bookingRepository.saveAndFlush(booking);
        Long departureId = departure.getId();
        // Get all the bookingList where departure equals to departureId
        defaultBookingShouldBeFound("departureId.equals=" + departureId);

        // Get all the bookingList where departure equals to (departureId + 1)
        defaultBookingShouldNotBeFound("departureId.equals=" + (departureId + 1));
    }

    @Test
    @Transactional
    void getAllBookingsBySelectedDepartureFlightOptionIsEqualToSomething() throws Exception {
        DepartureFlightOption selectedDepartureFlightOption;
        if (TestUtil.findAll(em, DepartureFlightOption.class).isEmpty()) {
            bookingRepository.saveAndFlush(booking);
            selectedDepartureFlightOption = DepartureFlightOptionResourceIT.createEntity(em);
        } else {
            selectedDepartureFlightOption = TestUtil.findAll(em, DepartureFlightOption.class).get(0);
        }
        em.persist(selectedDepartureFlightOption);
        em.flush();
        booking.setSelectedDepartureFlightOption(selectedDepartureFlightOption);
        bookingRepository.saveAndFlush(booking);
        Long selectedDepartureFlightOptionId = selectedDepartureFlightOption.getId();
        // Get all the bookingList where selectedDepartureFlightOption equals to selectedDepartureFlightOptionId
        defaultBookingShouldBeFound("selectedDepartureFlightOptionId.equals=" + selectedDepartureFlightOptionId);

        // Get all the bookingList where selectedDepartureFlightOption equals to (selectedDepartureFlightOptionId + 1)
        defaultBookingShouldNotBeFound("selectedDepartureFlightOptionId.equals=" + (selectedDepartureFlightOptionId + 1));
    }

    @Test
    @Transactional
    void getAllBookingsBySelectedDepartureRoomOptionIsEqualToSomething() throws Exception {
        DepartureRoomOption selectedDepartureRoomOption;
        if (TestUtil.findAll(em, DepartureRoomOption.class).isEmpty()) {
            bookingRepository.saveAndFlush(booking);
            selectedDepartureRoomOption = DepartureRoomOptionResourceIT.createEntity(em);
        } else {
            selectedDepartureRoomOption = TestUtil.findAll(em, DepartureRoomOption.class).get(0);
        }
        em.persist(selectedDepartureRoomOption);
        em.flush();
        booking.setSelectedDepartureRoomOption(selectedDepartureRoomOption);
        bookingRepository.saveAndFlush(booking);
        Long selectedDepartureRoomOptionId = selectedDepartureRoomOption.getId();
        // Get all the bookingList where selectedDepartureRoomOption equals to selectedDepartureRoomOptionId
        defaultBookingShouldBeFound("selectedDepartureRoomOptionId.equals=" + selectedDepartureRoomOptionId);

        // Get all the bookingList where selectedDepartureRoomOption equals to (selectedDepartureRoomOptionId + 1)
        defaultBookingShouldNotBeFound("selectedDepartureRoomOptionId.equals=" + (selectedDepartureRoomOptionId + 1));
    }

    private void defaultBookingFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultBookingShouldBeFound(shouldBeFound);
        defaultBookingShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultBookingShouldBeFound(String filter) throws Exception {
        restBookingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(booking.getId().intValue())))
            .andExpect(jsonPath("$.[*].bookingCode").value(hasItem(DEFAULT_BOOKING_CODE)))
            .andExpect(jsonPath("$.[*].contactName").value(hasItem(DEFAULT_CONTACT_NAME)))
            .andExpect(jsonPath("$.[*].contactEmail").value(hasItem(DEFAULT_CONTACT_EMAIL)))
            .andExpect(jsonPath("$.[*].contactPhone").value(hasItem(DEFAULT_CONTACT_PHONE)))
            .andExpect(jsonPath("$.[*].adults").value(hasItem(DEFAULT_ADULTS)))
            .andExpect(jsonPath("$.[*].children").value(hasItem(DEFAULT_CHILDREN)))
            .andExpect(jsonPath("$.[*].infants").value(hasItem(DEFAULT_INFANTS)))
            .andExpect(jsonPath("$.[*].totalGuests").value(hasItem(DEFAULT_TOTAL_GUESTS)))
            .andExpect(jsonPath("$.[*].subTotal").value(hasItem(sameNumber(DEFAULT_SUB_TOTAL))))
            .andExpect(jsonPath("$.[*].flightSurcharge").value(hasItem(sameNumber(DEFAULT_FLIGHT_SURCHARGE))))
            .andExpect(jsonPath("$.[*].hotelSurcharge").value(hasItem(sameNumber(DEFAULT_HOTEL_SURCHARGE))))
            .andExpect(jsonPath("$.[*].discountAmount").value(hasItem(sameNumber(DEFAULT_DISCOUNT_AMOUNT))))
            .andExpect(jsonPath("$.[*].totalAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_AMOUNT))))
            .andExpect(jsonPath("$.[*].specialRequest").value(hasItem(DEFAULT_SPECIAL_REQUEST)))
            .andExpect(jsonPath("$.[*].expiresAt").value(hasItem(DEFAULT_EXPIRES_AT.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));

        // Check, that the count call also returns 1
        restBookingMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultBookingShouldNotBeFound(String filter) throws Exception {
        restBookingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restBookingMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingBooking() throws Exception {
        // Get the booking
        restBookingMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingBooking() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the booking
        Booking updatedBooking = bookingRepository.findById(booking.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedBooking are not directly saved in db
        em.detach(updatedBooking);
        updatedBooking
            .bookingCode(UPDATED_BOOKING_CODE)
            .contactName(UPDATED_CONTACT_NAME)
            .contactEmail(UPDATED_CONTACT_EMAIL)
            .contactPhone(UPDATED_CONTACT_PHONE)
            .adults(UPDATED_ADULTS)
            .children(UPDATED_CHILDREN)
            .infants(UPDATED_INFANTS)
            .totalGuests(UPDATED_TOTAL_GUESTS)
            .subTotal(UPDATED_SUB_TOTAL)
            .flightSurcharge(UPDATED_FLIGHT_SURCHARGE)
            .hotelSurcharge(UPDATED_HOTEL_SURCHARGE)
            .discountAmount(UPDATED_DISCOUNT_AMOUNT)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .specialRequest(UPDATED_SPECIAL_REQUEST)
            .expiresAt(UPDATED_EXPIRES_AT)
            .status(UPDATED_STATUS);
        BookingDTO bookingDTO = bookingMapper.toDto(updatedBooking);

        restBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, bookingDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO))
            )
            .andExpect(status().isOk());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedBookingToMatchAllProperties(updatedBooking);
    }

    @Test
    @Transactional
    void putNonExistingBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        booking.setId(longCount.incrementAndGet());

        // Create the Booking
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, bookingDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        booking.setId(longCount.incrementAndGet());

        // Create the Booking
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(bookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        booking.setId(longCount.incrementAndGet());

        // Create the Booking
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBookingMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateBookingWithPatch() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the booking using partial update
        Booking partialUpdatedBooking = new Booking();
        partialUpdatedBooking.setId(booking.getId());

        partialUpdatedBooking
            .contactPhone(UPDATED_CONTACT_PHONE)
            .subTotal(UPDATED_SUB_TOTAL)
            .flightSurcharge(UPDATED_FLIGHT_SURCHARGE)
            .hotelSurcharge(UPDATED_HOTEL_SURCHARGE)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .specialRequest(UPDATED_SPECIAL_REQUEST)
            .status(UPDATED_STATUS);

        restBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedBooking.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedBooking))
            )
            .andExpect(status().isOk());

        // Validate the Booking in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBookingUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedBooking, booking), getPersistedBooking(booking));
    }

    @Test
    @Transactional
    void fullUpdateBookingWithPatch() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the booking using partial update
        Booking partialUpdatedBooking = new Booking();
        partialUpdatedBooking.setId(booking.getId());

        partialUpdatedBooking
            .bookingCode(UPDATED_BOOKING_CODE)
            .contactName(UPDATED_CONTACT_NAME)
            .contactEmail(UPDATED_CONTACT_EMAIL)
            .contactPhone(UPDATED_CONTACT_PHONE)
            .adults(UPDATED_ADULTS)
            .children(UPDATED_CHILDREN)
            .infants(UPDATED_INFANTS)
            .totalGuests(UPDATED_TOTAL_GUESTS)
            .subTotal(UPDATED_SUB_TOTAL)
            .flightSurcharge(UPDATED_FLIGHT_SURCHARGE)
            .hotelSurcharge(UPDATED_HOTEL_SURCHARGE)
            .discountAmount(UPDATED_DISCOUNT_AMOUNT)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .specialRequest(UPDATED_SPECIAL_REQUEST)
            .expiresAt(UPDATED_EXPIRES_AT)
            .status(UPDATED_STATUS);

        restBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedBooking.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedBooking))
            )
            .andExpect(status().isOk());

        // Validate the Booking in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertBookingUpdatableFieldsEquals(partialUpdatedBooking, getPersistedBooking(partialUpdatedBooking));
    }

    @Test
    @Transactional
    void patchNonExistingBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        booking.setId(longCount.incrementAndGet());

        // Create the Booking
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, bookingDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(bookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        booking.setId(longCount.incrementAndGet());

        // Create the Booking
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(bookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        booking.setId(longCount.incrementAndGet());

        // Create the Booking
        BookingDTO bookingDTO = bookingMapper.toDto(booking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restBookingMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(bookingDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Booking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteBooking() throws Exception {
        // Initialize the database
        insertedBooking = bookingRepository.saveAndFlush(booking);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the booking
        restBookingMockMvc
            .perform(delete(ENTITY_API_URL_ID, booking.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return bookingRepository.count();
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

    protected Booking getPersistedBooking(Booking booking) {
        return bookingRepository.findById(booking.getId()).orElseThrow();
    }

    protected void assertPersistedBookingToMatchAllProperties(Booking expectedBooking) {
        assertBookingAllPropertiesEquals(expectedBooking, getPersistedBooking(expectedBooking));
    }

    protected void assertPersistedBookingToMatchUpdatableProperties(Booking expectedBooking) {
        assertBookingAllUpdatablePropertiesEquals(expectedBooking, getPersistedBooking(expectedBooking));
    }
}
