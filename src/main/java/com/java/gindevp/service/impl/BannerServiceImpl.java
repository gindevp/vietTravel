package com.java.gindevp.service.impl;

import com.java.gindevp.domain.Banner;
import com.java.gindevp.repository.BannerRepository;
import com.java.gindevp.service.BannerService;
import com.java.gindevp.service.dto.BannerDTO;
import com.java.gindevp.service.mapper.BannerMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.Banner}.
 */
@Service
@Transactional
public class BannerServiceImpl implements BannerService {

    private static final Logger LOG = LoggerFactory.getLogger(BannerServiceImpl.class);

    private final BannerRepository bannerRepository;

    private final BannerMapper bannerMapper;

    public BannerServiceImpl(BannerRepository bannerRepository, BannerMapper bannerMapper) {
        this.bannerRepository = bannerRepository;
        this.bannerMapper = bannerMapper;
    }

    @Override
    public BannerDTO save(BannerDTO bannerDTO) {
        LOG.debug("Request to save Banner : {}", bannerDTO);
        Banner banner = bannerMapper.toEntity(bannerDTO);
        banner = bannerRepository.save(banner);
        return bannerMapper.toDto(banner);
    }

    @Override
    public BannerDTO update(BannerDTO bannerDTO) {
        LOG.debug("Request to update Banner : {}", bannerDTO);
        Banner banner = bannerMapper.toEntity(bannerDTO);
        banner = bannerRepository.save(banner);
        return bannerMapper.toDto(banner);
    }

    @Override
    public Optional<BannerDTO> partialUpdate(BannerDTO bannerDTO) {
        LOG.debug("Request to partially update Banner : {}", bannerDTO);

        return bannerRepository
            .findById(bannerDTO.getId())
            .map(existingBanner -> {
                bannerMapper.partialUpdate(existingBanner, bannerDTO);

                return existingBanner;
            })
            .map(bannerRepository::save)
            .map(bannerMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BannerDTO> findAll() {
        LOG.debug("Request to get all Banners");
        return bannerRepository.findAll().stream().map(bannerMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<BannerDTO> findAllWithEagerRelationships(Pageable pageable) {
        return bannerRepository.findAllWithEagerRelationships(pageable).map(bannerMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BannerDTO> findOne(Long id) {
        LOG.debug("Request to get Banner : {}", id);
        return bannerRepository.findOneWithEagerRelationships(id).map(bannerMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Banner : {}", id);
        bannerRepository.deleteById(id);
    }
}
