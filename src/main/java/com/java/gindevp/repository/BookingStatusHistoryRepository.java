package com.java.gindevp.repository;

import com.java.gindevp.domain.BookingStatusHistory;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the BookingStatusHistory entity.
 */
@Repository
public interface BookingStatusHistoryRepository extends JpaRepository<BookingStatusHistory, Long> {
    @Query(
        "select bookingStatusHistory from BookingStatusHistory bookingStatusHistory where bookingStatusHistory.changedBy.login = ?#{authentication.name}"
    )
    List<BookingStatusHistory> findByChangedByIsCurrentUser();

    default Optional<BookingStatusHistory> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<BookingStatusHistory> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<BookingStatusHistory> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select bookingStatusHistory from BookingStatusHistory bookingStatusHistory left join fetch bookingStatusHistory.booking left join fetch bookingStatusHistory.changedBy",
        countQuery = "select count(bookingStatusHistory) from BookingStatusHistory bookingStatusHistory"
    )
    Page<BookingStatusHistory> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select bookingStatusHistory from BookingStatusHistory bookingStatusHistory left join fetch bookingStatusHistory.booking left join fetch bookingStatusHistory.changedBy"
    )
    List<BookingStatusHistory> findAllWithToOneRelationships();

    @Query(
        "select bookingStatusHistory from BookingStatusHistory bookingStatusHistory left join fetch bookingStatusHistory.booking left join fetch bookingStatusHistory.changedBy where bookingStatusHistory.id =:id"
    )
    Optional<BookingStatusHistory> findOneWithToOneRelationships(@Param("id") Long id);
}
