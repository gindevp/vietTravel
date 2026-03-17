package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.ContactRequestAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.ContactRequest;
import com.java.gindevp.domain.User;
import com.java.gindevp.domain.enumeration.ContactStatus;
import com.java.gindevp.domain.enumeration.ContactType;
import com.java.gindevp.repository.ContactRequestRepository;
import com.java.gindevp.repository.UserRepository;
import com.java.gindevp.service.ContactRequestService;
import com.java.gindevp.service.dto.ContactRequestDTO;
import com.java.gindevp.service.mapper.ContactRequestMapper;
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
 * Integration tests for the {@link ContactRequestResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ContactRequestResourceIT {

    private static final String DEFAULT_FULL_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FULL_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_SUBJECT = "AAAAAAAAAA";
    private static final String UPDATED_SUBJECT = "BBBBBBBBBB";

    private static final String DEFAULT_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_MESSAGE = "BBBBBBBBBB";

    private static final ContactType DEFAULT_CONTACT_TYPE = ContactType.CONSULTATION;
    private static final ContactType UPDATED_CONTACT_TYPE = ContactType.COMPLAINT;

    private static final ContactStatus DEFAULT_STATUS = ContactStatus.NEW;
    private static final ContactStatus UPDATED_STATUS = ContactStatus.IN_PROGRESS;

    private static final String DEFAULT_RESPONSE_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_RESPONSE_TEXT = "BBBBBBBBBB";

    private static final Instant DEFAULT_RESPONDED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_RESPONDED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String ENTITY_API_URL = "/api/contact-requests";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ContactRequestRepository contactRequestRepository;

    @Autowired
    private UserRepository userRepository;

    @Mock
    private ContactRequestRepository contactRequestRepositoryMock;

    @Autowired
    private ContactRequestMapper contactRequestMapper;

    @Mock
    private ContactRequestService contactRequestServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restContactRequestMockMvc;

    private ContactRequest contactRequest;

    private ContactRequest insertedContactRequest;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ContactRequest createEntity() {
        return new ContactRequest()
            .fullName(DEFAULT_FULL_NAME)
            .email(DEFAULT_EMAIL)
            .phone(DEFAULT_PHONE)
            .subject(DEFAULT_SUBJECT)
            .message(DEFAULT_MESSAGE)
            .contactType(DEFAULT_CONTACT_TYPE)
            .status(DEFAULT_STATUS)
            .responseText(DEFAULT_RESPONSE_TEXT)
            .respondedAt(DEFAULT_RESPONDED_AT);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ContactRequest createUpdatedEntity() {
        return new ContactRequest()
            .fullName(UPDATED_FULL_NAME)
            .email(UPDATED_EMAIL)
            .phone(UPDATED_PHONE)
            .subject(UPDATED_SUBJECT)
            .message(UPDATED_MESSAGE)
            .contactType(UPDATED_CONTACT_TYPE)
            .status(UPDATED_STATUS)
            .responseText(UPDATED_RESPONSE_TEXT)
            .respondedAt(UPDATED_RESPONDED_AT);
    }

    @BeforeEach
    public void initTest() {
        contactRequest = createEntity();
    }

    @AfterEach
    public void cleanup() {
        if (insertedContactRequest != null) {
            contactRequestRepository.delete(insertedContactRequest);
            insertedContactRequest = null;
        }
    }

    @Test
    @Transactional
    void createContactRequest() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ContactRequest
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);
        var returnedContactRequestDTO = om.readValue(
            restContactRequestMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactRequestDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ContactRequestDTO.class
        );

        // Validate the ContactRequest in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedContactRequest = contactRequestMapper.toEntity(returnedContactRequestDTO);
        assertContactRequestUpdatableFieldsEquals(returnedContactRequest, getPersistedContactRequest(returnedContactRequest));

        insertedContactRequest = returnedContactRequest;
    }

    @Test
    @Transactional
    void createContactRequestWithExistingId() throws Exception {
        // Create the ContactRequest with an existing ID
        contactRequest.setId(1L);
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restContactRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactRequestDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFullNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        contactRequest.setFullName(null);

        // Create the ContactRequest, which fails.
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        restContactRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactRequestDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEmailIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        contactRequest.setEmail(null);

        // Create the ContactRequest, which fails.
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        restContactRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactRequestDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkContactTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        contactRequest.setContactType(null);

        // Create the ContactRequest, which fails.
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        restContactRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactRequestDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        contactRequest.setStatus(null);

        // Create the ContactRequest, which fails.
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        restContactRequestMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactRequestDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllContactRequests() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList
        restContactRequestMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(contactRequest.getId().intValue())))
            .andExpect(jsonPath("$.[*].fullName").value(hasItem(DEFAULT_FULL_NAME)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].subject").value(hasItem(DEFAULT_SUBJECT)))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].contactType").value(hasItem(DEFAULT_CONTACT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].responseText").value(hasItem(DEFAULT_RESPONSE_TEXT)))
            .andExpect(jsonPath("$.[*].respondedAt").value(hasItem(DEFAULT_RESPONDED_AT.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllContactRequestsWithEagerRelationshipsIsEnabled() throws Exception {
        when(contactRequestServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restContactRequestMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(contactRequestServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllContactRequestsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(contactRequestServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restContactRequestMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(contactRequestRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getContactRequest() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get the contactRequest
        restContactRequestMockMvc
            .perform(get(ENTITY_API_URL_ID, contactRequest.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(contactRequest.getId().intValue()))
            .andExpect(jsonPath("$.fullName").value(DEFAULT_FULL_NAME))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.subject").value(DEFAULT_SUBJECT))
            .andExpect(jsonPath("$.message").value(DEFAULT_MESSAGE))
            .andExpect(jsonPath("$.contactType").value(DEFAULT_CONTACT_TYPE.toString()))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.responseText").value(DEFAULT_RESPONSE_TEXT))
            .andExpect(jsonPath("$.respondedAt").value(DEFAULT_RESPONDED_AT.toString()));
    }

    @Test
    @Transactional
    void getContactRequestsByIdFiltering() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        Long id = contactRequest.getId();

        defaultContactRequestFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultContactRequestFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultContactRequestFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllContactRequestsByFullNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where fullName equals to
        defaultContactRequestFiltering("fullName.equals=" + DEFAULT_FULL_NAME, "fullName.equals=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllContactRequestsByFullNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where fullName in
        defaultContactRequestFiltering("fullName.in=" + DEFAULT_FULL_NAME + "," + UPDATED_FULL_NAME, "fullName.in=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllContactRequestsByFullNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where fullName is not null
        defaultContactRequestFiltering("fullName.specified=true", "fullName.specified=false");
    }

    @Test
    @Transactional
    void getAllContactRequestsByFullNameContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where fullName contains
        defaultContactRequestFiltering("fullName.contains=" + DEFAULT_FULL_NAME, "fullName.contains=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllContactRequestsByFullNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where fullName does not contain
        defaultContactRequestFiltering("fullName.doesNotContain=" + UPDATED_FULL_NAME, "fullName.doesNotContain=" + DEFAULT_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllContactRequestsByEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where email equals to
        defaultContactRequestFiltering("email.equals=" + DEFAULT_EMAIL, "email.equals=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllContactRequestsByEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where email in
        defaultContactRequestFiltering("email.in=" + DEFAULT_EMAIL + "," + UPDATED_EMAIL, "email.in=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllContactRequestsByEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where email is not null
        defaultContactRequestFiltering("email.specified=true", "email.specified=false");
    }

    @Test
    @Transactional
    void getAllContactRequestsByEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where email contains
        defaultContactRequestFiltering("email.contains=" + DEFAULT_EMAIL, "email.contains=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllContactRequestsByEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where email does not contain
        defaultContactRequestFiltering("email.doesNotContain=" + UPDATED_EMAIL, "email.doesNotContain=" + DEFAULT_EMAIL);
    }

    @Test
    @Transactional
    void getAllContactRequestsByPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where phone equals to
        defaultContactRequestFiltering("phone.equals=" + DEFAULT_PHONE, "phone.equals=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllContactRequestsByPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where phone in
        defaultContactRequestFiltering("phone.in=" + DEFAULT_PHONE + "," + UPDATED_PHONE, "phone.in=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllContactRequestsByPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where phone is not null
        defaultContactRequestFiltering("phone.specified=true", "phone.specified=false");
    }

    @Test
    @Transactional
    void getAllContactRequestsByPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where phone contains
        defaultContactRequestFiltering("phone.contains=" + DEFAULT_PHONE, "phone.contains=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllContactRequestsByPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where phone does not contain
        defaultContactRequestFiltering("phone.doesNotContain=" + UPDATED_PHONE, "phone.doesNotContain=" + DEFAULT_PHONE);
    }

    @Test
    @Transactional
    void getAllContactRequestsBySubjectIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where subject equals to
        defaultContactRequestFiltering("subject.equals=" + DEFAULT_SUBJECT, "subject.equals=" + UPDATED_SUBJECT);
    }

    @Test
    @Transactional
    void getAllContactRequestsBySubjectIsInShouldWork() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where subject in
        defaultContactRequestFiltering("subject.in=" + DEFAULT_SUBJECT + "," + UPDATED_SUBJECT, "subject.in=" + UPDATED_SUBJECT);
    }

    @Test
    @Transactional
    void getAllContactRequestsBySubjectIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where subject is not null
        defaultContactRequestFiltering("subject.specified=true", "subject.specified=false");
    }

    @Test
    @Transactional
    void getAllContactRequestsBySubjectContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where subject contains
        defaultContactRequestFiltering("subject.contains=" + DEFAULT_SUBJECT, "subject.contains=" + UPDATED_SUBJECT);
    }

    @Test
    @Transactional
    void getAllContactRequestsBySubjectNotContainsSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where subject does not contain
        defaultContactRequestFiltering("subject.doesNotContain=" + UPDATED_SUBJECT, "subject.doesNotContain=" + DEFAULT_SUBJECT);
    }

    @Test
    @Transactional
    void getAllContactRequestsByContactTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where contactType equals to
        defaultContactRequestFiltering("contactType.equals=" + DEFAULT_CONTACT_TYPE, "contactType.equals=" + UPDATED_CONTACT_TYPE);
    }

    @Test
    @Transactional
    void getAllContactRequestsByContactTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where contactType in
        defaultContactRequestFiltering(
            "contactType.in=" + DEFAULT_CONTACT_TYPE + "," + UPDATED_CONTACT_TYPE,
            "contactType.in=" + UPDATED_CONTACT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllContactRequestsByContactTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where contactType is not null
        defaultContactRequestFiltering("contactType.specified=true", "contactType.specified=false");
    }

    @Test
    @Transactional
    void getAllContactRequestsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where status equals to
        defaultContactRequestFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllContactRequestsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where status in
        defaultContactRequestFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllContactRequestsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where status is not null
        defaultContactRequestFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllContactRequestsByRespondedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where respondedAt equals to
        defaultContactRequestFiltering("respondedAt.equals=" + DEFAULT_RESPONDED_AT, "respondedAt.equals=" + UPDATED_RESPONDED_AT);
    }

    @Test
    @Transactional
    void getAllContactRequestsByRespondedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where respondedAt in
        defaultContactRequestFiltering(
            "respondedAt.in=" + DEFAULT_RESPONDED_AT + "," + UPDATED_RESPONDED_AT,
            "respondedAt.in=" + UPDATED_RESPONDED_AT
        );
    }

    @Test
    @Transactional
    void getAllContactRequestsByRespondedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        // Get all the contactRequestList where respondedAt is not null
        defaultContactRequestFiltering("respondedAt.specified=true", "respondedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllContactRequestsByCustomerIsEqualToSomething() throws Exception {
        User customer;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            contactRequestRepository.saveAndFlush(contactRequest);
            customer = UserResourceIT.createEntity();
        } else {
            customer = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(customer);
        em.flush();
        contactRequest.setCustomer(customer);
        contactRequestRepository.saveAndFlush(contactRequest);
        Long customerId = customer.getId();
        // Get all the contactRequestList where customer equals to customerId
        defaultContactRequestShouldBeFound("customerId.equals=" + customerId);

        // Get all the contactRequestList where customer equals to (customerId + 1)
        defaultContactRequestShouldNotBeFound("customerId.equals=" + (customerId + 1));
    }

    @Test
    @Transactional
    void getAllContactRequestsByHandledByIsEqualToSomething() throws Exception {
        User handledBy;
        if (TestUtil.findAll(em, User.class).isEmpty()) {
            contactRequestRepository.saveAndFlush(contactRequest);
            handledBy = UserResourceIT.createEntity();
        } else {
            handledBy = TestUtil.findAll(em, User.class).get(0);
        }
        em.persist(handledBy);
        em.flush();
        contactRequest.setHandledBy(handledBy);
        contactRequestRepository.saveAndFlush(contactRequest);
        Long handledById = handledBy.getId();
        // Get all the contactRequestList where handledBy equals to handledById
        defaultContactRequestShouldBeFound("handledById.equals=" + handledById);

        // Get all the contactRequestList where handledBy equals to (handledById + 1)
        defaultContactRequestShouldNotBeFound("handledById.equals=" + (handledById + 1));
    }

    private void defaultContactRequestFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultContactRequestShouldBeFound(shouldBeFound);
        defaultContactRequestShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultContactRequestShouldBeFound(String filter) throws Exception {
        restContactRequestMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(contactRequest.getId().intValue())))
            .andExpect(jsonPath("$.[*].fullName").value(hasItem(DEFAULT_FULL_NAME)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].subject").value(hasItem(DEFAULT_SUBJECT)))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].contactType").value(hasItem(DEFAULT_CONTACT_TYPE.toString())))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].responseText").value(hasItem(DEFAULT_RESPONSE_TEXT)))
            .andExpect(jsonPath("$.[*].respondedAt").value(hasItem(DEFAULT_RESPONDED_AT.toString())));

        // Check, that the count call also returns 1
        restContactRequestMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultContactRequestShouldNotBeFound(String filter) throws Exception {
        restContactRequestMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restContactRequestMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingContactRequest() throws Exception {
        // Get the contactRequest
        restContactRequestMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingContactRequest() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the contactRequest
        ContactRequest updatedContactRequest = contactRequestRepository.findById(contactRequest.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedContactRequest are not directly saved in db
        em.detach(updatedContactRequest);
        updatedContactRequest
            .fullName(UPDATED_FULL_NAME)
            .email(UPDATED_EMAIL)
            .phone(UPDATED_PHONE)
            .subject(UPDATED_SUBJECT)
            .message(UPDATED_MESSAGE)
            .contactType(UPDATED_CONTACT_TYPE)
            .status(UPDATED_STATUS)
            .responseText(UPDATED_RESPONSE_TEXT)
            .respondedAt(UPDATED_RESPONDED_AT);
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(updatedContactRequest);

        restContactRequestMockMvc
            .perform(
                put(ENTITY_API_URL_ID, contactRequestDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(contactRequestDTO))
            )
            .andExpect(status().isOk());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedContactRequestToMatchAllProperties(updatedContactRequest);
    }

    @Test
    @Transactional
    void putNonExistingContactRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactRequest.setId(longCount.incrementAndGet());

        // Create the ContactRequest
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restContactRequestMockMvc
            .perform(
                put(ENTITY_API_URL_ID, contactRequestDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(contactRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchContactRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactRequest.setId(longCount.incrementAndGet());

        // Create the ContactRequest
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactRequestMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(contactRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamContactRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactRequest.setId(longCount.incrementAndGet());

        // Create the ContactRequest
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactRequestMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(contactRequestDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateContactRequestWithPatch() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the contactRequest using partial update
        ContactRequest partialUpdatedContactRequest = new ContactRequest();
        partialUpdatedContactRequest.setId(contactRequest.getId());

        partialUpdatedContactRequest.fullName(UPDATED_FULL_NAME).email(UPDATED_EMAIL).subject(UPDATED_SUBJECT).message(UPDATED_MESSAGE);

        restContactRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedContactRequest.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedContactRequest))
            )
            .andExpect(status().isOk());

        // Validate the ContactRequest in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertContactRequestUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedContactRequest, contactRequest),
            getPersistedContactRequest(contactRequest)
        );
    }

    @Test
    @Transactional
    void fullUpdateContactRequestWithPatch() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the contactRequest using partial update
        ContactRequest partialUpdatedContactRequest = new ContactRequest();
        partialUpdatedContactRequest.setId(contactRequest.getId());

        partialUpdatedContactRequest
            .fullName(UPDATED_FULL_NAME)
            .email(UPDATED_EMAIL)
            .phone(UPDATED_PHONE)
            .subject(UPDATED_SUBJECT)
            .message(UPDATED_MESSAGE)
            .contactType(UPDATED_CONTACT_TYPE)
            .status(UPDATED_STATUS)
            .responseText(UPDATED_RESPONSE_TEXT)
            .respondedAt(UPDATED_RESPONDED_AT);

        restContactRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedContactRequest.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedContactRequest))
            )
            .andExpect(status().isOk());

        // Validate the ContactRequest in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertContactRequestUpdatableFieldsEquals(partialUpdatedContactRequest, getPersistedContactRequest(partialUpdatedContactRequest));
    }

    @Test
    @Transactional
    void patchNonExistingContactRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactRequest.setId(longCount.incrementAndGet());

        // Create the ContactRequest
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restContactRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, contactRequestDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(contactRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchContactRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactRequest.setId(longCount.incrementAndGet());

        // Create the ContactRequest
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactRequestMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(contactRequestDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamContactRequest() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        contactRequest.setId(longCount.incrementAndGet());

        // Create the ContactRequest
        ContactRequestDTO contactRequestDTO = contactRequestMapper.toDto(contactRequest);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restContactRequestMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(contactRequestDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ContactRequest in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteContactRequest() throws Exception {
        // Initialize the database
        insertedContactRequest = contactRequestRepository.saveAndFlush(contactRequest);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the contactRequest
        restContactRequestMockMvc
            .perform(delete(ENTITY_API_URL_ID, contactRequest.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return contactRequestRepository.count();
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

    protected ContactRequest getPersistedContactRequest(ContactRequest contactRequest) {
        return contactRequestRepository.findById(contactRequest.getId()).orElseThrow();
    }

    protected void assertPersistedContactRequestToMatchAllProperties(ContactRequest expectedContactRequest) {
        assertContactRequestAllPropertiesEquals(expectedContactRequest, getPersistedContactRequest(expectedContactRequest));
    }

    protected void assertPersistedContactRequestToMatchUpdatableProperties(ContactRequest expectedContactRequest) {
        assertContactRequestAllUpdatablePropertiesEquals(expectedContactRequest, getPersistedContactRequest(expectedContactRequest));
    }
}
