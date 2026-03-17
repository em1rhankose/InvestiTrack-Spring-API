package com.portfolio.mapper;

import com.portfolio.dto.HisseDto;
import com.portfolio.model.Hisse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HisseMapper {

    @Mapping(target = "user", ignore = true)
    Hisse toEntity(HisseDto hisseDto);

    @Mapping(source = "user.id", target = "userId")
    HisseDto toDto(Hisse hisse);

    List<HisseDto> toDtoList(List<Hisse> hisseler);

}
