package com.java.gindevp.repository;

import com.java.gindevp.domain.PaymentMethodConfig;
import com.java.gindevp.domain.enumeration.PaymentMethod;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PaymentMethodConfig entity.
 */
@Repository
public interface PaymentMethodConfigRepository extends JpaRepository<PaymentMethodConfig, Long> {
    Optional<PaymentMethodConfig> findOneByMethod(PaymentMethod method);
}
