package com.portfolio.service.impl;

import com.portfolio.dto.HisseDto;
import com.portfolio.mapper.HisseMapper;
import com.portfolio.model.Hisse;
import com.portfolio.model.User;
import com.portfolio.repository.HisseRepository;
import com.portfolio.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HisseServiceImplTest {

    @Mock
    private HisseRepository hisseRepository;

    @Mock
    private HisseMapper hisseMapper;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private HisseServiceImpl hisseService;

    @Test
    void shouldSaveHisseSuccessfully() {

        HisseDto inputDto = new HisseDto();
        inputDto.setUserId(1L);
        inputDto.setSembol("THYAO");
        inputDto.setAlisFiyati(100.0);

        User mockUser = new User();
        mockUser.setId(1L);

        Hisse mockHisse = new Hisse();
        mockHisse.setSembol("THYAO");
        mockHisse.setUser(mockUser);

        when(hisseMapper.toEntity(any())).thenReturn(mockHisse);
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
        when(hisseRepository.save(any())).thenReturn(mockHisse);
        when(hisseMapper.toDto(any())).thenReturn(inputDto);

        HisseDto result = hisseService.hisseKaydet(inputDto);

        assertNotNull(result);
        assertEquals("THYAO", result.getSembol());
        verify(hisseRepository, times(1)).save(any());
        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        HisseDto inputDto = new HisseDto();
        inputDto.setUserId(99L);
        inputDto.setSembol("EREGL");

        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            hisseService.hisseKaydet(inputDto);
        });

        assertEquals("Kullanıcı Bulunamadı", exception.getMessage());

        verify(hisseRepository, never()).save(any());
    }
}