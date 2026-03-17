package com.java.gindevp.service.impl;

import com.java.gindevp.domain.HotelRoom;
import com.java.gindevp.repository.HotelRoomRepository;
import com.java.gindevp.service.HotelRoomService;
import com.java.gindevp.service.dto.HotelRoomDTO;
import com.java.gindevp.service.mapper.HotelRoomMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.HotelRoom}.
 */
@Service
@Transactional
public class HotelRoomServiceImpl implements HotelRoomService {

    private static final Logger LOG = LoggerFactory.getLogger(HotelRoomServiceImpl.class);

    private final HotelRoomRepository hotelRoomRepository;

    private final HotelRoomMapper hotelRoomMapper;

    public HotelRoomServiceImpl(HotelRoomRepository hotelRoomRepository, HotelRoomMapper hotelRoomMapper) {
        this.hotelRoomRepository = hotelRoomRepository;
        this.hotelRoomMapper = hotelRoomMapper;
    }

    @Override
    public HotelRoomDTO save(HotelRoomDTO hotelRoomDTO) {
        LOG.debug("Request to save HotelRoom : {}", hotelRoomDTO);
        HotelRoom hotelRoom = hotelRoomMapper.toEntity(hotelRoomDTO);
        hotelRoom = hotelRoomRepository.save(hotelRoom);
        return hotelRoomMapper.toDto(hotelRoom);
    }

    @Override
    public HotelRoomDTO update(HotelRoomDTO hotelRoomDTO) {
        LOG.debug("Request to update HotelRoom : {}", hotelRoomDTO);
        HotelRoom hotelRoom = hotelRoomMapper.toEntity(hotelRoomDTO);
        hotelRoom = hotelRoomRepository.save(hotelRoom);
        return hotelRoomMapper.toDto(hotelRoom);
    }

    @Override
    public Optional<HotelRoomDTO> partialUpdate(HotelRoomDTO hotelRoomDTO) {
        LOG.debug("Request to partially update HotelRoom : {}", hotelRoomDTO);

        return hotelRoomRepository
            .findById(hotelRoomDTO.getId())
            .map(existingHotelRoom -> {
                hotelRoomMapper.partialUpdate(existingHotelRoom, hotelRoomDTO);

                return existingHotelRoom;
            })
            .map(hotelRoomRepository::save)
            .map(hotelRoomMapper::toDto);
    }

    public Page<HotelRoomDTO> findAllWithEagerRelationships(Pageable pageable) {
        return hotelRoomRepository.findAllWithEagerRelationships(pageable).map(hotelRoomMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HotelRoomDTO> findOne(Long id) {
        LOG.debug("Request to get HotelRoom : {}", id);
        return hotelRoomRepository.findOneWithEagerRelationships(id).map(hotelRoomMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete HotelRoom : {}", id);
        hotelRoomRepository.deleteById(id);
    }
}
