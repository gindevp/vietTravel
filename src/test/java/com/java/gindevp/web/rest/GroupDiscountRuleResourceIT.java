package com.java.gindevp.web.rest;

import static com.java.gindevp.domain.GroupDiscountRuleAsserts.*;
import static com.java.gindevp.web.rest.TestUtil.createUpdateProxyForBean;
import static com.java.gindevp.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.IntegrationTest;
import com.java.gindevp.domain.GroupDiscountRule;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.repository.GroupDiscountRuleRepository;
import com.java.gindevp.service.GroupDiscountRuleService;
import com.java.gindevp.service.dto.GroupDiscountRuleDTO;
import com.java.gindevp.service.mapper.GroupDiscountRuleMapper;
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
 * Integration tests for the {@link GroupDiscountRuleResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class GroupDiscountRuleResourceIT {

    private static final Integer DEFAULT_MIN_GUESTS = 1;
    private static final Integer UPDATED_MIN_GUESTS = 2;

    private static final Integer DEFAULT_MAX_GUESTS = 1;
    private static final Integer UPDATED_MAX_GUESTS = 2;

    private static final BigDecimal DEFAULT_DISCOUNT_PERCENT = new BigDecimal(0);
    private static final BigDecimal UPDATED_DISCOUNT_PERCENT = new BigDecimal(1);

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String ENTITY_API_URL = "/api/group-discount-rules";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private GroupDiscountRuleRepository groupDiscountRuleRepository;

    @Mock
    private GroupDiscountRuleRepository groupDiscountRuleRepositoryMock;

    @Autowired
    private GroupDiscountRuleMapper groupDiscountRuleMapper;

    @Mock
    private GroupDiscountRuleService groupDiscountRuleServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restGroupDiscountRuleMockMvc;

    private GroupDiscountRule groupDiscountRule;

    private GroupDiscountRule insertedGroupDiscountRule;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static GroupDiscountRule createEntity(EntityManager em) {
        GroupDiscountRule groupDiscountRule = new GroupDiscountRule()
            .minGuests(DEFAULT_MIN_GUESTS)
            .maxGuests(DEFAULT_MAX_GUESTS)
            .discountPercent(DEFAULT_DISCOUNT_PERCENT)
            .active(DEFAULT_ACTIVE);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        groupDiscountRule.setTour(tour);
        return groupDiscountRule;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static GroupDiscountRule createUpdatedEntity(EntityManager em) {
        GroupDiscountRule updatedGroupDiscountRule = new GroupDiscountRule()
            .minGuests(UPDATED_MIN_GUESTS)
            .maxGuests(UPDATED_MAX_GUESTS)
            .discountPercent(UPDATED_DISCOUNT_PERCENT)
            .active(UPDATED_ACTIVE);
        // Add required entity
        Tour tour;
        if (TestUtil.findAll(em, Tour.class).isEmpty()) {
            tour = TourResourceIT.createUpdatedEntity(em);
            em.persist(tour);
            em.flush();
        } else {
            tour = TestUtil.findAll(em, Tour.class).get(0);
        }
        updatedGroupDiscountRule.setTour(tour);
        return updatedGroupDiscountRule;
    }

    @BeforeEach
    public void initTest() {
        groupDiscountRule = createEntity(em);
    }

    @AfterEach
    public void cleanup() {
        if (insertedGroupDiscountRule != null) {
            groupDiscountRuleRepository.delete(insertedGroupDiscountRule);
            insertedGroupDiscountRule = null;
        }
    }

    @Test
    @Transactional
    void createGroupDiscountRule() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the GroupDiscountRule
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);
        var returnedGroupDiscountRuleDTO = om.readValue(
            restGroupDiscountRuleMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(groupDiscountRuleDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            GroupDiscountRuleDTO.class
        );

        // Validate the GroupDiscountRule in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedGroupDiscountRule = groupDiscountRuleMapper.toEntity(returnedGroupDiscountRuleDTO);
        assertGroupDiscountRuleUpdatableFieldsEquals(returnedGroupDiscountRule, getPersistedGroupDiscountRule(returnedGroupDiscountRule));

        insertedGroupDiscountRule = returnedGroupDiscountRule;
    }

    @Test
    @Transactional
    void createGroupDiscountRuleWithExistingId() throws Exception {
        // Create the GroupDiscountRule with an existing ID
        groupDiscountRule.setId(1L);
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restGroupDiscountRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(groupDiscountRuleDTO)))
            .andExpect(status().isBadRequest());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkMinGuestsIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        groupDiscountRule.setMinGuests(null);

        // Create the GroupDiscountRule, which fails.
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        restGroupDiscountRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(groupDiscountRuleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDiscountPercentIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        groupDiscountRule.setDiscountPercent(null);

        // Create the GroupDiscountRule, which fails.
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        restGroupDiscountRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(groupDiscountRuleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkActiveIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        groupDiscountRule.setActive(null);

        // Create the GroupDiscountRule, which fails.
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        restGroupDiscountRuleMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(groupDiscountRuleDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllGroupDiscountRules() throws Exception {
        // Initialize the database
        insertedGroupDiscountRule = groupDiscountRuleRepository.saveAndFlush(groupDiscountRule);

        // Get all the groupDiscountRuleList
        restGroupDiscountRuleMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(groupDiscountRule.getId().intValue())))
            .andExpect(jsonPath("$.[*].minGuests").value(hasItem(DEFAULT_MIN_GUESTS)))
            .andExpect(jsonPath("$.[*].maxGuests").value(hasItem(DEFAULT_MAX_GUESTS)))
            .andExpect(jsonPath("$.[*].discountPercent").value(hasItem(sameNumber(DEFAULT_DISCOUNT_PERCENT))))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllGroupDiscountRulesWithEagerRelationshipsIsEnabled() throws Exception {
        when(groupDiscountRuleServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restGroupDiscountRuleMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(groupDiscountRuleServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllGroupDiscountRulesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(groupDiscountRuleServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restGroupDiscountRuleMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(groupDiscountRuleRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getGroupDiscountRule() throws Exception {
        // Initialize the database
        insertedGroupDiscountRule = groupDiscountRuleRepository.saveAndFlush(groupDiscountRule);

        // Get the groupDiscountRule
        restGroupDiscountRuleMockMvc
            .perform(get(ENTITY_API_URL_ID, groupDiscountRule.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(groupDiscountRule.getId().intValue()))
            .andExpect(jsonPath("$.minGuests").value(DEFAULT_MIN_GUESTS))
            .andExpect(jsonPath("$.maxGuests").value(DEFAULT_MAX_GUESTS))
            .andExpect(jsonPath("$.discountPercent").value(sameNumber(DEFAULT_DISCOUNT_PERCENT)))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE));
    }

    @Test
    @Transactional
    void getNonExistingGroupDiscountRule() throws Exception {
        // Get the groupDiscountRule
        restGroupDiscountRuleMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingGroupDiscountRule() throws Exception {
        // Initialize the database
        insertedGroupDiscountRule = groupDiscountRuleRepository.saveAndFlush(groupDiscountRule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the groupDiscountRule
        GroupDiscountRule updatedGroupDiscountRule = groupDiscountRuleRepository.findById(groupDiscountRule.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedGroupDiscountRule are not directly saved in db
        em.detach(updatedGroupDiscountRule);
        updatedGroupDiscountRule
            .minGuests(UPDATED_MIN_GUESTS)
            .maxGuests(UPDATED_MAX_GUESTS)
            .discountPercent(UPDATED_DISCOUNT_PERCENT)
            .active(UPDATED_ACTIVE);
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(updatedGroupDiscountRule);

        restGroupDiscountRuleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, groupDiscountRuleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(groupDiscountRuleDTO))
            )
            .andExpect(status().isOk());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedGroupDiscountRuleToMatchAllProperties(updatedGroupDiscountRule);
    }

    @Test
    @Transactional
    void putNonExistingGroupDiscountRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        groupDiscountRule.setId(longCount.incrementAndGet());

        // Create the GroupDiscountRule
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGroupDiscountRuleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, groupDiscountRuleDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(groupDiscountRuleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchGroupDiscountRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        groupDiscountRule.setId(longCount.incrementAndGet());

        // Create the GroupDiscountRule
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGroupDiscountRuleMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(groupDiscountRuleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamGroupDiscountRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        groupDiscountRule.setId(longCount.incrementAndGet());

        // Create the GroupDiscountRule
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGroupDiscountRuleMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(groupDiscountRuleDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateGroupDiscountRuleWithPatch() throws Exception {
        // Initialize the database
        insertedGroupDiscountRule = groupDiscountRuleRepository.saveAndFlush(groupDiscountRule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the groupDiscountRule using partial update
        GroupDiscountRule partialUpdatedGroupDiscountRule = new GroupDiscountRule();
        partialUpdatedGroupDiscountRule.setId(groupDiscountRule.getId());

        partialUpdatedGroupDiscountRule.minGuests(UPDATED_MIN_GUESTS).discountPercent(UPDATED_DISCOUNT_PERCENT).active(UPDATED_ACTIVE);

        restGroupDiscountRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGroupDiscountRule.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGroupDiscountRule))
            )
            .andExpect(status().isOk());

        // Validate the GroupDiscountRule in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGroupDiscountRuleUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedGroupDiscountRule, groupDiscountRule),
            getPersistedGroupDiscountRule(groupDiscountRule)
        );
    }

    @Test
    @Transactional
    void fullUpdateGroupDiscountRuleWithPatch() throws Exception {
        // Initialize the database
        insertedGroupDiscountRule = groupDiscountRuleRepository.saveAndFlush(groupDiscountRule);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the groupDiscountRule using partial update
        GroupDiscountRule partialUpdatedGroupDiscountRule = new GroupDiscountRule();
        partialUpdatedGroupDiscountRule.setId(groupDiscountRule.getId());

        partialUpdatedGroupDiscountRule
            .minGuests(UPDATED_MIN_GUESTS)
            .maxGuests(UPDATED_MAX_GUESTS)
            .discountPercent(UPDATED_DISCOUNT_PERCENT)
            .active(UPDATED_ACTIVE);

        restGroupDiscountRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGroupDiscountRule.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGroupDiscountRule))
            )
            .andExpect(status().isOk());

        // Validate the GroupDiscountRule in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGroupDiscountRuleUpdatableFieldsEquals(
            partialUpdatedGroupDiscountRule,
            getPersistedGroupDiscountRule(partialUpdatedGroupDiscountRule)
        );
    }

    @Test
    @Transactional
    void patchNonExistingGroupDiscountRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        groupDiscountRule.setId(longCount.incrementAndGet());

        // Create the GroupDiscountRule
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGroupDiscountRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, groupDiscountRuleDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(groupDiscountRuleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchGroupDiscountRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        groupDiscountRule.setId(longCount.incrementAndGet());

        // Create the GroupDiscountRule
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGroupDiscountRuleMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(groupDiscountRuleDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamGroupDiscountRule() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        groupDiscountRule.setId(longCount.incrementAndGet());

        // Create the GroupDiscountRule
        GroupDiscountRuleDTO groupDiscountRuleDTO = groupDiscountRuleMapper.toDto(groupDiscountRule);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGroupDiscountRuleMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(groupDiscountRuleDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the GroupDiscountRule in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteGroupDiscountRule() throws Exception {
        // Initialize the database
        insertedGroupDiscountRule = groupDiscountRuleRepository.saveAndFlush(groupDiscountRule);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the groupDiscountRule
        restGroupDiscountRuleMockMvc
            .perform(delete(ENTITY_API_URL_ID, groupDiscountRule.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return groupDiscountRuleRepository.count();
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

    protected GroupDiscountRule getPersistedGroupDiscountRule(GroupDiscountRule groupDiscountRule) {
        return groupDiscountRuleRepository.findById(groupDiscountRule.getId()).orElseThrow();
    }

    protected void assertPersistedGroupDiscountRuleToMatchAllProperties(GroupDiscountRule expectedGroupDiscountRule) {
        assertGroupDiscountRuleAllPropertiesEquals(expectedGroupDiscountRule, getPersistedGroupDiscountRule(expectedGroupDiscountRule));
    }

    protected void assertPersistedGroupDiscountRuleToMatchUpdatableProperties(GroupDiscountRule expectedGroupDiscountRule) {
        assertGroupDiscountRuleAllUpdatablePropertiesEquals(
            expectedGroupDiscountRule,
            getPersistedGroupDiscountRule(expectedGroupDiscountRule)
        );
    }
}
