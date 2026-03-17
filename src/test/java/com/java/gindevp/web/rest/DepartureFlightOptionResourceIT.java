package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.DepartureFlightOptionAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.java.gindevp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.DepartureFlightOption;
import com.java.gindevp.domain.FlightFare;
import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.repository.DepartureFlightOptionRepository;
import com.java.gindevp.service.DepartureFlightOptionService;
import com.java.gindevp.service.dto.DepartureFlightOptionDTO;
import com.java.gindevp.service.mapper.DepartureFlightOptionMapper;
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
 * Integration tests for the {@link DepartureFlightOptionResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class DepartureFlightOptionResourceIT {

    private static final BigDecimal DEFAULT_EXTRA_PRICE = new BigDecimal(0);
    private static final BigDecimal UPDATED_EXTRA_PRICE = new BigDecimal(1);
    private static final BigDecimal SMALLER_EXTRA_PRICE = new BigDecimal(0 - 1);

    private static final Boolean DEFAULT_IS_DEFAULT = false;
    private static final Boolean UPDATED_IS_DEFAULT = true;

    private static final String ENTITY_API_URL = "/api/departure-flight-options";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DepartureFlightOptionRepository departureFlightOptionRepository;

    @Mock
    private DepartureFlightOptionRepository departureFlightOptionRepositoryMock;

    @Autowired
    private DepartureFlightOptionMapper departureFlightOptionMapper;

    @Mock
    private DepartureFlightOptionService departureFlightOptionServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDepartureFlightOptionMockMvc;

    private DepartureFlightOption departureFlightOption;

    private DepartureFlightOption insertedDepartureFlightOption;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DepartureFlightOption createEntity(EntityManager em) {
        DepartureFlightOption departureFlightOption = new DepartureFlightOption()
            .extraPrice(DEFAULT_EXTRA_PRICE)
            .isDefault(DEFAULT_IS_DEFAULT);
        // Add required entity
        TourDeparture tourDeparture;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            tourDeparture = TourDepartureResourceIT.createEntity(em);
            em.persist(tourDeparture);
            em.flush();
        } else {
            tourDeparture = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        departureFlightOption.setDeparture(tourDeparture);
        // Add required entity
        FlightFare flightFare;
        if (TestUtil.findAll(em, FlightFare.class).isEmpty()) {
            flightFare = FlightFareResourceIT.createEntity(em);
            em.persist(flightFare);
            em.flush();
        } else {
            flightFare = TestUtil.findAll(em, FlightFare.class).get(0);
        }
        departureFlightOption.setFlightFare(flightFare);
        return departureFlightOption;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DepartureFlightOption createUpdatedEntity(EntityManager em) {
        DepartureFlightOption updatedDepartureFlightOption = new DepartureFlightOption()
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
        updatedDepartureFlightOption.setDeparture(tourDeparture);
        // Add required entity
        FlightFare flightFare;
        if (TestUtil.findAll(em, FlightFare.class).isEmpty()) {
            flightFare = FlightFareResourceIT.createUpdatedEntity(em);
            em.persist(flightFare);
            em.flush();
        } else {
            flightFare = TestUtil.findAll(em, FlightFare.class).get(0);
        }
        updatedDepartureFlightOption.setFlightFare(flightFare);
        return updatedDepartureFlightOption;
    }

    @BeforeEach
    public void initTest() {
        departureFlightOption = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedDepartureFlightOption != null) {
            departureFlightOptionRepository.delete(insertedDepartureFlightOption);
            insertedDepartureFlightOption = null;
        }
    }

    @Test
    @Transactional
    void createDepartureFlightOption() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DepartureFlightOption
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);
        var returnedDepartureFlightOptionDTO = om.readValue(
            restDepartureFlightOptionMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureFlightOptionDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DepartureFlightOptionDTO.class
        );

        // Validate the DepartureFlightOption in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDepartureFlightOption = departureFlightOptionMapper.toEntity(returnedDepartureFlightOptionDTO);
        assertDepartureFlightOptionUpdatableFieldsEquals(
            returnedDepartureFlightOption,
            getPersistedDepartureFlightOption(returnedDepartureFlightOption)
        );

        insertedDepartureFlightOption = returnedDepartureFlightOption;
    }

    @Test
    @Transactional
    void createDepartureFlightOptionWithExistingId() throws Exception {
        // Create the DepartureFlightOption with an existing ID
        departureFlightOption.setId(1L);
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDepartureFlightOptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureFlightOptionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkExtraPriceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        departureFlightOption.setExtraPrice(null);

        // Create the DepartureFlightOption, which fails.
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        restDepartureFlightOptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureFlightOptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkIsDefaultIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        departureFlightOption.setIsDefault(null);

        // Create the DepartureFlightOption, which fails.
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        restDepartureFlightOptionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureFlightOptionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptions() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList
        restDepartureFlightOptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(departureFlightOption.getId().intValue())))
            .andExpect(jsonPath("$.[*].extraPrice").value(hasItem(sameNumber(DEFAULT_EXTRA_PRICE))))
            .andExpect(jsonPath("$.[*].isDefault").value(hasItem(DEFAULT_IS_DEFAULT)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDepartureFlightOptionsWithEagerRelationshipsIsEnabled() throws Exception {
        when(departureFlightOptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDepartureFlightOptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(departureFlightOptionServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllDepartureFlightOptionsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(departureFlightOptionServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restDepartureFlightOptionMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(departureFlightOptionRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getDepartureFlightOption() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get the departureFlightOption
        restDepartureFlightOptionMockMvc
            .perform(get(ENTITY_API_URL_ID, departureFlightOption.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(departureFlightOption.getId().intValue()))
            .andExpect(jsonPath("$.extraPrice").value(sameNumber(DEFAULT_EXTRA_PRICE)))
            .andExpect(jsonPath("$.isDefault").value(DEFAULT_IS_DEFAULT));
    }

    @Test
    @Transactional
    void getDepartureFlightOptionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        Long id = departureFlightOption.getId();

        defaultDepartureFlightOptionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDepartureFlightOptionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDepartureFlightOptionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByExtraPriceIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where extraPrice equals to
        defaultDepartureFlightOptionFiltering("extraPrice.equals=" + DEFAULT_EXTRA_PRICE, "extraPrice.equals=" + UPDATED_EXTRA_PRICE);
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByExtraPriceIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where extraPrice in
        defaultDepartureFlightOptionFiltering(
            "extraPrice.in=" + DEFAULT_EXTRA_PRICE + "," + UPDATED_EXTRA_PRICE,
            "extraPrice.in=" + UPDATED_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByExtraPriceIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where extraPrice is not null
        defaultDepartureFlightOptionFiltering("extraPrice.specified=true", "extraPrice.specified=false");
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByExtraPriceIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where extraPrice is greater than or equal to
        defaultDepartureFlightOptionFiltering(
            "extraPrice.greaterThanOrEqual=" + DEFAULT_EXTRA_PRICE,
            "extraPrice.greaterThanOrEqual=" + UPDATED_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByExtraPriceIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where extraPrice is less than or equal to
        defaultDepartureFlightOptionFiltering(
            "extraPrice.lessThanOrEqual=" + DEFAULT_EXTRA_PRICE,
            "extraPrice.lessThanOrEqual=" + SMALLER_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByExtraPriceIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where extraPrice is less than
        defaultDepartureFlightOptionFiltering("extraPrice.lessThan=" + UPDATED_EXTRA_PRICE, "extraPrice.lessThan=" + DEFAULT_EXTRA_PRICE);
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByExtraPriceIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where extraPrice is greater than
        defaultDepartureFlightOptionFiltering(
            "extraPrice.greaterThan=" + SMALLER_EXTRA_PRICE,
            "extraPrice.greaterThan=" + DEFAULT_EXTRA_PRICE
        );
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByIsDefaultIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where isDefault equals to
        defaultDepartureFlightOptionFiltering("isDefault.equals=" + DEFAULT_IS_DEFAULT, "isDefault.equals=" + UPDATED_IS_DEFAULT);
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByIsDefaultIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where isDefault in
        defaultDepartureFlightOptionFiltering(
            "isDefault.in=" + DEFAULT_IS_DEFAULT + "," + UPDATED_IS_DEFAULT,
            "isDefault.in=" + UPDATED_IS_DEFAULT
        );
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByIsDefaultIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        // Get all the departureFlightOptionList where isDefault is not null
        defaultDepartureFlightOptionFiltering("isDefault.specified=true", "isDefault.specified=false");
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByDepartureIsEqualToSomething() throws Exception {
        TourDeparture departure;
        if (TestUtil.findAll(em, TourDeparture.class).isEmpty()) {
            departureFlightOptionRepository.saveAndFlush(departureFlightOption);
            departure = TourDepartureResourceIT.createEntity(em);
        } else {
            departure = TestUtil.findAll(em, TourDeparture.class).get(0);
        }
        em.persist(departure);
        em.flush();
        departureFlightOption.setDeparture(departure);
        departureFlightOptionRepository.saveAndFlush(departureFlightOption);
        Long departureId = departure.getId();
        // Get all the departureFlightOptionList where departure equals to departureId
        defaultDepartureFlightOptionShouldBeFound("departureId.equals=" + departureId);

        // Get all the departureFlightOptionList where departure equals to (departureId + 1)
        defaultDepartureFlightOptionShouldNotBeFound("departureId.equals=" + (departureId + 1));
    }

    @Test
    @Transactional
    void getAllDepartureFlightOptionsByFlightFareIsEqualToSomething() throws Exception {
        FlightFare flightFare;
        if (TestUtil.findAll(em, FlightFare.class).isEmpty()) {
            departureFlightOptionRepository.saveAndFlush(departureFlightOption);
            flightFare = FlightFareResourceIT.createEntity(em);
        } else {
            flightFare = TestUtil.findAll(em, FlightFare.class).get(0);
        }
        em.persist(flightFare);
        em.flush();
        departureFlightOption.setFlightFare(flightFare);
        departureFlightOptionRepository.saveAndFlush(departureFlightOption);
        Long flightFareId = flightFare.getId();
        // Get all the departureFlightOptionList where flightFare equals to flightFareId
        defaultDepartureFlightOptionShouldBeFound("flightFareId.equals=" + flightFareId);

        // Get all the departureFlightOptionList where flightFare equals to (flightFareId + 1)
        defaultDepartureFlightOptionShouldNotBeFound("flightFareId.equals=" + (flightFareId + 1));
    }

    private void defaultDepartureFlightOptionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDepartureFlightOptionShouldBeFound(shouldBeFound);
        defaultDepartureFlightOptionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDepartureFlightOptionShouldBeFound(String filter) throws Exception {
        restDepartureFlightOptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(departureFlightOption.getId().intValue())))
            .andExpect(jsonPath("$.[*].extraPrice").value(hasItem(sameNumber(DEFAULT_EXTRA_PRICE))))
            .andExpect(jsonPath("$.[*].isDefault").value(hasItem(DEFAULT_IS_DEFAULT)));

        // Check, that the count call also returns 1
        restDepartureFlightOptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDepartureFlightOptionShouldNotBeFound(String filter) throws Exception {
        restDepartureFlightOptionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDepartureFlightOptionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDepartureFlightOption() throws Exception {
        // Get the departureFlightOption
        restDepartureFlightOptionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDepartureFlightOption() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the departureFlightOption
        DepartureFlightOption updatedDepartureFlightOption = departureFlightOptionRepository
            .findById(departureFlightOption.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedDepartureFlightOption are not directly saved in db
        em.detach(updatedDepartureFlightOption);
        updatedDepartureFlightOption.extraPrice(UPDATED_EXTRA_PRICE).isDefault(UPDATED_IS_DEFAULT);
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(updatedDepartureFlightOption);

        restDepartureFlightOptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, departureFlightOptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(departureFlightOptionDTO))
            )
            .andExpect(status().isOk());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDepartureFlightOptionToMatchAllProperties(updatedDepartureFlightOption);
    }

    @Test
    @Transactional
    void putNonExistingDepartureFlightOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureFlightOption.setId(longCount.incrementAndGet());

        // Create the DepartureFlightOption
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDepartureFlightOptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, departureFlightOptionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(departureFlightOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDepartureFlightOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureFlightOption.setId(longCount.incrementAndGet());

        // Create the DepartureFlightOption
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureFlightOptionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(departureFlightOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDepartureFlightOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureFlightOption.setId(longCount.incrementAndGet());

        // Create the DepartureFlightOption
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureFlightOptionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(departureFlightOptionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDepartureFlightOptionWithPatch() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the departureFlightOption using partial update
        DepartureFlightOption partialUpdatedDepartureFlightOption = new DepartureFlightOption();
        partialUpdatedDepartureFlightOption.setId(departureFlightOption.getId());

        restDepartureFlightOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDepartureFlightOption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDepartureFlightOption))
            )
            .andExpect(status().isOk());

        // Validate the DepartureFlightOption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDepartureFlightOptionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDepartureFlightOption, departureFlightOption),
            getPersistedDepartureFlightOption(departureFlightOption)
        );
    }

    @Test
    @Transactional
    void fullUpdateDepartureFlightOptionWithPatch() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the departureFlightOption using partial update
        DepartureFlightOption partialUpdatedDepartureFlightOption = new DepartureFlightOption();
        partialUpdatedDepartureFlightOption.setId(departureFlightOption.getId());

        partialUpdatedDepartureFlightOption.extraPrice(UPDATED_EXTRA_PRICE).isDefault(UPDATED_IS_DEFAULT);

        restDepartureFlightOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDepartureFlightOption.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDepartureFlightOption))
            )
            .andExpect(status().isOk());

        // Validate the DepartureFlightOption in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDepartureFlightOptionUpdatableFieldsEquals(
            partialUpdatedDepartureFlightOption,
            getPersistedDepartureFlightOption(partialUpdatedDepartureFlightOption)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDepartureFlightOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureFlightOption.setId(longCount.incrementAndGet());

        // Create the DepartureFlightOption
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDepartureFlightOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, departureFlightOptionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(departureFlightOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDepartureFlightOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureFlightOption.setId(longCount.incrementAndGet());

        // Create the DepartureFlightOption
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureFlightOptionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(departureFlightOptionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDepartureFlightOption() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        departureFlightOption.setId(longCount.incrementAndGet());

        // Create the DepartureFlightOption
        DepartureFlightOptionDTO departureFlightOptionDTO = departureFlightOptionMapper.toDto(departureFlightOption);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDepartureFlightOptionMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(departureFlightOptionDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the DepartureFlightOption in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDepartureFlightOption() throws Exception {
        // Initialize the database
        insertedDepartureFlightOption = departureFlightOptionRepository.saveAndFlush(departureFlightOption);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the departureFlightOption
        restDepartureFlightOptionMockMvc
            .perform(delete(ENTITY_API_URL_ID, departureFlightOption.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return departureFlightOptionRepository.count();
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

    protected DepartureFlightOption getPersistedDepartureFlightOption(DepartureFlightOption departureFlightOption) {
        return departureFlightOptionRepository.findById(departureFlightOption.getId()).orElseThrow();
    }

    protected void assertPersistedDepartureFlightOptionToMatchAllProperties(DepartureFlightOption expectedDepartureFlightOption) {
        assertDepartureFlightOptionAllPropertiesEquals(
            expectedDepartureFlightOption,
            getPersistedDepartureFlightOption(expectedDepartureFlightOption)
        );
    }

    protected void assertPersistedDepartureFlightOptionToMatchUpdatableProperties(DepartureFlightOption expectedDepartureFlightOption) {
        assertDepartureFlightOptionAllUpdatablePropertiesEquals(
            expectedDepartureFlightOption,
            getPersistedDepartureFlightOption(expectedDepartureFlightOption)
        );
    }
}
