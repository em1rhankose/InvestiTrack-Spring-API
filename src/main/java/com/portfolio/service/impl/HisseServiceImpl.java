package com.portfolio.service.impl;

import com.portfolio.dto.HisseAnalizDto;
import com.portfolio.dto.HisseDto;
import com.portfolio.dto.PortfoyOzetiDto;
import com.portfolio.mapper.HisseMapper;
import com.portfolio.model.Hisse;
import com.portfolio.model.User;
import com.portfolio.repository.HisseRepository;
import com.portfolio.repository.UserRepository;
import com.portfolio.service.HisseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class HisseServiceImpl implements HisseService {

    private final HisseRepository hisseRepository;
    private final HisseMapper hisseMapper;
    private final UserRepository userRepository;

    @Override
    public List<HisseDto> butunHisseleriGetir(){
        return hisseMapper.toDtoList(hisseRepository.findAll());
    }

    @Override
    public Optional<HisseDto> hisseGetir(Long id){
        return hisseRepository.findById(id).map(hisseMapper::toDto);
    }

    @Override
    public HisseDto hisseKaydet(HisseDto hisseDto){
        Hisse hisse = hisseMapper.toEntity(hisseDto);
        User user = userRepository.findById(hisseDto.getUserId())
                .orElseThrow(() -> new RuntimeException("Kullanıcı Bulunamadı"));
        hisse.setUser(user);

        // Eğer DTO'dan güncel fiyat gelmiyorsa, alış fiyatını başlangıç fiyatı yapalım ki analiz 0 çıkmasın
        if(hisse.getGuncelFiyat() == 0) {
            hisse.setGuncelFiyat(hisse.getAlisFiyati());
        }

        return hisseMapper.toDto(hisseRepository.save(hisse));
    }

    @Override
    public String hisseSat(Long id){
        Hisse hisse = hisseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bu ID'ye Sahip Bir Hisse Mevcut Değil!"));

        hisseRepository.delete(hisse);
        return "Hisse Satıldı! Satılan Hisse: " + hisse.getAd();
    }

    @Override
    public String fiyatGuncelle(Long id, double yeniFiyat) {
        Hisse hisse = hisseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hisse Bulunamadı!"));

        hisse.setGuncelFiyat(yeniFiyat);
        hisseRepository.save(hisse);
        return "Fiyat Başarıyla Güncellendi! Yeni Fiyat: " + yeniFiyat;
    }

    @Override
    public HisseAnalizDto hisseAnalizEt(Long id){
        Hisse hisse = hisseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hisse Bulunamadı!"));

        double maliyet = hisse.getAlisFiyati() * hisse.getAdet();
        double anlikDeger = hisse.getGuncelFiyat() * hisse.getAdet();
        double karZararTL = anlikDeger - maliyet;
        double karZararYuzde = (maliyet > 0) ? (karZararTL / maliyet) * 100 : 0;

        return new HisseAnalizDto(hisse.getSembol(), maliyet, anlikDeger, karZararTL, karZararYuzde);
    }

    @Override
    public PortfoyOzetiDto tumPortfoyuAnalizEt(){
        List<Hisse> hisseler = hisseRepository.findAll();
        if (hisseler.isEmpty()) return new PortfoyOzetiDto(0, 0, 0, 0);

        double toplamMaliyet = 0;
        double toplamDeger = 0;

        for (Hisse h : hisseler){
            toplamMaliyet += (h.getAdet() * h.getAlisFiyati());
            toplamDeger += (h.getAdet() * h.getGuncelFiyat());
        }

        double genelKarZarar = toplamDeger - toplamMaliyet;
        double genelKarZararYuzde = (toplamMaliyet > 0) ? (genelKarZarar / toplamMaliyet) * 100 : 0;

        return new PortfoyOzetiDto(toplamMaliyet, toplamDeger, genelKarZarar, genelKarZararYuzde);
    }
}