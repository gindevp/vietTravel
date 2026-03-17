package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Payment;
import com.java.gindevp.domain.enumeration.PaymentMethod;
import com.java.gindevp.repository.PaymentMethodConfigRepository;
import com.java.gindevp.repository.PaymentRepository;
import com.java.gindevp.service.PaymentService;
import com.java.gindevp.service.dto.PaymentDTO;
import com.java.gindevp.service.mapper.PaymentMapper;
import com.java.gindevp.web.rest.errors.BadRequestAlertException;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.java.gindevp.domain.Payment}.
 */
@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentServiceImpl.class);

    private final PaymentRepository paymentRepository;

    private final PaymentMapper paymentMapper;

    private final PaymentMethodConfigRepository paymentMethodConfigRepository;

    public PaymentServiceImpl(
        PaymentRepository paymentRepository,
        PaymentMapper paymentMapper,
        PaymentMethodConfigRepository paymentMethodConfigRepository
    ) {
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
        this.paymentMethodConfigRepository = paymentMethodConfigRepository;
    }

    private void validateMethodActive(PaymentMethod method) {
        if (method == null) return;
        // Nếu có cấu hình method và đang tắt -> chặn
        paymentMethodConfigRepository
            .findOneByMethod(method)
            .filter(cfg -> Boolean.FALSE.equals(cfg.getActive()))
            .ifPresent(cfg -> {
                throw new BadRequestAlertException(
                    "Phương thức thanh toán đang tạm dừng. Vui lòng chọn phương thức khác.",
                    "payment",
                    "paymentMethodInactive"
                );
            });
    }

    @Override
    public PaymentDTO save(PaymentDTO paymentDTO) {
        LOG.debug("Request to save Payment : {}", paymentDTO);
        validateMethodActive(paymentDTO.getMethod());
        Payment payment = paymentMapper.toEntity(paymentDTO);
        payment = paymentRepository.save(payment);
        return paymentMapper.toDto(payment);
    }

    @Override
    public PaymentDTO update(PaymentDTO paymentDTO) {
        LOG.debug("Request to update Payment : {}", paymentDTO);
        validateMethodActive(paymentDTO.getMethod());
        Payment payment = paymentMapper.toEntity(paymentDTO);
        payment = paymentRepository.save(payment);
        return paymentMapper.toDto(payment);
    }

    @Override
    public Optional<PaymentDTO> partialUpdate(PaymentDTO paymentDTO) {
        LOG.debug("Request to partially update Payment : {}", paymentDTO);

        return paymentRepository
            .findById(paymentDTO.getId())
            .map(existingPayment -> {
                paymentMapper.partialUpdate(existingPayment, paymentDTO);

                return existingPayment;
            })
            .map(paymentRepository::save)
            .map(paymentMapper::toDto);
    }

    public Page<PaymentDTO> findAllWithEagerRelationships(Pageable pageable) {
        return paymentRepository.findAllWithEagerRelationships(pageable).map(paymentMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PaymentDTO> findOne(Long id) {
        LOG.debug("Request to get Payment : {}", id);
        return paymentRepository.findOneWithEagerRelationships(id).map(paymentMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Payment : {}", id);
        paymentRepository.deleteById(id);
    }
}
