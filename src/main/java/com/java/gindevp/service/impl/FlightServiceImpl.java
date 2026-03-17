package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Flight;
import com.java.gindevp.repository.DepartureFlightOptionRepository;
import com.java.gindevp.repository.FlightFareRepository;
import com.java.gindevp.repository.FlightRepository;
import com.java.gindevp.service.FlightService;
import com.java.gindevp.service.dto.FlightDTO;
import com.java.gindevp.service.mapper.FlightMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.Flight}.
 */
@Service
@Transactional
public class FlightServiceImpl implements FlightService {

    private static final Logger LOG = LoggerFactory.getLogger(FlightServiceImpl.class);

    private final FlightRepository flightRepository;

    private final FlightMapper flightMapper;

    private final FlightFareRepository flightFareRepository;

    private final DepartureFlightOptionRepository departureFlightOptionRepository;

    public FlightServiceImpl(
        FlightRepository flightRepository,
        FlightMapper flightMapper,
        FlightFareRepository flightFareRepository,
        DepartureFlightOptionRepository departureFlightOptionRepository
    ) {
        this.flightRepository = flightRepository;
        this.flightMapper = flightMapper;
        this.flightFareRepository = flightFareRepository;
        this.departureFlightOptionRepository = departureFlightOptionRepository;
    }

    @Override
    public FlightDTO save(FlightDTO flightDTO) {
        LOG.debug("Request to save Flight : {}", flightDTO);
        Flight flight = flightMapper.toEntity(flightDTO);
        flight = flightRepository.save(flight);
        return flightMapper.toDto(flight);
    }

    @Override
    public FlightDTO update(FlightDTO flightDTO) {
        LOG.debug("Request to update Flight : {}", flightDTO);
        Flight flight = flightMapper.toEntity(flightDTO);
        flight = flightRepository.save(flight);
        return flightMapper.toDto(flight);
    }

    @Override
    public Optional<FlightDTO> partialUpdate(FlightDTO flightDTO) {
        LOG.debug("Request to partially update Flight : {}", flightDTO);

        return flightRepository
            .findById(flightDTO.getId())
            .map(existingFlight -> {
                flightMapper.partialUpdate(existingFlight, flightDTO);

                return existingFlight;
            })
            .map(flightRepository::save)
            .map(flightMapper::toDto);
    }

    public Page<FlightDTO> findAllWithEagerRelationships(Pageable pageable) {
        return flightRepository.findAllWithEagerRelationships(pageable).map(flightMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FlightDTO> findOne(Long id) {
        LOG.debug("Request to get Flight : {}", id);
        return flightRepository.findOneWithEagerRelationships(id).map(flightMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Flight : {}", id);
        // Xóa theo chain FK:
        // departure_flight_option -> flight_fare -> flight
        departureFlightOptionRepository.deleteByFlightFare_Flight_Id(id);
        flightFareRepository.deleteByFlight_Id(id);
        flightRepository.deleteById(id);
    }
}
