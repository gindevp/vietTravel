package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Agency;
import com.java.gindevp.repository.AgencyRepository;
import com.java.gindevp.service.AgencyService;
import com.java.gindevp.service.dto.AgencyDTO;
import com.java.gindevp.service.mapper.AgencyMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.Agency}.
 */
@Service
@Transactional
public class AgencyServiceImpl implements AgencyService {

    private static final Logger LOG = LoggerFactory.getLogger(AgencyServiceImpl.class);

    private final AgencyRepository agencyRepository;

    private final AgencyMapper agencyMapper;

    public AgencyServiceImpl(AgencyRepository agencyRepository, AgencyMapper agencyMapper) {
        this.agencyRepository = agencyRepository;
        this.agencyMapper = agencyMapper;
    }

    @Override
    public AgencyDTO save(AgencyDTO agencyDTO) {
        LOG.debug("Request to save Agency : {}", agencyDTO);
        Agency agency = agencyMapper.toEntity(agencyDTO);
        agency = agencyRepository.save(agency);
        return agencyMapper.toDto(agency);
    }

    @Override
    public AgencyDTO update(AgencyDTO agencyDTO) {
        LOG.debug("Request to update Agency : {}", agencyDTO);
        Agency agency = agencyMapper.toEntity(agencyDTO);
        agency = agencyRepository.save(agency);
        return agencyMapper.toDto(agency);
    }

    @Override
    public Optional<AgencyDTO> partialUpdate(AgencyDTO agencyDTO) {
        LOG.debug("Request to partially update Agency : {}", agencyDTO);

        return agencyRepository
            .findById(agencyDTO.getId())
            .map(existingAgency -> {
                agencyMapper.partialUpdate(existingAgency, agencyDTO);

                return existingAgency;
            })
            .map(agencyRepository::save)
            .map(agencyMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgencyDTO> findAll() {
        LOG.debug("Request to get all Agencies");
        return agencyRepository.findAll().stream().map(agencyMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<AgencyDTO> findAllWithEagerRelationships(Pageable pageable) {
        return agencyRepository.findAllWithEagerRelationships(pageable).map(agencyMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AgencyDTO> findOne(Long id) {
        LOG.debug("Request to get Agency : {}", id);
        return agencyRepository.findOneWithEagerRelationships(id).map(agencyMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Agency : {}", id);
        agencyRepository.deleteById(id);
    }
}
