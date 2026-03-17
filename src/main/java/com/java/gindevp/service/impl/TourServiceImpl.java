package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Tour;
import com.java.gindevp.repository.TourRepository;
import com.java.gindevp.service.TourService;
import com.java.gindevp.service.dto.TourDTO;
import com.java.gindevp.service.mapper.TourMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.Tour}.
 */
@Service
@Transactional
public class TourServiceImpl implements TourService {

    private static final Logger LOG = LoggerFactory.getLogger(TourServiceImpl.class);

    private final TourRepository tourRepository;

    private final TourMapper tourMapper;

    public TourServiceImpl(TourRepository tourRepository, TourMapper tourMapper) {
        this.tourRepository = tourRepository;
        this.tourMapper = tourMapper;
    }

    @Override
    public TourDTO save(TourDTO tourDTO) {
        LOG.debug("Request to save Tour : {}", tourDTO);
        Tour tour = tourMapper.toEntity(tourDTO);
        tour = tourRepository.save(tour);
        return tourMapper.toDto(tour);
    }

    @Override
    public TourDTO update(TourDTO tourDTO) {
        LOG.debug("Request to update Tour : {}", tourDTO);
        Tour tour = tourMapper.toEntity(tourDTO);
        tour = tourRepository.save(tour);
        return tourMapper.toDto(tour);
    }

    @Override
    public Optional<TourDTO> partialUpdate(TourDTO tourDTO) {
        LOG.debug("Request to partially update Tour : {}", tourDTO);

        return tourRepository
            .findById(tourDTO.getId())
            .map(existingTour -> {
                tourMapper.partialUpdate(existingTour, tourDTO);

                return existingTour;
            })
            .map(tourRepository::save)
            .map(tourMapper::toDto);
    }

    public Page<TourDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tourRepository.findAllWithEagerRelationships(pageable).map(tourMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TourDTO> findOne(Long id) {
        LOG.debug("Request to get Tour : {}", id);
        return tourRepository.findOneWithEagerRelationships(id).map(tourMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Tour : {}", id);
        tourRepository.deleteById(id);
    }
}
