package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.CustomerProfileAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.CustomerProfile;
import com.java.gindevp.repository.CustomerProfileRepository;
import com.java.gindevp.repository.UserRepository;
import com.java.gindevp.service.CustomerProfileService;
import com.java.gindevp.service.dto.CustomerProfileDTO;
import com.java.gindevp.service.mapper.CustomerProfileMapper;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.ZoneId;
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
 * Integration tests for the {@link CustomerProfileResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class CustomerProfileResourceIT {

    private static final String DEFAULT_FULL_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FULL_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DATE_OF_BIRTH = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DATE_OF_BIRTH = LocalDate.now(ZoneId.systemDefault());

    private static final String DEFAULT_GENDER = "AAAAAAAAAA";
    private static final String UPDATED_GENDER = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final byte[] DEFAULT_AVATAR = TestUtil.createByteArray(1, "0");
    private static final byte[] UPDATED_AVATAR = TestUtil.createByteArray(1, "1");
    private static final String DEFAULT_AVATAR_CONTENT_TYPE = "image/jpg";
    private static final String UPDATED_AVATAR_CONTENT_TYPE = "image/png";

    private static final String ENTITY_API_URL = "/api/customer-profiles";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private CustomerProfileRepository customerProfileRepositoryMock;

    @Autowired
    private CustomerProfileMapper customerProfileMapper;

    @Mock
    private CustomerProfileService customerProfileServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restCustomerProfileMockMvc;

    private CustomerProfile customerProfile;

    private CustomerProfile insertedCustomerProfile;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CustomerProfile createEntity() {
        return new CustomerProfile()
            .fullName(DEFAULT_FULL_NAME)
            .phone(DEFAULT_PHONE)
            .dateOfBirth(DEFAULT_DATE_OF_BIRTH)
            .gender(DEFAULT_GENDER)
            .address(DEFAULT_ADDRESS)
            .avatar(DEFAULT_AVATAR)
            .avatarContentType(DEFAULT_AVATAR_CONTENT_TYPE);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static CustomerProfile createUpdatedEntity() {
        return new CustomerProfile()
            .fullName(UPDATED_FULL_NAME)
            .phone(UPDATED_PHONE)
            .dateOfBirth(UPDATED_DATE_OF_BIRTH)
            .gender(UPDATED_GENDER)
            .address(UPDATED_ADDRESS)
            .avatar(UPDATED_AVATAR)
            .avatarContentType(UPDATED_AVATAR_CONTENT_TYPE);
    }

    @BeforeEach
    public void initTest() {
        customerProfile = createEntity();
    }

    @AfterEach
    public void cleanup() {
        if (insertedCustomerProfile != null) {
            customerProfileRepository.delete(insertedCustomerProfile);
            insertedCustomerProfile = null;
        }
    }

    @Test
    @Transactional
    void createCustomerProfile() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the CustomerProfile
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);
        var returnedCustomerProfileDTO = om.readValue(
            restCustomerProfileMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customerProfileDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            CustomerProfileDTO.class
        );

        // Validate the CustomerProfile in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedCustomerProfile = customerProfileMapper.toEntity(returnedCustomerProfileDTO);
        assertCustomerProfileUpdatableFieldsEquals(returnedCustomerProfile, getPersistedCustomerProfile(returnedCustomerProfile));

        insertedCustomerProfile = returnedCustomerProfile;
    }

    @Test
    @Transactional
    void createCustomerProfileWithExistingId() throws Exception {
        // Create the CustomerProfile with an existing ID
        customerProfile.setId(1L);
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restCustomerProfileMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customerProfileDTO)))
            .andExpect(status().isBadRequest());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFullNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        customerProfile.setFullName(null);

        // Create the CustomerProfile, which fails.
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        restCustomerProfileMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customerProfileDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllCustomerProfiles() throws Exception {
        // Initialize the database
        insertedCustomerProfile = customerProfileRepository.saveAndFlush(customerProfile);

        // Get all the customerProfileList
        restCustomerProfileMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(customerProfile.getId().intValue())))
            .andExpect(jsonPath("$.[*].fullName").value(hasItem(DEFAULT_FULL_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].dateOfBirth").value(hasItem(DEFAULT_DATE_OF_BIRTH.toString())))
            .andExpect(jsonPath("$.[*].gender").value(hasItem(DEFAULT_GENDER)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].avatarContentType").value(hasItem(DEFAULT_AVATAR_CONTENT_TYPE)))
            .andExpect(jsonPath("$.[*].avatar").value(hasItem(Base64.getEncoder().encodeToString(DEFAULT_AVATAR))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCustomerProfilesWithEagerRelationshipsIsEnabled() throws Exception {
        when(customerProfileServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCustomerProfileMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(customerProfileServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllCustomerProfilesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(customerProfileServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restCustomerProfileMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(customerProfileRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getCustomerProfile() throws Exception {
        // Initialize the database
        insertedCustomerProfile = customerProfileRepository.saveAndFlush(customerProfile);

        // Get the customerProfile
        restCustomerProfileMockMvc
            .perform(get(ENTITY_API_URL_ID, customerProfile.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(customerProfile.getId().intValue()))
            .andExpect(jsonPath("$.fullName").value(DEFAULT_FULL_NAME))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.dateOfBirth").value(DEFAULT_DATE_OF_BIRTH.toString()))
            .andExpect(jsonPath("$.gender").value(DEFAULT_GENDER))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.avatarContentType").value(DEFAULT_AVATAR_CONTENT_TYPE))
            .andExpect(jsonPath("$.avatar").value(Base64.getEncoder().encodeToString(DEFAULT_AVATAR)));
    }

    @Test
    @Transactional
    void getNonExistingCustomerProfile() throws Exception {
        // Get the customerProfile
        restCustomerProfileMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingCustomerProfile() throws Exception {
        // Initialize the database
        insertedCustomerProfile = customerProfileRepository.saveAndFlush(customerProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customerProfile
        CustomerProfile updatedCustomerProfile = customerProfileRepository.findById(customerProfile.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedCustomerProfile are not directly saved in db
        em.detach(updatedCustomerProfile);
        updatedCustomerProfile
            .fullName(UPDATED_FULL_NAME)
            .phone(UPDATED_PHONE)
            .dateOfBirth(UPDATED_DATE_OF_BIRTH)
            .gender(UPDATED_GENDER)
            .address(UPDATED_ADDRESS)
            .avatar(UPDATED_AVATAR)
            .avatarContentType(UPDATED_AVATAR_CONTENT_TYPE);
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(updatedCustomerProfile);

        restCustomerProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, customerProfileDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customerProfileDTO))
            )
            .andExpect(status().isOk());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedCustomerProfileToMatchAllProperties(updatedCustomerProfile);
    }

    @Test
    @Transactional
    void putNonExistingCustomerProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerProfile.setId(longCount.incrementAndGet());

        // Create the CustomerProfile
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCustomerProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, customerProfileDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customerProfileDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchCustomerProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerProfile.setId(longCount.incrementAndGet());

        // Create the CustomerProfile
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerProfileMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(customerProfileDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamCustomerProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerProfile.setId(longCount.incrementAndGet());

        // Create the CustomerProfile
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerProfileMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(customerProfileDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateCustomerProfileWithPatch() throws Exception {
        // Initialize the database
        insertedCustomerProfile = customerProfileRepository.saveAndFlush(customerProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customerProfile using partial update
        CustomerProfile partialUpdatedCustomerProfile = new CustomerProfile();
        partialUpdatedCustomerProfile.setId(customerProfile.getId());

        partialUpdatedCustomerProfile.fullName(UPDATED_FULL_NAME).dateOfBirth(UPDATED_DATE_OF_BIRTH).gender(UPDATED_GENDER);

        restCustomerProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCustomerProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCustomerProfile))
            )
            .andExpect(status().isOk());

        // Validate the CustomerProfile in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCustomerProfileUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedCustomerProfile, customerProfile),
            getPersistedCustomerProfile(customerProfile)
        );
    }

    @Test
    @Transactional
    void fullUpdateCustomerProfileWithPatch() throws Exception {
        // Initialize the database
        insertedCustomerProfile = customerProfileRepository.saveAndFlush(customerProfile);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the customerProfile using partial update
        CustomerProfile partialUpdatedCustomerProfile = new CustomerProfile();
        partialUpdatedCustomerProfile.setId(customerProfile.getId());

        partialUpdatedCustomerProfile
            .fullName(UPDATED_FULL_NAME)
            .phone(UPDATED_PHONE)
            .dateOfBirth(UPDATED_DATE_OF_BIRTH)
            .gender(UPDATED_GENDER)
            .address(UPDATED_ADDRESS)
            .avatar(UPDATED_AVATAR)
            .avatarContentType(UPDATED_AVATAR_CONTENT_TYPE);

        restCustomerProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedCustomerProfile.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedCustomerProfile))
            )
            .andExpect(status().isOk());

        // Validate the CustomerProfile in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertCustomerProfileUpdatableFieldsEquals(
            partialUpdatedCustomerProfile,
            getPersistedCustomerProfile(partialUpdatedCustomerProfile)
        );
    }

    @Test
    @Transactional
    void patchNonExistingCustomerProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerProfile.setId(longCount.incrementAndGet());

        // Create the CustomerProfile
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restCustomerProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, customerProfileDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(customerProfileDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchCustomerProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerProfile.setId(longCount.incrementAndGet());

        // Create the CustomerProfile
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerProfileMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(customerProfileDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamCustomerProfile() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        customerProfile.setId(longCount.incrementAndGet());

        // Create the CustomerProfile
        CustomerProfileDTO customerProfileDTO = customerProfileMapper.toDto(customerProfile);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restCustomerProfileMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(customerProfileDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the CustomerProfile in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteCustomerProfile() throws Exception {
        // Initialize the database
        insertedCustomerProfile = customerProfileRepository.saveAndFlush(customerProfile);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the customerProfile
        restCustomerProfileMockMvc
            .perform(delete(ENTITY_API_URL_ID, customerProfile.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return customerProfileRepository.count();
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

    protected CustomerProfile getPersistedCustomerProfile(CustomerProfile customerProfile) {
        return customerProfileRepository.findById(customerProfile.getId()).orElseThrow();
    }

    protected void assertPersistedCustomerProfileToMatchAllProperties(CustomerProfile expectedCustomerProfile) {
        assertCustomerProfileAllPropertiesEquals(expectedCustomerProfile, getPersistedCustomerProfile(expectedCustomerProfile));
    }

    protected void assertPersistedCustomerProfileToMatchUpdatableProperties(CustomerProfile expectedCustomerProfile) {
        assertCustomerProfileAllUpdatablePropertiesEquals(expectedCustomerProfile, getPersistedCustomerProfile(expectedCustomerProfile));
    }
}
