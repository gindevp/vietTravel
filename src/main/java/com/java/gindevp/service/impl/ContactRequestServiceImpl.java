package com.java.gindevp.service.impl;

import com.java.gindevp.domain.ContactRequest;
import com.java.gindevp.repository.ContactRequestRepository;
import com.java.gindevp.service.ContactRequestService;
import com.java.gindevp.service.dto.ContactRequestDTO;
import com.java.gindevp.service.mapper.ContactRequestMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.ContactRequest}.
 */
@Service
@Transactional
public class ContactRequestServiceImpl implements ContactRequestService {

    private static final Logger LOG = LoggerFactory.getLogger(ContactRequestServiceImpl.class);

    private final ContactRequestRepository contactRequestRepository;

    private final ContactRequestMapper contactRequestMapper;

    public ContactRequestServiceImpl(ContactRequestRepository contactRequestRepository, ContactRequestMapper contactRequestMapper) {
        this.contactRequestRepository = contactRequestRepository;
        this.contactRequestMapper = contactRequestMapper;
    }

    @Override
    public ContactRequestDTO save(ContactRequestDTO contactRequestDTO) {
        LOG.debug("Request to save ContactRequest : {}", contactRequestDTO);
        ContactRequest contactRequest = contactRequestMapper.toEntity(contactRequestDTO);
        contactRequest = contactRequestRepository.save(contactRequest);
        return contactRequestMapper.toDto(contactRequest);
    }

    @Override
    public ContactRequestDTO update(ContactRequestDTO contactRequestDTO) {
        LOG.debug("Request to update ContactRequest : {}", contactRequestDTO);
        ContactRequest contactRequest = contactRequestMapper.toEntity(contactRequestDTO);
        contactRequest = contactRequestRepository.save(contactRequest);
        return contactRequestMapper.toDto(contactRequest);
    }

    @Override
    public Optional<ContactRequestDTO> partialUpdate(ContactRequestDTO contactRequestDTO) {
        LOG.debug("Request to partially update ContactRequest : {}", contactRequestDTO);

        return contactRequestRepository
            .findById(contactRequestDTO.getId())
            .map(existingContactRequest -> {
                contactRequestMapper.partialUpdate(existingContactRequest, contactRequestDTO);

                return existingContactRequest;
            })
            .map(contactRequestRepository::save)
            .map(contactRequestMapper::toDto);
    }

    public Page<ContactRequestDTO> findAllWithEagerRelationships(Pageable pageable) {
        return contactRequestRepository.findAllWithEagerRelationships(pageable).map(contactRequestMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ContactRequestDTO> findOne(Long id) {
        LOG.debug("Request to get ContactRequest : {}", id);
        return contactRequestRepository.findOneWithEagerRelationships(id).map(contactRequestMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ContactRequest : {}", id);
        contactRequestRepository.deleteById(id);
    }
}
