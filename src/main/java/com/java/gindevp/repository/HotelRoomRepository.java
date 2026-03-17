package com.java.gindevp.repository;

import com.java.gindevp.domain.HotelRoom;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the HotelRoom entity.
 */
@Repository
public interface HotelRoomRepository extends JpaRepository<HotelRoom, Long>, JpaSpecificationExecutor<HotelRoom> {
    void deleteByHotel_Id(Long hotelId);

    default Optional<HotelRoom> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<HotelRoom> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<HotelRoom> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select hotelRoom from HotelRoom hotelRoom left join fetch hotelRoom.hotel",
        countQuery = "select count(hotelRoom) from HotelRoom hotelRoom"
    )
    Page<HotelRoom> findAllWithToOneRelationships(Pageable pageable);

    @Query("select hotelRoom from HotelRoom hotelRoom left join fetch hotelRoom.hotel")
    List<HotelRoom> findAllWithToOneRelationships();

    @Query("select hotelRoom from HotelRoom hotelRoom left join fetch hotelRoom.hotel where hotelRoom.id =:id")
    Optional<HotelRoom> findOneWithToOneRelationships(@Param("id") Long id);
}
