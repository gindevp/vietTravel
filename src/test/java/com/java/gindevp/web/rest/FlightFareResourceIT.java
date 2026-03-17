package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.FlightFareAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.java.gindevp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.Flight;
import com.java.gindevp.domain.FlightFare;
import com.java.gindevp.domain.enumeration.CabinClass;
import com.java.gindevp.repository.FlightFareRepository;
import com.java.gindevp.service.FlightFareService;
import com.java.gindevp.service.dto.FlightFareDTO;
import com.java.gindevp.service.mapper.FlightFareMapper;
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
 * Integration tests for the {@link FlightFareResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class FlightFareResourceIT {

    private static final CabinClass DEFAULT_CABIN_CLASS = CabinClass.ECONOMY;
    private static final CabinClass UPDATED_CABIN_CLASS = CabinClass.PREMIUM_ECONOMY;

    private static final String DEFAULT_FARE_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FARE_NAME = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_BASE_PRICE = new BigDecimal(0);
    private static final BigDecimal UPDATED_BASE_PRICE = new BigDecimal(1);

    private static final String DEFAULT_BAGGAGE_INFO = "AAAAAAAAAA";
    private static final String UPDATED_BAGGAGE_INFO = "BBBBBBBBBB";

    private static final String DEFAULT_FARE_NOTE = "AAAAAAAAAA";
    private static final String UPDATED_FARE_NOTE = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/flight-fares";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private FlightFareRepository flightFareRepository;

    @Mock
    private FlightFareRepository flightFareRepositoryMock;

    @Autowired
    private FlightFareMapper flightFareMapper;

    @Mock
    private FlightFareService flightFareServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restFlightFareMockMvc;

    private FlightFare flightFare;

    private FlightFare insertedFlightFare;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FlightFare createEntity(EntityManager em) {
        FlightFare flightFare = new FlightFare()
            .cabinClass(DEFAULT_CABIN_CLASS)
            .fareName(DEFAULT_FARE_NAME)
            .basePrice(DEFAULT_BASE_PRICE)
            .baggageInfo(DEFAULT_BAGGAGE_INFO)
            .fareNote(DEFAULT_FARE_NOTE);
        // Add required entity
        Flight flight;
        if (TestUtil.findAll(em, Flight.class).isEmpty()) {
            flight = FlightResourceIT.createEntity(em);
            em.persist(flight);
            em.flush();
        } else {
            flight = TestUtil.findAll(em, Flight.class).get(0);
        }
        flightFare.setFlight(flight);
        return flightFare;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static FlightFare createUpdatedEntity(EntityManager em) {
        FlightFare updatedFlightFare = new FlightFare()
            .cabinClass(UPDATED_CABIN_CLASS)
            .fareName(UPDATED_FARE_NAME)
            .basePrice(UPDATED_BASE_PRICE)
            .baggageInfo(UPDATED_BAGGAGE_INFO)
            .fareNote(UPDATED_FARE_NOTE);
        // Add required entity
        Flight flight;
        if (TestUtil.findAll(em, Flight.class).isEmpty()) {
            flight = FlightResourceIT.createUpdatedEntity(em);
            em.persist(flight);
            em.flush();
        } else {
            flight = TestUtil.findAll(em, Flight.class).get(0);
        }
        updatedFlightFare.setFlight(flight);
        return updatedFlightFare;
    }

    @BeforeEach
    public void initTest() {
        flightFare = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedFlightFare != null) {
            flightFareRepository.delete(insertedFlightFare);
            insertedFlightFare = null;
        }
    }

    @Test
    @Transactional
    void createFlightFare() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the FlightFare
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);
        var returnedFlightFareDTO = om.readValue(
            restFlightFareMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightFareDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            FlightFareDTO.class
        );

        // Validate the FlightFare in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedFlightFare = flightFareMapper.toEntity(returnedFlightFareDTO);
        assertFlightFareUpdatableFieldsEquals(returnedFlightFare, getPersistedFlightFare(returnedFlightFare));

        insertedFlightFare = returnedFlightFare;
    }

    @Test
    @Transactional
    void createFlightFareWithExistingId() throws Exception {
        // Create the FlightFare with an existing ID
        flightFare.setId(1L);
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restFlightFareMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightFareDTO)))
            .andExpect(status().isBadRequest());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCabinClassIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flightFare.setCabinClass(null);

        // Create the FlightFare, which fails.
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        restFlightFareMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightFareDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBasePriceIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        flightFare.setBasePrice(null);

        // Create the FlightFare, which fails.
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        restFlightFareMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightFareDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllFlightFares() throws Exception {
        // Initialize the database
        insertedFlightFare = flightFareRepository.saveAndFlush(flightFare);

        // Get all the flightFareList
        restFlightFareMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(flightFare.getId().intValue())))
            .andExpect(jsonPath("$.[*].cabinClass").value(hasItem(DEFAULT_CABIN_CLASS.toString())))
            .andExpect(jsonPath("$.[*].fareName").value(hasItem(DEFAULT_FARE_NAME)))
            .andExpect(jsonPath("$.[*].basePrice").value(hasItem(sameNumber(DEFAULT_BASE_PRICE))))
            .andExpect(jsonPath("$.[*].baggageInfo").value(hasItem(DEFAULT_BAGGAGE_INFO)))
            .andExpect(jsonPath("$.[*].fareNote").value(hasItem(DEFAULT_FARE_NOTE)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFlightFaresWithEagerRelationshipsIsEnabled() throws Exception {
        when(flightFareServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFlightFareMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(flightFareServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllFlightFaresWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(flightFareServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restFlightFareMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(flightFareRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getFlightFare() throws Exception {
        // Initialize the database
        insertedFlightFare = flightFareRepository.saveAndFlush(flightFare);

        // Get the flightFare
        restFlightFareMockMvc
            .perform(get(ENTITY_API_URL_ID, flightFare.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(flightFare.getId().intValue()))
            .andExpect(jsonPath("$.cabinClass").value(DEFAULT_CABIN_CLASS.toString()))
            .andExpect(jsonPath("$.fareName").value(DEFAULT_FARE_NAME))
            .andExpect(jsonPath("$.basePrice").value(sameNumber(DEFAULT_BASE_PRICE)))
            .andExpect(jsonPath("$.baggageInfo").value(DEFAULT_BAGGAGE_INFO))
            .andExpect(jsonPath("$.fareNote").value(DEFAULT_FARE_NOTE));
    }

    @Test
    @Transactional
    void getNonExistingFlightFare() throws Exception {
        // Get the flightFare
        restFlightFareMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingFlightFare() throws Exception {
        // Initialize the database
        insertedFlightFare = flightFareRepository.saveAndFlush(flightFare);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the flightFare
        FlightFare updatedFlightFare = flightFareRepository.findById(flightFare.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedFlightFare are not directly saved in db
        em.detach(updatedFlightFare);
        updatedFlightFare
            .cabinClass(UPDATED_CABIN_CLASS)
            .fareName(UPDATED_FARE_NAME)
            .basePrice(UPDATED_BASE_PRICE)
            .baggageInfo(UPDATED_BAGGAGE_INFO)
            .fareNote(UPDATED_FARE_NOTE);
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(updatedFlightFare);

        restFlightFareMockMvc
            .perform(
                put(ENTITY_API_URL_ID, flightFareDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(flightFareDTO))
            )
            .andExpect(status().isOk());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedFlightFareToMatchAllProperties(updatedFlightFare);
    }

    @Test
    @Transactional
    void putNonExistingFlightFare() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flightFare.setId(longCount.incrementAndGet());

        // Create the FlightFare
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFlightFareMockMvc
            .perform(
                put(ENTITY_API_URL_ID, flightFareDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(flightFareDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchFlightFare() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flightFare.setId(longCount.incrementAndGet());

        // Create the FlightFare
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightFareMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(flightFareDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamFlightFare() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flightFare.setId(longCount.incrementAndGet());

        // Create the FlightFare
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightFareMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(flightFareDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateFlightFareWithPatch() throws Exception {
        // Initialize the database
        insertedFlightFare = flightFareRepository.saveAndFlush(flightFare);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the flightFare using partial update
        FlightFare partialUpdatedFlightFare = new FlightFare();
        partialUpdatedFlightFare.setId(flightFare.getId());

        partialUpdatedFlightFare
            .cabinClass(UPDATED_CABIN_CLASS)
            .basePrice(UPDATED_BASE_PRICE)
            .baggageInfo(UPDATED_BAGGAGE_INFO)
            .fareNote(UPDATED_FARE_NOTE);

        restFlightFareMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFlightFare.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFlightFare))
            )
            .andExpect(status().isOk());

        // Validate the FlightFare in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFlightFareUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedFlightFare, flightFare),
            getPersistedFlightFare(flightFare)
        );
    }

    @Test
    @Transactional
    void fullUpdateFlightFareWithPatch() throws Exception {
        // Initialize the database
        insertedFlightFare = flightFareRepository.saveAndFlush(flightFare);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the flightFare using partial update
        FlightFare partialUpdatedFlightFare = new FlightFare();
        partialUpdatedFlightFare.setId(flightFare.getId());

        partialUpdatedFlightFare
            .cabinClass(UPDATED_CABIN_CLASS)
            .fareName(UPDATED_FARE_NAME)
            .basePrice(UPDATED_BASE_PRICE)
            .baggageInfo(UPDATED_BAGGAGE_INFO)
            .fareNote(UPDATED_FARE_NOTE);

        restFlightFareMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedFlightFare.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedFlightFare))
            )
            .andExpect(status().isOk());

        // Validate the FlightFare in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertFlightFareUpdatableFieldsEquals(partialUpdatedFlightFare, getPersistedFlightFare(partialUpdatedFlightFare));
    }

    @Test
    @Transactional
    void patchNonExistingFlightFare() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flightFare.setId(longCount.incrementAndGet());

        // Create the FlightFare
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restFlightFareMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, flightFareDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(flightFareDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchFlightFare() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flightFare.setId(longCount.incrementAndGet());

        // Create the FlightFare
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightFareMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(flightFareDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamFlightFare() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        flightFare.setId(longCount.incrementAndGet());

        // Create the FlightFare
        FlightFareDTO flightFareDTO = flightFareMapper.toDto(flightFare);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restFlightFareMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(flightFareDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the FlightFare in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteFlightFare() throws Exception {
        // Initialize the database
        insertedFlightFare = flightFareRepository.saveAndFlush(flightFare);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the flightFare
        restFlightFareMockMvc
            .perform(delete(ENTITY_API_URL_ID, flightFare.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return flightFareRepository.count();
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

    protected FlightFare getPersistedFlightFare(FlightFare flightFare) {
        return flightFareRepository.findById(flightFare.getId()).orElseThrow();
    }

    protected void assertPersistedFlightFareToMatchAllProperties(FlightFare expectedFlightFare) {
        assertFlightFareAllPropertiesEquals(expectedFlightFare, getPersistedFlightFare(expectedFlightFare));
    }

    protected void assertPersistedFlightFareToMatchUpdatableProperties(FlightFare expectedFlightFare) {
        assertFlightFareAllUpdatablePropertiesEquals(expectedFlightFare, getPersistedFlightFare(expectedFlightFare));
    }
}
