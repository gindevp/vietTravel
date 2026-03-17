package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.DepartureRoomOptionAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.java.gindevp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.DepartureRoomOption;
import com.java.gindevp.domain.HotelRoom;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.repository.DepartureRoomOptionRepository;
import com.java.gindevp.service.DepartureRoomOptionService;
import com.java.gindevp.service.dto.DepartureRoomOptionDTO;
import com.java.gindevp.service.mapper.DepartureRoomOptionMapper;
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
 * Integration tests for the {@link DepartureRoomOptionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DepartureRoomOptionResourceIT {

    private static final BigDecimal DEFAULT_EXTRA_PRICE = new BigDecimal(0);
    private static final BigDecimal UPDATED_EXTRA_PRICE = new BigDecimal(1);
    private static final BigDecimal SMALLER_EXTRA_PRICE = new BigDecimal(0 - 1);

    private static final Boolean DEFAULT_IS_DEFAULT = false;
    private static final Boolean UPDATED_IS_DEFAULT = true;

    private static final String ENTITY_API_URL = "/api/departure-room-options";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DepartureRoomOptionRepository departureRoomOptionRepository;

    @Mock
    private DepartureRoomOptionRepository departureRoomOptionRepositoryMock;

    @Autowired
    private DepartureRoomOptionMapper departureRoomOptionMapper;

    @Mock
    private DepartureRoomOptionService departureRoomOptionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDepartureRoomOptionMockMvc;

    private DepartureRoomOption departureRoomOption;

    private DepartureRoomOption insertedDepartureRoomOption;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DepartureRoomOption createEntity(EntityManager em) {
        DepartureRoomOption departureRoomOption = new DepartureRoomOption().extraPrice(DEFAULT_EXTRA_PRICE).isDefault(DEFAULT_IS_DEFAULT);
        // Add required entity
        TourDeparture tourDeparture;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            tourDeparture = TourDepartureResourceIT.createEntity(em);
            em.persist(tourDeparture);
            em.flush();
        } else {
            tourDeparture = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        departureRoomOption.setDeparture(tourDeparture);
        // Add required entity
        HotelRoom hotelRoom;
        if (TestUtil.findAll(em, HotelRoom.class).isEmpty()) {
            hotelRoom = HotelRoomResourceIT.createEntity(em);
            em.persist(hotelRoom);
            em.flush();
        } else {
            hotelRoom = TestUtil.findAll(em, HotelRoom.class).get(0);
        }
        departureRoomOption.setHotelRoom(hotelRoom);
        return departureRoomOption;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DepartureRoomOption createUpdatedEntity(EntityManager em) {
        DepartureRoomOption updatedDepartureRoomOption = new DepartureRoomOption()
            .extraPrice(UPDATED_EXTRA_PRICE)
            .isDefault(UPDATED_IS_DEFAULT);
        // Add required entity
        TourDeparture tourDeparture;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            tourDeparture = TourDepartureResourceIT.createUpdatedEntity(em);
            em.persist(tourDeparture);
            em.flush();
        } else {
            tourDeparture = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        updatedDepartureRoomOption.setDeparture(tourDeparture);
        // Add required entity
        HotelRoom hotelRoom;
        if (TestUtil.findAll(em, HotelRoom.class).isEmpty()) {
            hotelRoom = HotelRoomResourceIT.createUpdatedEntity(em);
            em.persist(hotelRoom);
            em.flush();
        } else {
            hotelRoom = TestUtil.findAll(em, HotelRoom.class).get(0);
        }
        updatedDepartureRoomOption.setHotelRoom(hotelRoom);
        return updatedDepartureRoomOption;
    }

    @BeforeEach
    public void initTest() {
        departureRoomOption = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedDepartureRoomOption != null) {
            departureRoomOptionRepository.delete(insertedDepartureRoomOption);
            insertedDepartureRoomOption = null;
        }
    }

    @Test
    @Transactional
    void createDepartureRoomOption() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DepartureRoomOption
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);
        var returnedDepartureRoomOptionDTO = om.readValue(
            restDepartureRoomOptionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureRoomOptionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DepartureRoomOptionDTO.class
        );

        // Validate the DepartureRoomOption in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDepartureRoomOption = departureRoomOptionMapper.toEntity(returnedDepartureRoomOptionDTO);
        assertDepartureRoomOptionUpdatableFieldsEquals(
            returnedDepartureRoomOption,
            getPersistedDepartureRoomOption(returnedDepartureRoomOption)
        );

        insertedDepartureRoomOption = returnedDepartureRoomOption;
    }

    @Test
    @Transactional
    void createDepartureRoomOptionWithExistingId() throws Exception {
        // Create the DepartureRoomOption with an existing ID
        departureRoomOption.setId(1L);
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDepartureRoomOptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureRoomOptionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkExtraPriceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        departureRoomOption.setExtraPrice(null);

        // Create the DepartureRoomOption, which fails.
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        restDepartureRoomOptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureRoomOptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIsDefaultIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        departureRoomOption.setIsDefault(null);

        // Create the DepartureRoomOption, which fails.
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        restDepartureRoomOptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureRoomOptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptions() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList
        restDepartureRoomOptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(departureRoomOption.getId().intValue())))
            .andExpect(jsonPath("$.[*].extraPrice").value(hasItem(sameNumber(DEFAULT_EXTRA_PRICE))))
            .andExpect(jsonPath("$.[*].isDefault").value(hasItem(DEFAULT_IS_DEFAULT)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDepartureRoomOptionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(departureRoomOptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDepartureRoomOptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(departureRoomOptionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDepartureRoomOptionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(departureRoomOptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDepartureRoomOptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(departureRoomOptionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDepartureRoomOption() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get the departureRoomOption
        restDepartureRoomOptionMockMvc
            .perform(get(ENTITY_API_URL_ID, departureRoomOption.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(departureRoomOption.getId().intValue()))
            .andExpect(jsonPath("$.extraPrice").value(sameNumber(DEFAULT_EXTRA_PRICE)))
            .andExpect(jsonPath("$.isDefault").value(DEFAULT_IS_DEFAULT));
    }

    @Test
    @Transactional
    void getDepartureRoomOptionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        Long id = departureRoomOption.getId();

        defaultDepartureRoomOptionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDepartureRoomOptionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDepartureRoomOptionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByExtraPriceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where extraPrice equals to
        defaultDepartureRoomOptionFiltering("extraPrice.equals=" + DEFAULT_EXTRA_PRICE, "extraPrice.equals=" + UPDATED_EXTRA_PRICE);
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByExtraPriceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where extraPrice in
        defaultDepartureRoomOptionFiltering(
            "extraPrice.in=" + DEFAULT_EXTRA_PRICE + "," + UPDATED_EXTRA_PRICE,
            "extraPrice.in=" + UPDATED_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByExtraPriceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where extraPrice is not null
        defaultDepartureRoomOptionFiltering("extraPrice.specified=true", "extraPrice.specified=false");
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByExtraPriceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where extraPrice is greater than or equal to
        defaultDepartureRoomOptionFiltering(
            "extraPrice.greaterThanOrEqual=" + DEFAULT_EXTRA_PRICE,
            "extraPrice.greaterThanOrEqual=" + UPDATED_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByExtraPriceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where extraPrice is less than or equal to
        defaultDepartureRoomOptionFiltering(
            "extraPrice.lessThanOrEqual=" + DEFAULT_EXTRA_PRICE,
            "extraPrice.lessThanOrEqual=" + SMALLER_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByExtraPriceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where extraPrice is less than
        defaultDepartureRoomOptionFiltering("extraPrice.lessThan=" + UPDATED_EXTRA_PRICE, "extraPrice.lessThan=" + DEFAULT_EXTRA_PRICE);
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByExtraPriceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where extraPrice is greater than
        defaultDepartureRoomOptionFiltering(
            "extraPrice.greaterThan=" + SMALLER_EXTRA_PRICE,
            "extraPrice.greaterThan=" + DEFAULT_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByIsDefaultIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where isDefault equals to
        defaultDepartureRoomOptionFiltering("isDefault.equals=" + DEFAULT_IS_DEFAULT, "isDefault.equals=" + UPDATED_IS_DEFAULT);
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByIsDefaultIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where isDefault in
        defaultDepartureRoomOptionFiltering(
            "isDefault.in=" + DEFAULT_IS_DEFAULT + "," + UPDATED_IS_DEFAULT,
            "isDefault.in=" + UPDATED_IS_DEFAULT
        );
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByIsDefaultIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        // Get all the departureRoomOptionList where isDefault is not null
        defaultDepartureRoomOptionFiltering("isDefault.specified=true", "isDefault.specified=false");
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByDepartureIsEqualToSomething() throws Exception {
        TourDeparture departure;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            departureRoomOptionRepository.saveAndFlush(departureRoomOption);
            departure = TourDepartureResourceIT.createEntity(em);
        } else {
            departure = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        em.persist(departure);
        em.flush();
        departureRoomOption.setDeparture(departure);
        departureRoomOptionRepository.saveAndFlush(departureRoomOption);
        Long departureId = departure.getId();
        // Get all the departureRoomOptionList where departure equals to departureId
        defaultDepartureRoomOptionShouldBeFound("departureId.equals=" + departureId);

        // Get all the departureRoomOptionList where departure equals to (departureId + 1)
        defaultDepartureRoomOptionShouldNotBeFound("departureId.equals=" + (departureId + 1));
    }

    @Test
    @Transactional
    void getAllDepartureRoomOptionsByHotelRoomIsEqualToSomething() throws Exception {
        HotelRoom hotelRoom;
        if (TestUtil.findAll(em, HotelRoom.class).isEmpty()) {
            departureRoomOptionRepository.saveAndFlush(departureRoomOption);
            hotelRoom = HotelRoomResourceIT.createEntity(em);
        } else {
            hotelRoom = TestUtil.findAll(em, HotelRoom.class).get(0);
        }
        em.persist(hotelRoom);
        em.flush();
        departureRoomOption.setHotelRoom(hotelRoom);
        departureRoomOptionRepository.saveAndFlush(departureRoomOption);
        Long hotelRoomId = hotelRoom.getId();
        // Get all the departureRoomOptionList where hotelRoom equals to hotelRoomId
        defaultDepartureRoomOptionShouldBeFound("hotelRoomId.equals=" + hotelRoomId);

        // Get all the departureRoomOptionList where hotelRoom equals to (hotelRoomId + 1)
        defaultDepartureRoomOptionShouldNotBeFound("hotelRoomId.equals=" + (hotelRoomId + 1));
    }

    private void defaultDepartureRoomOptionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDepartureRoomOptionShouldBeFound(shouldBeFound);
        defaultDepartureRoomOptionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDepartureRoomOptionShouldBeFound(String filter) throws Exception {
        restDepartureRoomOptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(departureRoomOption.getId().intValue())))
            .andExpect(jsonPath("$.[*].extraPrice").value(hasItem(sameNumber(DEFAULT_EXTRA_PRICE))))
            .andExpect(jsonPath("$.[*].isDefault").value(hasItem(DEFAULT_IS_DEFAULT)));

        // Check, that the count call also returns 1
        restDepartureRoomOptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDepartureRoomOptionShouldNotBeFound(String filter) throws Exception {
        restDepartureRoomOptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDepartureRoomOptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDepartureRoomOption() throws Exception {
        // Get the departureRoomOption
        restDepartureRoomOptionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDepartureRoomOption() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the departureRoomOption
        DepartureRoomOption updatedDepartureRoomOption = departureRoomOptionRepository.findById(departureRoomOption.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDepartureRoomOption are not directly saved in db
        em.detach(updatedDepartureRoomOption);
        updatedDepartureRoomOption.extraPrice(UPDATED_EXTRA_PRICE).isDefault(UPDATED_IS_DEFAULT);
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(updatedDepartureRoomOption);

        restDepartureRoomOptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, departureRoomOptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(departureRoomOptionDTO))
            )
            .andExpect(status().isOk());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDepartureRoomOptionToMatchAllProperties(updatedDepartureRoomOption);
    }

    @Test
    @Transactional
    void putNonExistingDepartureRoomOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureRoomOption.setId(longCount.incrementAndGet());

        // Create the DepartureRoomOption
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDepartureRoomOptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, departureRoomOptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(departureRoomOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDepartureRoomOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureRoomOption.setId(longCount.incrementAndGet());

        // Create the DepartureRoomOption
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureRoomOptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(departureRoomOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDepartureRoomOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureRoomOption.setId(longCount.incrementAndGet());

        // Create the DepartureRoomOption
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureRoomOptionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureRoomOptionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDepartureRoomOptionWithPatch() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the departureRoomOption using partial update
        DepartureRoomOption partialUpdatedDepartureRoomOption = new DepartureRoomOption();
        partialUpdatedDepartureRoomOption.setId(departureRoomOption.getId());

        partialUpdatedDepartureRoomOption.extraPrice(UPDATED_EXTRA_PRICE);

        restDepartureRoomOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDepartureRoomOption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDepartureRoomOption))
            )
            .andExpect(status().isOk());

        // Validate the DepartureRoomOption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDepartureRoomOptionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDepartureRoomOption, departureRoomOption),
            getPersistedDepartureRoomOption(departureRoomOption)
        );
    }

    @Test
    @Transactional
    void fullUpdateDepartureRoomOptionWithPatch() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the departureRoomOption using partial update
        DepartureRoomOption partialUpdatedDepartureRoomOption = new DepartureRoomOption();
        partialUpdatedDepartureRoomOption.setId(departureRoomOption.getId());

        partialUpdatedDepartureRoomOption.extraPrice(UPDATED_EXTRA_PRICE).isDefault(UPDATED_IS_DEFAULT);

        restDepartureRoomOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDepartureRoomOption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDepartureRoomOption))
            )
            .andExpect(status().isOk());

        // Validate the DepartureRoomOption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDepartureRoomOptionUpdatableFieldsEquals(
            partialUpdatedDepartureRoomOption,
            getPersistedDepartureRoomOption(partialUpdatedDepartureRoomOption)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDepartureRoomOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureRoomOption.setId(longCount.incrementAndGet());

        // Create the DepartureRoomOption
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDepartureRoomOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, departureRoomOptionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(departureRoomOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDepartureRoomOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureRoomOption.setId(longCount.incrementAndGet());

        // Create the DepartureRoomOption
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureRoomOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(departureRoomOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDepartureRoomOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureRoomOption.setId(longCount.incrementAndGet());

        // Create the DepartureRoomOption
        DepartureRoomOptionDTO departureRoomOptionDTO = departureRoomOptionMapper.toDto(departureRoomOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureRoomOptionMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(departureRoomOptionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the DepartureRoomOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDepartureRoomOption() throws Exception {
        // Initialize the database
        insertedDepartureRoomOption = departureRoomOptionRepository.saveAndFlush(departureRoomOption);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the departureRoomOption
        restDepartureRoomOptionMockMvc
            .perform(delete(ENTITY_API_URL_ID, departureRoomOption.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return departureRoomOptionRepository.count();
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

    protected DepartureRoomOption getPersistedDepartureRoomOption(DepartureRoomOption departureRoomOption) {
        return departureRoomOptionRepository.findById(departureRoomOption.getId()).orElseThrow();
    }

    protected void assertPersistedDepartureRoomOptionToMatchAllProperties(DepartureRoomOption expectedDepartureRoomOption) {
        assertDepartureRoomOptionAllPropertiesEquals(
            expectedDepartureRoomOption,
            getPersistedDepartureRoomOption(expectedDepartureRoomOption)
        );
    }

    protected void assertPersistedDepartureRoomOptionToMatchUpdatableProperties(DepartureRoomOption expectedDepartureRoomOption) {
        assertDepartureRoomOptionAllUpdatablePropertiesEquals(
            expectedDepartureRoomOption,
            getPersistedDepartureRoomOption(expectedDepartureRoomOption)
        );
    }
}
