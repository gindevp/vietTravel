package com.java.gindevp.service.impl;

import com.java.gindevp.domain.GroupDiscountRule;
import com.java.gindevp.repository.GroupDiscountRuleRepository;
import com.java.gindevp.service.GroupDiscountRuleService;
import com.java.gindevp.service.dto.GroupDiscountRuleDTO;
import com.java.gindevp.service.mapper.GroupDiscountRuleMapper;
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
 * Service Implementation for managing {@link com.java.gindevp.domain.GroupDiscountRule}.
 */
@Service
@Transactional
public class GroupDiscountRuleServiceImpl implements GroupDiscountRuleService {

    private static final Logger LOG = LoggerFactory.getLogger(GroupDiscountRuleServiceImpl.class);

    private final GroupDiscountRuleRepository groupDiscountRuleRepository;

    private final GroupDiscountRuleMapper groupDiscountRuleMapper;

    public GroupDiscountRuleServiceImpl(
        GroupDiscountRuleRepository groupDiscountRuleRepository,
        GroupDiscountRuleMapper groupDiscountRuleMapper
    ) {
        this.groupDiscountRuleRepository = groupDiscountRuleRepository;
        this.groupDiscountRuleMapper = groupDiscountRuleMapper;
    }

    @Override
    public GroupDiscountRuleDTO save(GroupDiscountRuleDTO groupDiscountRuleDTO) {
        LOG.debug("Request to save GroupDiscountRule : {}", groupDiscountRuleDTO);
        GroupDiscountRule groupDiscountRule = groupDiscountRuleMapper.toEntity(groupDiscountRuleDTO);
        groupDiscountRule = groupDiscountRuleRepository.save(groupDiscountRule);
        return groupDiscountRuleMapper.toDto(groupDiscountRule);
    }

    @Override
    public GroupDiscountRuleDTO update(GroupDiscountRuleDTO groupDiscountRuleDTO) {
        LOG.debug("Request to update GroupDiscountRule : {}", groupDiscountRuleDTO);
        GroupDiscountRule groupDiscountRule = groupDiscountRuleMapper.toEntity(groupDiscountRuleDTO);
        groupDiscountRule = groupDiscountRuleRepository.save(groupDiscountRule);
        return groupDiscountRuleMapper.toDto(groupDiscountRule);
    }

    @Override
    public Optional<GroupDiscountRuleDTO> partialUpdate(GroupDiscountRuleDTO groupDiscountRuleDTO) {
        LOG.debug("Request to partially update GroupDiscountRule : {}", groupDiscountRuleDTO);

        return groupDiscountRuleRepository
            .findById(groupDiscountRuleDTO.getId())
            .map(existingGroupDiscountRule -> {
                groupDiscountRuleMapper.partialUpdate(existingGroupDiscountRule, groupDiscountRuleDTO);

                return existingGroupDiscountRule;
            })
            .map(groupDiscountRuleRepository::save)
            .map(groupDiscountRuleMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroupDiscountRuleDTO> findAll() {
        LOG.debug("Request to get all GroupDiscountRules");
        return groupDiscountRuleRepository
            .findAll()
            .stream()
            .map(groupDiscountRuleMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    public Page<GroupDiscountRuleDTO> findAllWithEagerRelationships(Pageable pageable) {
        return groupDiscountRuleRepository.findAllWithEagerRelationships(pageable).map(groupDiscountRuleMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GroupDiscountRuleDTO> findOne(Long id) {
        LOG.debug("Request to get GroupDiscountRule : {}", id);
        return groupDiscountRuleRepository.findOneWithEagerRelationships(id).map(groupDiscountRuleMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete GroupDiscountRule : {}", id);
        groupDiscountRuleRepository.deleteById(id);
    }
}
