package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.AirlineAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Airline;
import com.java.gindevp.domain.enumeration.AirlineStatus;
import com.java.gindevp.repository.AirlineRepository;
import com.java.gindevp.service.AirlineService;
import com.java.gindevp.service.dto.AirlineDTO;
import com.java.gindevp.service.mapper.AirlineMapper;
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
 * Integration tests for the {@link AirlineResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class AirlineResourceIT {

    private static final String DEFAULT_CODE = "AAAAAAAAAA";
    private static final String UPDATED_CODE = "BBBBBBBBBB";

    private static final String DEFAULT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_COUNTRY = "AAAAAAAAAA";
    private static final String UPDATED_COUNTRY = "BBBBBBBBBB";

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final byte[] DEFAULT_LOGO = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_LOGO = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_LOGO_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_LOGO_CONTENT_TYPE = "image/png";

    private static final AirlineStatus DEFAULT_STATUS = AirlineStatus.ACTIVE;
    private static final AirlineStatus UPDATED_STATUS = AirlineStatus.INACTIVE;

    private static final String ENTITY_API_URL = "/api/airlines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AirlineRepository airlineRepository;

    @Mock
    private AirlineRepository airlineRepositoryMock;

    @Autowired
    private AirlineMapper airlineMapper;

    @Mock
    private AirlineService airlineServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAirlineMockMvc;

    private Airline airline;

    private Airline insertedAirline;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Airline createEntity(EntityManager em) {
        Airline airline = new Airline()
            .code(DEFAULT_CODE)
            .name(DEFAULT_NAME)
            .country(DEFAULT_COUNTRY)
            .description(DEFAULT_DESCRIPTION)
            .logo(DEFAULT_LOGO)
            .logoContentType(DEFAULT_LOGO_CONTENT_TYPE)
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
        airline.setAgency(agency);
        return airline;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Airline createUpdatedEntity(EntityManager em) {
        Airline updatedAirline = new Airline()
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .country(UPDATED_COUNTRY)
            .description(UPDATED_DESCRIPTION)
            .logo(UPDATED_LOGO)
            .logoContentType(UPDATED_LOGO_CONTENT_TYPE)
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
        updatedAirline.setAgency(agency);
        return updatedAirline;
    }

    @BeforeEach
    public void initTest() {
        airline = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedAirline != null) {
            airlineRepository.delete(insertedAirline);
            insertedAirline = null;
        }
    }

    @Test
    @Transactional
    void createAirline() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Airline
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);
        var returnedAirlineDTO = om.readValue(
            restAirlineMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AirlineDTO.class
        );

        // Validate the Airline in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAirline = airlineMapper.toEntity(returnedAirlineDTO);
        assertAirlineUpdatableFieldsEquals(returnedAirline, getPersistedAirline(returnedAirline));

        insertedAirline = returnedAirline;
    }

    @Test
    @Transactional
    void createAirlineWithExistingId() throws Exception {
        // Create the Airline with an existing ID
        airline.setId(1L);
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAirlineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCodeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        airline.setCode(null);

        // Create the Airline, which fails.
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        restAirlineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        airline.setName(null);

        // Create the Airline, which fails.
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        restAirlineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        airline.setStatus(null);

        // Create the Airline, which fails.
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        restAirlineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAirlines() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList
        restAirlineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(airline.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(DEFAULT_COUNTRY)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].logoContentType").value(hasItem(DEFAULT_LOGO_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].logo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_LOGO))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAirlinesWithEagerRelationshipsIsEnabled() throws Exception {
        when(airlineServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAirlineMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(airlineServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAirlinesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(airlineServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAirlineMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(airlineRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getAirline() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get the airline
        restAirlineMockMvc
            .perform(get(ENTITY_API_URL_ID, airline.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(airline.getId().intValue()))
            .andExpect(jsonPath("$.code").value(DEFAULT_CODE))
            .andExpect(jsonPath("$.name").value(DEFAULT_NAME))
            .andExpect(jsonPath("$.country").value(DEFAULT_COUNTRY))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.logoContentType").value(DEFAULT_LOGO_CONTENT_TYPE))
            .andExpect(jsonPath("$.logo").value(Base64.getEncoder().encodeToString(DEFAULT_LOGO)))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()));
    }

    @Test
    @Transactional
    void getAirlinesByIdFiltering() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        Long id = airline.getId();

        defaultAirlineFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAirlineFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAirlineFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAirlinesByCodeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where code equals to
        defaultAirlineFiltering("code.equals=" + DEFAULT_CODE, "code.equals=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAirlinesByCodeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where code in
        defaultAirlineFiltering("code.in=" + DEFAULT_CODE + "," + UPDATED_CODE, "code.in=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAirlinesByCodeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where code is not null
        defaultAirlineFiltering("code.specified=true", "code.specified=false");
    }

    @Test
    @Transactional
    void getAllAirlinesByCodeContainsSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where code contains
        defaultAirlineFiltering("code.contains=" + DEFAULT_CODE, "code.contains=" + UPDATED_CODE);
    }

    @Test
    @Transactional
    void getAllAirlinesByCodeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where code does not contain
        defaultAirlineFiltering("code.doesNotContain=" + UPDATED_CODE, "code.doesNotContain=" + DEFAULT_CODE);
    }

    @Test
    @Transactional
    void getAllAirlinesByNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where name equals to
        defaultAirlineFiltering("name.equals=" + DEFAULT_NAME, "name.equals=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllAirlinesByNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where name in
        defaultAirlineFiltering("name.in=" + DEFAULT_NAME + "," + UPDATED_NAME, "name.in=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllAirlinesByNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where name is not null
        defaultAirlineFiltering("name.specified=true", "name.specified=false");
    }

    @Test
    @Transactional
    void getAllAirlinesByNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where name contains
        defaultAirlineFiltering("name.contains=" + DEFAULT_NAME, "name.contains=" + UPDATED_NAME);
    }

    @Test
    @Transactional
    void getAllAirlinesByNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where name does not contain
        defaultAirlineFiltering("name.doesNotContain=" + UPDATED_NAME, "name.doesNotContain=" + DEFAULT_NAME);
    }

    @Test
    @Transactional
    void getAllAirlinesByCountryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where country equals to
        defaultAirlineFiltering("country.equals=" + DEFAULT_COUNTRY, "country.equals=" + UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void getAllAirlinesByCountryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where country in
        defaultAirlineFiltering("country.in=" + DEFAULT_COUNTRY + "," + UPDATED_COUNTRY, "country.in=" + UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void getAllAirlinesByCountryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where country is not null
        defaultAirlineFiltering("country.specified=true", "country.specified=false");
    }

    @Test
    @Transactional
    void getAllAirlinesByCountryContainsSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where country contains
        defaultAirlineFiltering("country.contains=" + DEFAULT_COUNTRY, "country.contains=" + UPDATED_COUNTRY);
    }

    @Test
    @Transactional
    void getAllAirlinesByCountryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where country does not contain
        defaultAirlineFiltering("country.doesNotContain=" + UPDATED_COUNTRY, "country.doesNotContain=" + DEFAULT_COUNTRY);
    }

    @Test
    @Transactional
    void getAllAirlinesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where status equals to
        defaultAirlineFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAirlinesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where status in
        defaultAirlineFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAirlinesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        // Get all the airlineList where status is not null
        defaultAirlineFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllAirlinesByAgencyIsEqualToSomething() throws Exception {
        Agency agency;
        if (TestUtil.findAll(em, Agency.class).isEmpty()) {
            airlineRepository.saveAndFlush(airline);
            agency = AgencyResourceIT.createEntity(em);
        } else {
            agency = TestUtil.findAll(em, Agency.class).get(0);
        }
        em.persist(agency);
        em.flush();
        airline.setAgency(agency);
        airlineRepository.saveAndFlush(airline);
        Long agencyId = agency.getId();
        // Get all the airlineList where agency equals to agencyId
        defaultAirlineShouldBeFound("agencyId.equals=" + agencyId);

        // Get all the airlineList where agency equals to (agencyId + 1)
        defaultAirlineShouldNotBeFound("agencyId.equals=" + (agencyId + 1));
    }

    private void defaultAirlineFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAirlineShouldBeFound(shouldBeFound);
        defaultAirlineShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAirlineShouldBeFound(String filter) throws Exception {
        restAirlineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(airline.getId().intValue())))
            .andExpect(jsonPath("$.[*].code").value(hasItem(DEFAULT_CODE)))
            .andExpect(jsonPath("$.[*].name").value(hasItem(DEFAULT_NAME)))
            .andExpect(jsonPath("$.[*].country").value(hasItem(DEFAULT_COUNTRY)))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].logoContentType").value(hasItem(DEFAULT_LOGO_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].logo").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_LOGO))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())));

        // Check, that the count call also returns 1
        restAirlineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAirlineShouldNotBeFound(String filter) throws Exception {
        restAirlineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAirlineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAirline() throws Exception {
        // Get the airline
        restAirlineMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAirline() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the airline
        Airline updatedAirline = airlineRepository.findById(airline.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAirline are not directly saved in db
        em.detach(updatedAirline);
        updatedAirline
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .country(UPDATED_COUNTRY)
            .description(UPDATED_DESCRIPTION)
            .logo(UPDATED_LOGO)
            .logoContentType(UPDATED_LOGO_CONTENT_TYPE)
            .status(UPDATED_STATUS);
        AirlineDTO airlineDTO = airlineMapper.toDto(updatedAirline);

        restAirlineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, airlineDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO))
            )
            .andExpect(status().isOk());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAirlineToMatchAllProperties(updatedAirline);
    }

    @Test
    @Transactional
    void putNonExistingAirline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        airline.setId(longCount.incrementAndGet());

        // Create the Airline
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAirlineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, airlineDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAirline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        airline.setId(longCount.incrementAndGet());

        // Create the Airline
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAirlineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(airlineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAirline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        airline.setId(longCount.incrementAndGet());

        // Create the Airline
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAirlineMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(airlineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAirlineWithPatch() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the airline using partial update
        Airline partialUpdatedAirline = new Airline();
        partialUpdatedAirline.setId(airline.getId());

        partialUpdatedAirline.code(UPDATED_CODE).country(UPDATED_COUNTRY).description(UPDATED_DESCRIPTION);

        restAirlineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAirline.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAirline))
            )
            .andExpect(status().isOk());

        // Validate the Airline in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAirlineUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedAirline, airline), getPersistedAirline(airline));
    }

    @Test
    @Transactional
    void fullUpdateAirlineWithPatch() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the airline using partial update
        Airline partialUpdatedAirline = new Airline();
        partialUpdatedAirline.setId(airline.getId());

        partialUpdatedAirline
            .code(UPDATED_CODE)
            .name(UPDATED_NAME)
            .country(UPDATED_COUNTRY)
            .description(UPDATED_DESCRIPTION)
            .logo(UPDATED_LOGO)
            .logoContentType(UPDATED_LOGO_CONTENT_TYPE)
            .status(UPDATED_STATUS);

        restAirlineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAirline.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAirline))
            )
            .andExpect(status().isOk());

        // Validate the Airline in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAirlineUpdatableFieldsEquals(partialUpdatedAirline, getPersistedAirline(partialUpdatedAirline));
    }

    @Test
    @Transactional
    void patchNonExistingAirline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        airline.setId(longCount.incrementAndGet());

        // Create the Airline
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAirlineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, airlineDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(airlineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAirline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        airline.setId(longCount.incrementAndGet());

        // Create the Airline
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAirlineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(airlineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAirline() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        airline.setId(longCount.incrementAndGet());

        // Create the Airline
        AirlineDTO airlineDTO = airlineMapper.toDto(airline);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAirlineMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(airlineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Airline in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAirline() throws Exception {
        // Initialize the database
        insertedAirline = airlineRepository.saveAndFlush(airline);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the airline
        restAirlineMockMvc
            .perform(delete(ENTITY_API_URL_ID, airline.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return airlineRepository.count();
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

    protected Airline getPersistedAirline(Airline airline) {
        return airlineRepository.findById(airline.getId()).orElseThrow();
    }

    protected void assertPersistedAirlineToMatchAllProperties(Airline expectedAirline) {
        assertAirlineAllPropertiesEquals(expectedAirline, getPersistedAirline(expectedAirline));
    }

    protected void assertPersistedAirlineToMatchUpdatableProperties(Airline expectedAirline) {
        assertAirlineAllUpdatablePropertiesEquals(expectedAirline, getPersistedAirline(expectedAirline));
    }
}
