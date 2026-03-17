package com.java.gindevp.service.impl;

import com.java.gindevp.domain.FlightFare;
import com.java.gindevp.repository.FlightFareRepository;
import com.java.gindevp.service.FlightFareService;
import com.java.gindevp.service.dto.FlightFareDTO;
import com.java.gindevp.service.mapper.FlightFareMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.FlightFare}.
 */
@Service
@Transactional
public class FlightFareServiceImpl implements FlightFareService {

    private static final Logger LOG = LoggerFactory.getLogger(FlightFareServiceImpl.class);

    private final FlightFareRepository flightFareRepository;

    private final FlightFareMapper flightFareMapper;

    public FlightFareServiceImpl(FlightFareRepository flightFareRepository, FlightFareMapper flightFareMapper) {
        this.flightFareRepository = flightFareRepository;
        this.flightFareMapper = flightFareMapper;
    }

    @Override
    public FlightFareDTO save(FlightFareDTO flightFareDTO) {
        LOG.debug("Request to save FlightFare : {}", flightFareDTO);
        FlightFare flightFare = flightFareMapper.toEntity(flightFareDTO);
        flightFare = flightFareRepository.save(flightFare);
        return flightFareMapper.toDto(flightFare);
    }

    @Override
    public FlightFareDTO update(FlightFareDTO flightFareDTO) {
        LOG.debug("Request to update FlightFare : {}", flightFareDTO);
        FlightFare flightFare = flightFareMapper.toEntity(flightFareDTO);
        flightFare = flightFareRepository.save(flightFare);
        return flightFareMapper.toDto(flightFare);
    }

    @Override
    public Optional<FlightFareDTO> partialUpdate(FlightFareDTO flightFareDTO) {
        LOG.debug("Request to partially update FlightFare : {}", flightFareDTO);

        return flightFareRepository
            .findById(flightFareDTO.getId())
            .map(existingFlightFare -> {
                flightFareMapper.partialUpdate(existingFlightFare, flightFareDTO);

                return existingFlightFare;
            })
            .map(flightFareRepository::save)
            .map(flightFareMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FlightFareDTO> findAll() {
        LOG.debug("Request to get all FlightFares");
        return flightFareRepository
            .findAllWithToOneRelationships()
            .stream()
            .map(flightFareMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<FlightFareDTO> findAllWithEagerRelationships(Pageable pageable) {
        return flightFareRepository.findAllWithEagerRelationships(pageable).map(flightFareMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FlightFareDTO> findOne(Long id) {
        LOG.debug("Request to get FlightFare : {}", id);
        return flightFareRepository.findOneWithEagerRelationships(id).map(flightFareMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FlightFare : {}", id);
        flightFareRepository.deleteById(id);
    }
}
