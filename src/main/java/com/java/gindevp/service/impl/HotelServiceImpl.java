package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Hotel;
import com.java.gindevp.repository.DepartureRoomOptionRepository;
import com.java.gindevp.repository.HotelImageRepository;
import com.java.gindevp.repository.HotelRepository;
import com.java.gindevp.repository.HotelRoomRepository;
import com.java.gindevp.service.HotelService;
import com.java.gindevp.service.dto.HotelDTO;
import com.java.gindevp.service.mapper.HotelMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.Hotel}.
 */
@Service
@Transactional
public class HotelServiceImpl implements HotelService {

    private static final Logger LOG = LoggerFactory.getLogger(HotelServiceImpl.class);

    private final HotelRepository hotelRepository;

    private final HotelMapper hotelMapper;

    private final HotelImageRepository hotelImageRepository;

    private final HotelRoomRepository hotelRoomRepository;

    private final DepartureRoomOptionRepository departureRoomOptionRepository;

    public HotelServiceImpl(
        HotelRepository hotelRepository,
        HotelMapper hotelMapper,
        HotelImageRepository hotelImageRepository,
        HotelRoomRepository hotelRoomRepository,
        DepartureRoomOptionRepository departureRoomOptionRepository
    ) {
        this.hotelRepository = hotelRepository;
        this.hotelMapper = hotelMapper;
        this.hotelImageRepository = hotelImageRepository;
        this.hotelRoomRepository = hotelRoomRepository;
        this.departureRoomOptionRepository = departureRoomOptionRepository;
    }

    @Override
    public HotelDTO save(HotelDTO hotelDTO) {
        LOG.debug("Request to save Hotel : {}", hotelDTO);
        Hotel hotel = hotelMapper.toEntity(hotelDTO);
        hotel = hotelRepository.save(hotel);
        return hotelMapper.toDto(hotel);
    }

    @Override
    public HotelDTO update(HotelDTO hotelDTO) {
        LOG.debug("Request to update Hotel : {}", hotelDTO);
        Hotel hotel = hotelMapper.toEntity(hotelDTO);
        hotel = hotelRepository.save(hotel);
        return hotelMapper.toDto(hotel);
    }

    @Override
    public Optional<HotelDTO> partialUpdate(HotelDTO hotelDTO) {
        LOG.debug("Request to partially update Hotel : {}", hotelDTO);

        return hotelRepository
            .findById(hotelDTO.getId())
            .map(existingHotel -> {
                hotelMapper.partialUpdate(existingHotel, hotelDTO);

                return existingHotel;
            })
            .map(hotelRepository::save)
            .map(hotelMapper::toDto);
    }

    public Page<HotelDTO> findAllWithEagerRelationships(Pageable pageable) {
        return hotelRepository.findAllWithEagerRelationships(pageable).map(hotelMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HotelDTO> findOne(Long id) {
        LOG.debug("Request to get Hotel : {}", id);
        return hotelRepository.findOneWithEagerRelationships(id).map(hotelMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Hotel : {}", id);
        // Xóa theo chain FK:
        // departure_room_option -> hotel_room -> hotel
        // hotel_image -> hotel
        departureRoomOptionRepository.deleteByHotelRoom_Hotel_Id(id);
        hotelImageRepository.deleteByHotel_Id(id);
        hotelRoomRepository.deleteByHotel_Id(id);
        hotelRepository.deleteById(id);
    }
}
