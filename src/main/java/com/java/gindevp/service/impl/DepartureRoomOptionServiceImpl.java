package com.java.gindevp.service.impl;

import com.java.gindevp.domain.DepartureRoomOption;
import com.java.gindevp.repository.DepartureRoomOptionRepository;
import com.java.gindevp.service.DepartureRoomOptionService;
import com.java.gindevp.service.dto.DepartureRoomOptionDTO;
import com.java.gindevp.service.mapper.DepartureRoomOptionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.DepartureRoomOption}.
 */
@Service
@Transactional
public class DepartureRoomOptionServiceImpl implements DepartureRoomOptionService {

    private static final Logger LOG = LoggerFactory.getLogger(DepartureRoomOptionServiceImpl.class);

    private final DepartureRoomOptionRepository departureRoomOptionRepository;

    private final DepartureRoomOptionMapper departureRoomOptionMapper;

    public DepartureRoomOptionServiceImpl(
        DepartureRoomOptionRepository departureRoomOptionRepository,
        DepartureRoomOptionMapper departureRoomOptionMapper
    ) {
        this.departureRoomOptionRepository = departureRoomOptionRepository;
        this.departureRoomOptionMapper = departureRoomOptionMapper;
    }

    @Override
    public DepartureRoomOptionDTO save(DepartureRoomOptionDTO departureRoomOptionDTO) {
        LOG.debug("Request to save DepartureRoomOption : {}", departureRoomOptionDTO);
        DepartureRoomOption departureRoomOption = departureRoomOptionMapper.toEntity(departureRoomOptionDTO);
        departureRoomOption = departureRoomOptionRepository.save(departureRoomOption);
        return departureRoomOptionMapper.toDto(departureRoomOption);
    }

    @Override
    public DepartureRoomOptionDTO update(DepartureRoomOptionDTO departureRoomOptionDTO) {
        LOG.debug("Request to update DepartureRoomOption : {}", departureRoomOptionDTO);
        DepartureRoomOption departureRoomOption = departureRoomOptionMapper.toEntity(departureRoomOptionDTO);
        departureRoomOption = departureRoomOptionRepository.save(departureRoomOption);
        return departureRoomOptionMapper.toDto(departureRoomOption);
    }

    @Override
    public Optional<DepartureRoomOptionDTO> partialUpdate(DepartureRoomOptionDTO departureRoomOptionDTO) {
        LOG.debug("Request to partially update DepartureRoomOption : {}", departureRoomOptionDTO);

        return departureRoomOptionRepository
            .findById(departureRoomOptionDTO.getId())
            .map(existingDepartureRoomOption -> {
                departureRoomOptionMapper.partialUpdate(existingDepartureRoomOption, departureRoomOptionDTO);

                return existingDepartureRoomOption;
            })
            .map(departureRoomOptionRepository::save)
            .map(departureRoomOptionMapper::toDto);
    }

    public Page<DepartureRoomOptionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return departureRoomOptionRepository.findAllWithEagerRelationships(pageable).map(departureRoomOptionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DepartureRoomOptionDTO> findOne(Long id) {
        LOG.debug("Request to get DepartureRoomOption : {}", id);
        return departureRoomOptionRepository.findOneWithEagerRelationships(id).map(departureRoomOptionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete DepartureRoomOption : {}", id);
        departureRoomOptionRepository.deleteById(id);
    }
}
