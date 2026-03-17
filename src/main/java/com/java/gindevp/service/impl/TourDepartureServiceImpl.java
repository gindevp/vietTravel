package com.java.gindevp.service.impl;

import com.java.gindevp.domain.TourDeparture;
import com.java.gindevp.repository.TourDepartureRepository;
import com.java.gindevp.service.TourDepartureService;
import com.java.gindevp.service.dto.TourDepartureDTO;
import com.java.gindevp.service.mapper.TourDepartureMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.TourDeparture}.
 */
@Service
@Transactional
public class TourDepartureServiceImpl implements TourDepartureService {

    private static final Logger LOG = LoggerFactory.getLogger(TourDepartureServiceImpl.class);

    private final TourDepartureRepository tourDepartureRepository;

    private final TourDepartureMapper tourDepartureMapper;

    public TourDepartureServiceImpl(TourDepartureRepository tourDepartureRepository, TourDepartureMapper tourDepartureMapper) {
        this.tourDepartureRepository = tourDepartureRepository;
        this.tourDepartureMapper = tourDepartureMapper;
    }

    @Override
    public TourDepartureDTO save(TourDepartureDTO tourDepartureDTO) {
        LOG.debug("Request to save TourDeparture : {}", tourDepartureDTO);
        TourDeparture tourDeparture = tourDepartureMapper.toEntity(tourDepartureDTO);
        tourDeparture = tourDepartureRepository.save(tourDeparture);
        return tourDepartureMapper.toDto(tourDeparture);
    }

    @Override
    public TourDepartureDTO update(TourDepartureDTO tourDepartureDTO) {
        LOG.debug("Request to update TourDeparture : {}", tourDepartureDTO);
        TourDeparture tourDeparture = tourDepartureMapper.toEntity(tourDepartureDTO);
        tourDeparture = tourDepartureRepository.save(tourDeparture);
        return tourDepartureMapper.toDto(tourDeparture);
    }

    @Override
    public Optional<TourDepartureDTO> partialUpdate(TourDepartureDTO tourDepartureDTO) {
        LOG.debug("Request to partially update TourDeparture : {}", tourDepartureDTO);

        return tourDepartureRepository
            .findById(tourDepartureDTO.getId())
            .map(existingTourDeparture -> {
                tourDepartureMapper.partialUpdate(existingTourDeparture, tourDepartureDTO);

                return existingTourDeparture;
            })
            .map(tourDepartureRepository::save)
            .map(tourDepartureMapper::toDto);
    }

    public Page<TourDepartureDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tourDepartureRepository.findAllWithEagerRelationships(pageable).map(tourDepartureMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TourDepartureDTO> findOne(Long id) {
        LOG.debug("Request to get TourDeparture : {}", id);
        return tourDepartureRepository.findOneWithEagerRelationships(id).map(tourDepartureMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TourDeparture : {}", id);
        tourDepartureRepository.deleteById(id);
    }
}
