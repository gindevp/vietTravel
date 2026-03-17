package com.java.gindevp.repository;

import com.java.gindevp.domain.DepartureRoomOption;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DepartureRoomOption entity.
 */
@Repository
public interface DepartureRoomOptionRepository
    extends JpaRepository<DepartureRoomOption, Long>, JpaSpecificationExecutor<DepartureRoomOption> {
    void deleteByHotelRoom_Hotel_Id(Long hotelId);

    default Optional<DepartureRoomOption> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DepartureRoomOption> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DepartureRoomOption> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select departureRoomOption from DepartureRoomOption departureRoomOption left join fetch departureRoomOption.departure left join fetch departureRoomOption.hotelRoom",
        countQuery = "select count(departureRoomOption) from DepartureRoomOption departureRoomOption"
    )
    Page<DepartureRoomOption> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select departureRoomOption from DepartureRoomOption departureRoomOption left join fetch departureRoomOption.departure left join fetch departureRoomOption.hotelRoom"
    )
    List<DepartureRoomOption> findAllWithToOneRelationships();

    @Query(
        "select departureRoomOption from DepartureRoomOption departureRoomOption left join fetch departureRoomOption.departure left join fetch departureRoomOption.hotelRoom where departureRoomOption.id =:id"
    )
    Optional<DepartureRoomOption> findOneWithToOneRelationships(@Param("id") Long id);
}
