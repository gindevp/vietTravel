package com.java.gindevp.service.impl;

import com.java.gindevp.domain.HotelImage;
import com.java.gindevp.repository.HotelImageRepository;
import com.java.gindevp.service.HotelImageService;
import com.java.gindevp.service.dto.HotelImageDTO;
import com.java.gindevp.service.mapper.HotelImageMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.HotelImage}.
 */
@Service
@Transactional
public class HotelImageServiceImpl implements HotelImageService {

    private static final Logger LOG = LoggerFactory.getLogger(HotelImageServiceImpl.class);

    private final HotelImageRepository hotelImageRepository;

    private final HotelImageMapper hotelImageMapper;

    public HotelImageServiceImpl(HotelImageRepository hotelImageRepository, HotelImageMapper hotelImageMapper) {
        this.hotelImageRepository = hotelImageRepository;
        this.hotelImageMapper = hotelImageMapper;
    }

    @Override
    public HotelImageDTO save(HotelImageDTO hotelImageDTO) {
        LOG.debug("Request to save HotelImage : {}", hotelImageDTO);
        HotelImage hotelImage = hotelImageMapper.toEntity(hotelImageDTO);
        hotelImage = hotelImageRepository.save(hotelImage);
        return hotelImageMapper.toDto(hotelImage);
    }

    @Override
    public HotelImageDTO update(HotelImageDTO hotelImageDTO) {
        LOG.debug("Request to update HotelImage : {}", hotelImageDTO);
        HotelImage hotelImage = hotelImageMapper.toEntity(hotelImageDTO);
        hotelImage = hotelImageRepository.save(hotelImage);
        return hotelImageMapper.toDto(hotelImage);
    }

    @Override
    public Optional<HotelImageDTO> partialUpdate(HotelImageDTO hotelImageDTO) {
        LOG.debug("Request to partially update HotelImage : {}", hotelImageDTO);

        return hotelImageRepository
            .findById(hotelImageDTO.getId())
            .map(existingHotelImage -> {
                hotelImageMapper.partialUpdate(existingHotelImage, hotelImageDTO);

                return existingHotelImage;
            })
            .map(hotelImageRepository::save)
            .map(hotelImageMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelImageDTO> findAll() {
        LOG.debug("Request to get all HotelImages");
        return hotelImageRepository
            .findAllWithToOneRelationships()
            .stream()
            .map(hotelImageMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<HotelImageDTO> findAllWithEagerRelationships(Pageable pageable) {
        return hotelImageRepository.findAllWithEagerRelationships(pageable).map(hotelImageMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<HotelImageDTO> findOne(Long id) {
        LOG.debug("Request to get HotelImage : {}", id);
        return hotelImageRepository.findOneWithEagerRelationships(id).map(hotelImageMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete HotelImage : {}", id);
        hotelImageRepository.deleteById(id);
    }
}
