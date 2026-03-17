package com.java.gindevp.repository;

import com.java.gindevp.domain.GroupDiscountRule;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the GroupDiscountRule entity.
 */
@Repository
public interface GroupDiscountRuleRepository extends JpaRepository<GroupDiscountRule, Long> {
    List<GroupDiscountRule> findByTourIdAndActiveTrueOrderByMinGuestsDesc(Long tourId);

    default Optional<GroupDiscountRule> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<GroupDiscountRule> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<GroupDiscountRule> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select groupDiscountRule from GroupDiscountRule groupDiscountRule left join fetch groupDiscountRule.tour",
        countQuery = "select count(groupDiscountRule) from GroupDiscountRule groupDiscountRule"
    )
    Page<GroupDiscountRule> findAllWithToOneRelationships(Pageable pageable);

    @Query("select groupDiscountRule from GroupDiscountRule groupDiscountRule left join fetch groupDiscountRule.tour")
    List<GroupDiscountRule> findAllWithToOneRelationships();

    @Query(
        "select groupDiscountRule from GroupDiscountRule groupDiscountRule left join fetch groupDiscountRule.tour where groupDiscountRule.id =:id"
    )
    Optional<GroupDiscountRule> findOneWithToOneRelationships(@Param("id") Long id);
}
