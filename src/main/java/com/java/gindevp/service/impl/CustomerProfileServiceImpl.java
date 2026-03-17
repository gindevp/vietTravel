package com.java.gindevp.service.impl;

import com.java.gindevp.domain.CustomerProfile;
import com.java.gindevp.repository.CustomerProfileRepository;
import com.java.gindevp.service.CustomerProfileService;
import com.java.gindevp.service.dto.CustomerProfileDTO;
import com.java.gindevp.service.mapper.CustomerProfileMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.CustomerProfile}.
 */
@Service
@Transactional
public class CustomerProfileServiceImpl implements CustomerProfileService {

    private static final Logger LOG = LoggerFactory.getLogger(CustomerProfileServiceImpl.class);

    private final CustomerProfileRepository customerProfileRepository;

    private final CustomerProfileMapper customerProfileMapper;

    public CustomerProfileServiceImpl(CustomerProfileRepository customerProfileRepository, CustomerProfileMapper customerProfileMapper) {
        this.customerProfileRepository = customerProfileRepository;
        this.customerProfileMapper = customerProfileMapper;
    }

    @Override
    public CustomerProfileDTO save(CustomerProfileDTO customerProfileDTO) {
        LOG.debug("Request to save CustomerProfile : {}", customerProfileDTO);
        CustomerProfile customerProfile = customerProfileMapper.toEntity(customerProfileDTO);
        customerProfile = customerProfileRepository.save(customerProfile);
        return customerProfileMapper.toDto(customerProfile);
    }

    @Override
    public CustomerProfileDTO update(CustomerProfileDTO customerProfileDTO) {
        LOG.debug("Request to update CustomerProfile : {}", customerProfileDTO);
        CustomerProfile customerProfile = customerProfileMapper.toEntity(customerProfileDTO);
        customerProfile = customerProfileRepository.save(customerProfile);
        return customerProfileMapper.toDto(customerProfile);
    }

    @Override
    public Optional<CustomerProfileDTO> partialUpdate(CustomerProfileDTO customerProfileDTO) {
        LOG.debug("Request to partially update CustomerProfile : {}", customerProfileDTO);

        return customerProfileRepository
            .findById(customerProfileDTO.getId())
            .map(existingCustomerProfile -> {
                customerProfileMapper.partialUpdate(existingCustomerProfile, customerProfileDTO);

                return existingCustomerProfile;
            })
            .map(customerProfileRepository::save)
            .map(customerProfileMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerProfileDTO> findAll() {
        LOG.debug("Request to get all CustomerProfiles");
        return customerProfileRepository
            .findAll()
            .stream()
            .map(customerProfileMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<CustomerProfileDTO> findAllWithEagerRelationships(Pageable pageable) {
        return customerProfileRepository.findAllWithEagerRelationships(pageable).map(customerProfileMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CustomerProfileDTO> findOne(Long id) {
        LOG.debug("Request to get CustomerProfile : {}", id);
        return customerProfileRepository.findOneWithEagerRelationships(id).map(customerProfileMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete CustomerProfile : {}", id);
        customerProfileRepository.deleteById(id);
    }
}
