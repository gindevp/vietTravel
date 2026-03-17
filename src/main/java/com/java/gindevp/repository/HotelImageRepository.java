package com.java.gindevp.repository;

import com.java.gindevp.domain.HotelImage;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the HotelImage entity.
 */
@Repository
public interface HotelImageRepository extends JpaRepository<HotelImage, Long> {
    void deleteByHotel_Id(Long hotelId);

    default Optional<HotelImage> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<HotelImage> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<HotelImage> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select hotelImage from HotelImage hotelImage left join fetch hotelImage.hotel",
        countQuery = "select count(hotelImage) from HotelImage hotelImage"
    )
    Page<HotelImage> findAllWithToOneRelationships(Pageable pageable);

    @Query("select hotelImage from HotelImage hotelImage left join fetch hotelImage.hotel")
    List<HotelImage> findAllWithToOneRelationships();

    @Query("select hotelImage from HotelImage hotelImage left join fetch hotelImage.hotel where hotelImage.id =:id")
    Optional<HotelImage> findOneWithToOneRelationships(@Param("id") Long id);
}
