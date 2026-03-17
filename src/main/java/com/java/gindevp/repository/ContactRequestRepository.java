package com.java.gindevp.repository;

import com.java.gindevp.domain.ContactRequest;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ContactRequest entity.
 */
@Repository
public interface ContactRequestRepository extends JpaRepository<ContactRequest, Long>, JpaSpecificationExecutor<ContactRequest> {
    @Query("select contactRequest from ContactRequest contactRequest where contactRequest.customer.login = ?#{authentication.name}")
    List<ContactRequest> findByCustomerIsCurrentUser();

    @Query("select contactRequest from ContactRequest contactRequest where contactRequest.handledBy.login = ?#{authentication.name}")
    List<ContactRequest> findByHandledByIsCurrentUser();

    default Optional<ContactRequest> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ContactRequest> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ContactRequest> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select contactRequest from ContactRequest contactRequest left join fetch contactRequest.customer left join fetch contactRequest.handledBy",
        countQuery = "select count(contactRequest) from ContactRequest contactRequest"
    )
    Page<ContactRequest> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select contactRequest from ContactRequest contactRequest left join fetch contactRequest.customer left join fetch contactRequest.handledBy"
    )
    List<ContactRequest> findAllWithToOneRelationships();

    @Query(
        "select contactRequest from ContactRequest contactRequest left join fetch contactRequest.customer left join fetch contactRequest.handledBy where contactRequest.id =:id"
    )
    Optional<ContactRequest> findOneWithToOneRelationships(@Param("id") Long id);
}
