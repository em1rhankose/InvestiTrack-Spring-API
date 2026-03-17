package com.portfolio.service.impl;

import com.portfolio.dto.UserDto;
import com.portfolio.mapper.UserMapper;
import com.portfolio.model.User;
import com.portfolio.repository.UserRepository;
import com.portfolio.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Override
    public UserDto save(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        user = userRepository.save(user);
        return userMapper.toDto(user);
    }

    @Override
    public List<UserDto> hepsiniGetir() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Kullanıcı Bulunamadı!"));
        return userMapper.toDto(user);
    }


























}
