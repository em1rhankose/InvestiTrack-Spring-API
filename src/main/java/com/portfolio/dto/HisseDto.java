package com.portfolio.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class HisseDto {

    private Long userId;

    @NotBlank(message = "Sembol Alanı Boş Olamaz!")
    private String sembol;

    @NotBlank(message = "Ad Alanı Boş Olamaz!")
    private String ad;

    @Positive(message = "Fiyat 0'dan Büyük Olmalı!")
    private double alisFiyati;

    @Min(value = 1, message = "Adet En Az 1 Olmalı!")
    private int adet;

    private double guncelFiyat;

}
