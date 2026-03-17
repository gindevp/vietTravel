package com.java.gindevp.service.mapper;

import com.java.gindevp.domain.Agency;
import com.java.gindevp.domain.Article;
import com.java.gindevp.domain.User;
import com.java.gindevp.service.dto.AgencyDTO;
import com.java.gindevp.service.dto.ArticleDTO;
import com.java.gindevp.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Article} and its DTO {@link ArticleDTO}.
 */
@Mapper(componentModel = "spring")
public interface ArticleMapper extends EntityMapper<ArticleDTO, Article> {
    @Mapping(target = "agency", source = "agency", qualifiedByName = "agencyName")
    @Mapping(target = "author", source = "author", qualifiedByName = "userLogin")
    ArticleDTO toDto(Article s);

    @Named("agencyName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    AgencyDTO toDtoAgencyName(Agency agency);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);
}
