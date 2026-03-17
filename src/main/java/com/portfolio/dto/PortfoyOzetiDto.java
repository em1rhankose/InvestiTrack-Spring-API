package com.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PortfoyOzetiDto {

    private double toplamMaliyet;
    private double toplamDeger;
    private double genelKarZarar;
    private double genelKarZararYuzde;
}
