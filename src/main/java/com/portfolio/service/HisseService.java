package com.portfolio.service;

import com.portfolio.dto.HisseAnalizDto;
import com.portfolio.dto.HisseDto;
import com.portfolio.dto.PortfoyOzetiDto;
import com.portfolio.model.Hisse;
import java.util.List;
import java.util.Optional;

public interface HisseService {

    public List<HisseDto> butunHisseleriGetir();

    public Optional<HisseDto> hisseGetir(Long id);

    public HisseDto hisseKaydet(HisseDto hisseDto);

    public String hisseSat(Long id);

    public String fiyatGuncelle(Long id, double yeniFiyat);

    public HisseAnalizDto hisseAnalizEt(Long id);

    public PortfoyOzetiDto tumPortfoyuAnalizEt();

}
















