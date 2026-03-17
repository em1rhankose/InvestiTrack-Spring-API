package com.portfolio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HisseAnalizDto {

    private String sembol;
    private double maliyet;
    private double anlikDeger;
    private double karZararTL;
    private double karZararYuzde;
}
