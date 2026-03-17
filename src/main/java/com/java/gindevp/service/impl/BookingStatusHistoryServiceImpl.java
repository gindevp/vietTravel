package com.java.gindevp.service.impl;

import com.java.gindevp.domain.BookingStatusHistory;
import com.java.gindevp.repository.BookingStatusHistoryRepository;
import com.java.gindevp.service.BookingStatusHistoryService;
import com.java.gindevp.service.dto.BookingStatusHistoryDTO;
import com.java.gindevp.service.mapper.BookingStatusHistoryMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.BookingStatusHistory}.
 */
@Service
@Transactional
public class BookingStatusHistoryServiceImpl implements BookingStatusHistoryService {

    private static final Logger LOG = LoggerFactory.getLogger(BookingStatusHistoryServiceImpl.class);

    private final BookingStatusHistoryRepository bookingStatusHistoryRepository;

    private final BookingStatusHistoryMapper bookingStatusHistoryMapper;

    public BookingStatusHistoryServiceImpl(
        BookingStatusHistoryRepository bookingStatusHistoryRepository,
        BookingStatusHistoryMapper bookingStatusHistoryMapper
    ) {
        this.bookingStatusHistoryRepository = bookingStatusHistoryRepository;
        this.bookingStatusHistoryMapper = bookingStatusHistoryMapper;
    }

    @Override
    public BookingStatusHistoryDTO save(BookingStatusHistoryDTO bookingStatusHistoryDTO) {
        LOG.debug("Request to save BookingStatusHistory : {}", bookingStatusHistoryDTO);
        BookingStatusHistory bookingStatusHistory = bookingStatusHistoryMapper.toEntity(bookingStatusHistoryDTO);
        bookingStatusHistory = bookingStatusHistoryRepository.save(bookingStatusHistory);
        return bookingStatusHistoryMapper.toDto(bookingStatusHistory);
    }

    @Override
    public BookingStatusHistoryDTO update(BookingStatusHistoryDTO bookingStatusHistoryDTO) {
        LOG.debug("Request to update BookingStatusHistory : {}", bookingStatusHistoryDTO);
        BookingStatusHistory bookingStatusHistory = bookingStatusHistoryMapper.toEntity(bookingStatusHistoryDTO);
        bookingStatusHistory = bookingStatusHistoryRepository.save(bookingStatusHistory);
        return bookingStatusHistoryMapper.toDto(bookingStatusHistory);
    }

    @Override
    public Optional<BookingStatusHistoryDTO> partialUpdate(BookingStatusHistoryDTO bookingStatusHistoryDTO) {
        LOG.debug("Request to partially update BookingStatusHistory : {}", bookingStatusHistoryDTO);

        return bookingStatusHistoryRepository
            .findById(bookingStatusHistoryDTO.getId())
            .map(existingBookingStatusHistory -> {
                bookingStatusHistoryMapper.partialUpdate(existingBookingStatusHistory, bookingStatusHistoryDTO);

                return existingBookingStatusHistory;
            })
            .map(bookingStatusHistoryRepository::save)
            .map(bookingStatusHistoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingStatusHistoryDTO> findAll() {
        LOG.debug("Request to get all BookingStatusHistories");
        return bookingStatusHistoryRepository
            .findAll()
            .stream()
            .map(bookingStatusHistoryMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<BookingStatusHistoryDTO> findAllWithEagerRelationships(Pageable pageable) {
        return bookingStatusHistoryRepository.findAllWithEagerRelationships(pageable).map(bookingStatusHistoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BookingStatusHistoryDTO> findOne(Long id) {
        LOG.debug("Request to get BookingStatusHistory : {}", id);
        return bookingStatusHistoryRepository.findOneWithEagerRelationships(id).map(bookingStatusHistoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete BookingStatusHistory : {}", id);
        bookingStatusHistoryRepository.deleteById(id);
    }
}
