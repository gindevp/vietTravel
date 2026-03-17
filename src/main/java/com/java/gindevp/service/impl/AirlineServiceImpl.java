package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Airline;
import com.java.gindevp.repository.AirlineRepository;
import com.java.gindevp.repository.FlightRepository;
import com.java.gindevp.service.AirlineService;
import com.java.gindevp.service.dto.AirlineDTO;
import com.java.gindevp.service.mapper.AirlineMapper;
import com.java.gindevp.web.rest.errors.BadRequestAlertException;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.Airline}.
 */
@Service
@Transactional
public class AirlineServiceImpl implements AirlineService {

    private static final Logger LOG = LoggerFactory.getLogger(AirlineServiceImpl.class);

    private final AirlineRepository airlineRepository;

    private final AirlineMapper airlineMapper;

    private final FlightRepository flightRepository;

    public AirlineServiceImpl(AirlineRepository airlineRepository, AirlineMapper airlineMapper, FlightRepository flightRepository) {
        this.airlineRepository = airlineRepository;
        this.airlineMapper = airlineMapper;
        this.flightRepository = flightRepository;
    }

    @Override
    public AirlineDTO save(AirlineDTO airlineDTO) {
        LOG.debug("Request to save Airline : {}", airlineDTO);
        Airline airline = airlineMapper.toEntity(airlineDTO);
        airline = airlineRepository.save(airline);
        return airlineMapper.toDto(airline);
    }

    @Override
    public AirlineDTO update(AirlineDTO airlineDTO) {
        LOG.debug("Request to update Airline : {}", airlineDTO);
        Airline airline = airlineMapper.toEntity(airlineDTO);
        airline = airlineRepository.save(airline);
        return airlineMapper.toDto(airline);
    }

    @Override
    public Optional<AirlineDTO> partialUpdate(AirlineDTO airlineDTO) {
        LOG.debug("Request to partially update Airline : {}", airlineDTO);

        return airlineRepository
            .findById(airlineDTO.getId())
            .map(existingAirline -> {
                airlineMapper.partialUpdate(existingAirline, airlineDTO);

                return existingAirline;
            })
            .map(airlineRepository::save)
            .map(airlineMapper::toDto);
    }

    public Page<AirlineDTO> findAllWithEagerRelationships(Pageable pageable) {
        return airlineRepository.findAllWithEagerRelationships(pageable).map(airlineMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AirlineDTO> findOne(Long id) {
        LOG.debug("Request to get Airline : {}", id);
        return airlineRepository.findOneWithEagerRelationships(id).map(airlineMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Airline : {}", id);
        // Không cho xóa hãng bay nếu còn chuyến bay tham chiếu (FK flight.airline_id)
        if (flightRepository.existsByAirline_Id(id)) {
            throw new BadRequestAlertException(
                "Không thể xóa hãng bay vì đang có chuyến bay thuộc hãng này. Vui lòng xóa/chuyển trạng thái chuyến bay trước hoặc đặt hãng bay về INACTIVE.",
                "airline",
                "airlineHasFlights"
            );
        }
        airlineRepository.deleteById(id);
    }
}
