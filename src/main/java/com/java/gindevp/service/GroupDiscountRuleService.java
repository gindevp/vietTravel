package com.java.gindevp.service;

import com.java.gindevp.service.dto.GroupDiscountRuleDTO;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.GroupDiscountRule}.
 */
public interface GroupDiscountRuleService {
    /**
     * Save a groupDiscountRule.
     *
     * @param groupDiscountRuleDTO the entity to save.
     * @return the persisted entity.
     */
    GroupDiscountRuleDTO save(GroupDiscountRuleDTO groupDiscountRuleDTO);

    /**
     * Updates a groupDiscountRule.
     *
     * @param groupDiscountRuleDTO the entity to update.
     * @return the persisted entity.
     */
    GroupDiscountRuleDTO update(GroupDiscountRuleDTO groupDiscountRuleDTO);

    /**
     * Partially updates a groupDiscountRule.
     *
     * @param groupDiscountRuleDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<GroupDiscountRuleDTO> partialUpdate(GroupDiscountRuleDTO groupDiscountRuleDTO);

    /**
     * Get all the groupDiscountRules.
     *
     * @return the list of entities.
     */
    List<GroupDiscountRuleDTO> findAll();

    /**
     * Get all the groupDiscountRules with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<GroupDiscountRuleDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" groupDiscountRule.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<GroupDiscountRuleDTO> findOne(Long id);

    /**
     * Delete the "id" groupDiscountRule.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
