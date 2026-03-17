package com.portfolio.service;

import com.portfolio.dto.HisseDto;
import com.portfolio.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto save(UserDto userDto);

    List<UserDto> hepsiniGetir();

    UserDto getById(Long id);

}
