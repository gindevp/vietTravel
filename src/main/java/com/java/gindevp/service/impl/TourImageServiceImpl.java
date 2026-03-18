package com.java.gindevp.service.impl;

import com.java.gindevp.domain.TourImage;
import com.java.gindevp.repository.TourImageRepository;
import com.java.gindevp.service.TourImageService;
import com.java.gindevp.service.dto.TourImageDTO;
import com.java.gindevp.service.mapper.TourImageMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.TourImage}.
 */
@Service
@Transactional
public class TourImageServiceImpl implements TourImageService {

    private static final Logger LOG = LoggerFactory.getLogger(TourImageServiceImpl.class);

    private final TourImageRepository tourImageRepository;

    private final TourImageMapper tourImageMapper;

    public TourImageServiceImpl(TourImageRepository tourImageRepository, TourImageMapper tourImageMapper) {
        this.tourImageRepository = tourImageRepository;
        this.tourImageMapper = tourImageMapper;
    }

    @Override
    public TourImageDTO save(TourImageDTO tourImageDTO) {
        LOG.debug("Request to save TourImage : {}", tourImageDTO);
        TourImage tourImage = tourImageMapper.toEntity(tourImageDTO);
        tourImage = tourImageRepository.save(tourImage);
        return tourImageMapper.toDto(tourImage);
    }

    @Override
    public TourImageDTO update(TourImageDTO tourImageDTO) {
        LOG.debug("Request to update TourImage : {}", tourImageDTO);
        TourImage tourImage = tourImageMapper.toEntity(tourImageDTO);
        tourImage = tourImageRepository.save(tourImage);
        return tourImageMapper.toDto(tourImage);
    }

    @Override
    public Optional<TourImageDTO> partialUpdate(TourImageDTO tourImageDTO) {
        LOG.debug("Request to partially update TourImage : {}", tourImageDTO);

        return tourImageRepository
            .findById(tourImageDTO.getId())
            .map(existingTourImage -> {
                tourImageMapper.partialUpdate(existingTourImage, tourImageDTO);

                return existingTourImage;
            })
            .map(tourImageRepository::save)
            .map(tourImageMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TourImageDTO> findAll() {
        LOG.debug("Request to get all TourImages");
        return tourImageRepository
            .findAllWithToOneRelationships()
            .stream()
            .map(tourImageMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<TourImageDTO> findAllWithEagerRelationships(Pageable pageable) {
        return tourImageRepository.findAllWithEagerRelationships(pageable).map(tourImageMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TourImageDTO> findOne(Long id) {
        LOG.debug("Request to get TourImage : {}", id);
        return tourImageRepository.findOneWithEagerRelationships(id).map(tourImageMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TourImageDTO> findByTourId(Long tourId, Pageable pageable) {
        LOG.debug("Request to get TourImages for tourId : {}", tourId);
        return tourImageRepository
            .findPageByTourId(tourId, pageable)
            .getContent()
            .stream()
            .map(tourImageMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TourImage : {}", id);
        tourImageRepository.deleteById(id);
    }
}
