package com.portfolio.dto;

import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FiyatGuncelleDto {

    private Long id;
    @Positive(message = "Yeni Fiyat Pozitif Olmalı!")
    private double yeniFiyat;
}
