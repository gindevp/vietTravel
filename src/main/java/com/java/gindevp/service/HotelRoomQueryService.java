package com.java.gindevp.service;

import com.java.gindevp.domain.*; // for static metamodels
import com.java.gindevp.domain.HotelRoom;
import com.java.gindevp.repository.HotelRoomRepository;
import com.java.gindevp.service.criteria.HotelRoomCriteria;
import com.java.gindevp.service.dto.HotelRoomDTO;
import com.java.gindevp.service.mapper.HotelRoomMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link HotelRoom} entities in the database.
 * The main input is a {@link HotelRoomCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link HotelRoomDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class HotelRoomQueryService extends QueryService<HotelRoom> {

    private static final Logger LOG = LoggerFactory.getLogger(HotelRoomQueryService.class);

    private final HotelRoomRepository hotelRoomRepository;

    private final HotelRoomMapper hotelRoomMapper;

    public HotelRoomQueryService(HotelRoomRepository hotelRoomRepository, HotelRoomMapper hotelRoomMapper) {
        this.hotelRoomRepository = hotelRoomRepository;
        this.hotelRoomMapper = hotelRoomMapper;
    }

    /**
     * Return a {@link Page} of {@link HotelRoomDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<HotelRoomDTO> findByCriteria(HotelRoomCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<HotelRoom> specification = createSpecification(criteria);
        return hotelRoomRepository.findAll(specification, page).map(hotelRoomMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(HotelRoomCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<HotelRoom> specification = createSpecification(criteria);
        return hotelRoomRepository.count(specification);
    }

    /**
     * Function to convert {@link HotelRoomCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<HotelRoom> createSpecification(HotelRoomCriteria criteria) {
        Specification<HotelRoom> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            if (criteria.getDistinct() != null) {
                specification = specification.and(distinct(criteria.getDistinct()));
            }
            if (criteria.getId() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getId(), HotelRoom_.id));
            }
            if (criteria.getRoomCode() != null) {
                specification = specification.and(buildStringSpecification(criteria.getRoomCode(), HotelRoom_.roomCode));
            }
            if (criteria.getRoomType() != null) {
                specification = specification.and(buildSpecification(criteria.getRoomType(), HotelRoom_.roomType));
            }
            if (criteria.getRoomName() != null) {
                specification = specification.and(buildStringSpecification(criteria.getRoomName(), HotelRoom_.roomName));
            }
            if (criteria.getMaxGuests() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getMaxGuests(), HotelRoom_.maxGuests));
            }
            if (criteria.getPricePerNight() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getPricePerNight(), HotelRoom_.pricePerNight));
            }
            if (criteria.getTotalRooms() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getTotalRooms(), HotelRoom_.totalRooms));
            }
            if (criteria.getAvailableRooms() != null) {
                specification = specification.and(buildRangeSpecification(criteria.getAvailableRooms(), HotelRoom_.availableRooms));
            }
            if (criteria.getHotelId() != null) {
                specification = specification.and(
                    buildSpecification(criteria.getHotelId(), root -> root.join(HotelRoom_.hotel, JoinType.LEFT).get(Hotel_.id))
                );
            }
        }
        return specification;
    }
}
