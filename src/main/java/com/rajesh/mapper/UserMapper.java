package com.rajesh.mapper;

import com.rajesh.entity.UserEntity;
import com.rajesh.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User mapEntityToDto(UserEntity userEntity);

    List<User> mapEntitiesToDtos(List<UserEntity> userEntities);
}
