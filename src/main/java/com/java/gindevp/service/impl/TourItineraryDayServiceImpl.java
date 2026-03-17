package com.java.gindevp.service.impl;

import com.java.gindevp.domain.TourItineraryDay;
import com.java.gindevp.repository.TourItineraryDayRepository;
import com.java.gindevp.service.TourItineraryDayService;
import com.java.gindevp.service.dto.TourItineraryDayDTO;
import com.java.gindevp.service.mapper.TourItineraryDayMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.TourItineraryDay}.
 */
@Service
@Transactional
public class TourItineraryDayServiceImpl implements TourItineraryDayService {

    private static final Logger LOG = LoggerFactory.getLogger(TourItineraryDayServiceImpl.class);

    private final TourItineraryDayRepository tourItineraryDayRepository;

    private final TourItineraryDayMapper tourItineraryDayMapper;

    public TourItineraryDayServiceImpl(
        TourItineraryDayRepository tourItineraryDayRepository,
        TourItineraryDayMapper tourItineraryDayMapper
    ) {
        this.tourItineraryDayRepository = tourItineraryDayRepository;
        this.tourItineraryDayMapper = tourItineraryDayMapper;
    }

    @Override
    public TourItineraryDayDTO save(TourItineraryDayDTO tourItineraryDayDTO) {
        LOG.debug("Request to save TourItineraryDay : {}", tourItineraryDayDTO);
        TourItineraryDay tourItineraryDay = tourItineraryDayMapper.toEntity(tourItineraryDayDTO);
        tourItineraryDay = tourItineraryDayRepository.save(tourItineraryDay);
        return tourItineraryDayMapper.toDto(tourItineraryDay);
    }

    @Override
    public TourItineraryDayDTO update(TourItineraryDayDTO tourItineraryDayDTO) {
        LOG.debug("Request to update TourItineraryDay : {}", tourItineraryDayDTO);
        TourItineraryDay tourItineraryDay = tourItineraryDayMapper.toEntity(tourItineraryDayDTO);
        tourItineraryDay = tourItineraryDayRepository.save(tourItineraryDay);
        return tourItineraryDayMapper.toDto(tourItineraryDay);
    }

    @Override
    public Optional<TourItineraryDayDTO> partialUpdate(TourItineraryDayDTO tourItineraryDayDTO) {
        LOG.debug("Request to partially update TourItineraryDay : {}", tourItineraryDayDTO);

        return tourItineraryDayRepository
            .findById(tourItineraryDayDTO.getId())
            .map(existingTourItineraryDay -> {
                tourItineraryDayMapper.partialUpdate(existingTourItineraryDay, tourItineraryDayDTO);

                return existingTourItineraryDay;
            })
            .map(tourItineraryDayRepository::save)
            .map(tourItineraryDayMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TourItineraryDayDTO> findAll() {
        LOG.debug("Request to get all TourItineraryDays");
        return tourItineraryDayRepository
            .findAllWithToOneRelationships()
            .stream()
            .map(tourItineraryDayMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<TourItineraryDayDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tourItineraryDayRepository.findAllWithEagerRelationships(pageable).map(tourItineraryDayMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TourItineraryDayDTO> findOne(Long id) {
        LOG.debug("Request to get TourItineraryDay : {}", id);
        return tourItineraryDayRepository.findOneWithEagerRelationships(id).map(tourItineraryDayMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TourItineraryDay : {}", id);
        tourItineraryDayRepository.deleteById(id);
    }
}
