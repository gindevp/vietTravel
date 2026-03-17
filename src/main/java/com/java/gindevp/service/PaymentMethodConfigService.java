package com.java.gindevp.service;

import com.java.gindevp.service.dto.PaymentMethodConfigDTO;
import java.util.List;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.java.gindevp.domain.PaymentMethodConfig}.
 */
public interface PaymentMethodConfigService {
    PaymentMethodConfigDTO save(PaymentMethodConfigDTO dto);

    PaymentMethodConfigDTO update(PaymentMethodConfigDTO dto);

    Optional<PaymentMethodConfigDTO> partialUpdate(PaymentMethodConfigDTO dto);

    List<PaymentMethodConfigDTO> findAll();

    Optional<PaymentMethodConfigDTO> findOne(Long id);

    void delete(Long id);
}
