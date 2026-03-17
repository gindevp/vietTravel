package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.PaymentMethodConfig;
import com.java.gindevp.service.dto.PaymentMethodConfigDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PaymentMethodConfig} and its DTO {@link PaymentMethodConfigDTO}.
 */
@Mapper(componentModel = "spring")
public interface PaymentMethodConfigMapper extends EntityMapper<PaymentMethodConfigDTO, PaymentMethodConfig> {}
