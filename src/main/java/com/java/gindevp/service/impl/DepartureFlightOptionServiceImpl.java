package com.java.gindevp.service.impl;

import com.java.gindevp.domain.DepartureFlightOption;
import com.java.gindevp.repository.DepartureFlightOptionRepository;
import com.java.gindevp.service.DepartureFlightOptionService;
import com.java.gindevp.service.dto.DepartureFlightOptionDTO;
import com.java.gindevp.service.mapper.DepartureFlightOptionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.DepartureFlightOption}.
 */
@Service
@Transactional
public class DepartureFlightOptionServiceImpl implements DepartureFlightOptionService {

    private static final Logger LOG = LoggerFactory.getLogger(DepartureFlightOptionServiceImpl.class);

    private final DepartureFlightOptionRepository departureFlightOptionRepository;

    private final DepartureFlightOptionMapper departureFlightOptionMapper;

    public DepartureFlightOptionServiceImpl(
        DepartureFlightOptionRepository departureFlightOptionRepository,
        DepartureFlightOptionMapper departureFlightOptionMapper
    ) {
        this.departureFlightOptionRepository = departureFlightOptionRepository;
        this.departureFlightOptionMapper = departureFlightOptionMapper;
    }

    @Override
    public DepartureFlightOptionDTO save(DepartureFlightOptionDTO departureFlightOptionDTO) {
        LOG.debug("Request to save DepartureFlightOption : {}", departureFlightOptionDTO);
        DepartureFlightOption departureFlightOption = departureFlightOptionMapper.toEntity(departureFlightOptionDTO);
        departureFlightOption = departureFlightOptionRepository.save(departureFlightOption);
        return departureFlightOptionMapper.toDto(departureFlightOption);
    }

    @Override
    public DepartureFlightOptionDTO update(DepartureFlightOptionDTO departureFlightOptionDTO) {
        LOG.debug("Request to update DepartureFlightOption : {}", departureFlightOptionDTO);
        DepartureFlightOption departureFlightOption = departureFlightOptionMapper.toEntity(departureFlightOptionDTO);
        departureFlightOption = departureFlightOptionRepository.save(departureFlightOption);
        return departureFlightOptionMapper.toDto(departureFlightOption);
    }

    @Override
    public Optional<DepartureFlightOptionDTO> partialUpdate(DepartureFlightOptionDTO departureFlightOptionDTO) {
        LOG.debug("Request to partially update DepartureFlightOption : {}", departureFlightOptionDTO);

        return departureFlightOptionRepository
            .findById(departureFlightOptionDTO.getId())
            .map(existingDepartureFlightOption -> {
                departureFlightOptionMapper.partialUpdate(existingDepartureFlightOption, departureFlightOptionDTO);

                return existingDepartureFlightOption;
            })
            .map(departureFlightOptionRepository::save)
            .map(departureFlightOptionMapper::toDto);
    }

    public Page<DepartureFlightOptionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return departureFlightOptionRepository.findAllWithEagerRelationships(pageable).map(departureFlightOptionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DepartureFlightOptionDTO> findOne(Long id) {
        LOG.debug("Request to get DepartureFlightOption : {}", id);
        return departureFlightOptionRepository.findOneWithEagerRelationships(id).map(departureFlightOptionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DepartureFlightOption : {}", id);
        departureFlightOptionRepository.deleteById(id);
    }
}
