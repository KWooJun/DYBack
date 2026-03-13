package com.dongyoung.mes.system.user_add.dto;

import com.dongyoung.mes.system.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity toEntity(UserDTO dto);
    void updateEntityFromDto(UserDTO dto, @MappingTarget UserEntity entity);
}