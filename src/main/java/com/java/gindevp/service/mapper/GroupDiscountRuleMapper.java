package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.GroupDiscountRule;
import com.java.gindevp.domain.Tour;
import com.java.gindevp.service.dto.GroupDiscountRuleDTO;
import com.java.gindevp.service.dto.TourDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link GroupDiscountRule} and its DTO {@link GroupDiscountRuleDTO}.
 */
@Mapper(componentModel = "spring")
public interface GroupDiscountRuleMapper extends EntityMapper<GroupDiscountRuleDTO, GroupDiscountRule> {
    @Mapping(target = "tour", source = "tour", qualifiedByName = "tourName")
    GroupDiscountRuleDTO toDto(GroupDiscountRule s);

    @Named("tourName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    TourDTO toDtoTourName(Tour tour);
}
