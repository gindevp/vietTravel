package com.java.gindevp.service.impl;

import com.java.gindevp.domain.ReviewMedia;
import com.java.gindevp.repository.ReviewMediaRepository;
import com.java.gindevp.service.ReviewMediaService;
import com.java.gindevp.service.dto.ReviewMediaDTO;
import com.java.gindevp.service.mapper.ReviewMediaMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.ReviewMedia}.
 */
@Service
@Transactional
public class ReviewMediaServiceImpl implements ReviewMediaService {

    private static final Logger LOG = LoggerFactory.getLogger(ReviewMediaServiceImpl.class);

    private final ReviewMediaRepository reviewMediaRepository;

    private final ReviewMediaMapper reviewMediaMapper;

    public ReviewMediaServiceImpl(ReviewMediaRepository reviewMediaRepository, ReviewMediaMapper reviewMediaMapper) {
        this.reviewMediaRepository = reviewMediaRepository;
        this.reviewMediaMapper = reviewMediaMapper;
    }

    @Override
    public ReviewMediaDTO save(ReviewMediaDTO reviewMediaDTO) {
        LOG.debug("Request to save ReviewMedia : {}", reviewMediaDTO);
        ReviewMedia reviewMedia = reviewMediaMapper.toEntity(reviewMediaDTO);
        reviewMedia = reviewMediaRepository.save(reviewMedia);
        return reviewMediaMapper.toDto(reviewMedia);
    }

    @Override
    public ReviewMediaDTO update(ReviewMediaDTO reviewMediaDTO) {
        LOG.debug("Request to update ReviewMedia : {}", reviewMediaDTO);
        ReviewMedia reviewMedia = reviewMediaMapper.toEntity(reviewMediaDTO);
        reviewMedia = reviewMediaRepository.save(reviewMedia);
        return reviewMediaMapper.toDto(reviewMedia);
    }

    @Override
    public Optional<ReviewMediaDTO> partialUpdate(ReviewMediaDTO reviewMediaDTO) {
        LOG.debug("Request to partially update ReviewMedia : {}", reviewMediaDTO);

        return reviewMediaRepository
            .findById(reviewMediaDTO.getId())
            .map(existingReviewMedia -> {
                reviewMediaMapper.partialUpdate(existingReviewMedia, reviewMediaDTO);

                return existingReviewMedia;
            })
            .map(reviewMediaRepository::save)
            .map(reviewMediaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewMediaDTO> findAll() {
        LOG.debug("Request to get all ReviewMedias");
        return reviewMediaRepository.findAll().stream().map(reviewMediaMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<ReviewMediaDTO> findAllWithEagerRelationships(Pageable pageable) {
        return reviewMediaRepository.findAllWithEagerRelationships(pageable).map(reviewMediaMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ReviewMediaDTO> findOne(Long id) {
        LOG.debug("Request to get ReviewMedia : {}", id);
        return reviewMediaRepository.findOneWithEagerRelationships(id).map(reviewMediaMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ReviewMedia : {}", id);
        reviewMediaRepository.deleteById(id);
    }
}
