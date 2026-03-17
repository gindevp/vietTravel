package com.java.gindevp.repository;

import com.java.gindevp.domain.Agency;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Agency entity.
 */
@Repository
public interface AgencyRepository extends JpaRepository<Agency, Long> {
    @Query("select agency from Agency agency where agency.owner.login = ?#{authentication.name}")
    List<Agency> findByOwnerIsCurrentUser();

    default Optional<Agency> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Agency> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Agency> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(value = "select agency from Agency agency left join fetch agency.owner", countQuery = "select count(agency) from Agency agency")
    Page<Agency> findAllWithToOneRelationships(Pageable pageable);

    @Query("select agency from Agency agency left join fetch agency.owner")
    List<Agency> findAllWithToOneRelationships();

    @Query("select agency from Agency agency left join fetch agency.owner where agency.id =:id")
    Optional<Agency> findOneWithToOneRelationships(@Param("id") Long id);
}
