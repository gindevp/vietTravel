package com.java.gindevp.service.impl;

import com.java.gindevp.domain.PaymentMethodConfig;
import com.java.gindevp.repository.PaymentMethodConfigRepository;
import com.java.gindevp.service.PaymentMethodConfigService;
import com.java.gindevp.service.dto.PaymentMethodConfigDTO;
import com.java.gindevp.service.mapper.PaymentMethodConfigMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.PaymentMethodConfig}.
 */
@Service
@Transactional
public class PaymentMethodConfigServiceImpl implements PaymentMethodConfigService {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentMethodConfigServiceImpl.class);

    private final PaymentMethodConfigRepository repository;

    private final PaymentMethodConfigMapper mapper;

    public PaymentMethodConfigServiceImpl(PaymentMethodConfigRepository repository, PaymentMethodConfigMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public PaymentMethodConfigDTO save(PaymentMethodConfigDTO dto) {
        LOG.debug("Request to save PaymentMethodConfig : {}", dto);
        PaymentMethodConfig entity = mapper.toEntity(dto);
        entity = repository.save(entity);
        return mapper.toDto(entity);
    }

    @Override
    public PaymentMethodConfigDTO update(PaymentMethodConfigDTO dto) {
        LOG.debug("Request to update PaymentMethodConfig : {}", dto);
        PaymentMethodConfig entity = mapper.toEntity(dto);
        entity = repository.save(entity);
        return mapper.toDto(entity);
    }

    @Override
    public Optional<PaymentMethodConfigDTO> partialUpdate(PaymentMethodConfigDTO dto) {
        LOG.debug("Request to partially update PaymentMethodConfig : {}", dto);
        return repository
            .findById(dto.getId())
            .map(existing -> {
                mapper.partialUpdate(existing, dto);
                return existing;
            })
            .map(repository::save)
            .map(mapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentMethodConfigDTO> findAll() {
        LOG.debug("Request to get all PaymentMethodConfigs");
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PaymentMethodConfigDTO> findOne(Long id) {
        LOG.debug("Request to get PaymentMethodConfig : {}", id);
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PaymentMethodConfig : {}", id);
        repository.deleteById(id);
    }
}
