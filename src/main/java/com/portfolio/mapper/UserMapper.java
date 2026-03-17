package com.portfolio.mapper;

import com.portfolio.dto.UserDto;
import com.portfolio.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserDto toDto(User user);

    @Mapping(target = "hisseler", ignore = true)
    User toEntity(UserDto userDto);

}
