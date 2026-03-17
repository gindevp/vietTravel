package com.java.gindevp.repository;

import com.java.gindevp.domain.CustomerProfile;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CustomerProfile entity.
 */
@Repository
public interface CustomerProfileRepository extends JpaRepository<CustomerProfile, Long> {
    default Optional<CustomerProfile> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CustomerProfile> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CustomerProfile> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select customerProfile from CustomerProfile customerProfile left join fetch customerProfile.user",
        countQuery = "select count(customerProfile) from CustomerProfile customerProfile"
    )
    Page<CustomerProfile> findAllWithToOneRelationships(Pageable pageable);

    @Query("select customerProfile from CustomerProfile customerProfile left join fetch customerProfile.user")
    List<CustomerProfile> findAllWithToOneRelationships();

    @Query("select customerProfile from CustomerProfile customerProfile left join fetch customerProfile.user where customerProfile.id =:id")
    Optional<CustomerProfile> findOneWithToOneRelationships(@Param("id") Long id);
}
