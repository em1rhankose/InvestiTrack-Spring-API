package com.portfolio.controller;

import com.portfolio.dto.FiyatGuncelleDto;
import com.portfolio.dto.HisseAnalizDto;
import com.portfolio.dto.HisseDto;
import com.portfolio.dto.PortfoyOzetiDto;
import com.portfolio.model.Hisse;
import com.portfolio.service.HisseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/api/hisse")
public class HisseController {

    private final HisseService hisseService;

    @GetMapping("/hepsini-getir")
    public ResponseEntity<List<HisseDto>> butunHisseleriGetir(){
        return ResponseEntity.ok(hisseService.butunHisseleriGetir());
    }

    @GetMapping("/hisse-getir/{id}")
    public ResponseEntity<HisseDto> hisseGetir(@PathVariable Long id){
        return hisseService.hisseGetir(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/hisse-kaydet")
    public ResponseEntity<HisseDto> hisseKaydet(@Valid @RequestBody HisseDto hisseDto){
        return ResponseEntity.status(201).body(hisseService.hisseKaydet(hisseDto));
    }

    @DeleteMapping("/hisse-sat/{id}")
    public ResponseEntity<String> hisseSat(@PathVariable Long id){
        return ResponseEntity.ok(hisseService.hisseSat(id));
    }

    @PutMapping("/fiyat-guncelle")
    public ResponseEntity<String> fiyatGuncelle(@RequestBody FiyatGuncelleDto dto){
        return ResponseEntity.ok(hisseService.fiyatGuncelle(dto.getId(), dto.getYeniFiyat()));
    }

    @GetMapping("/analiz/{id}")
    public ResponseEntity<HisseAnalizDto> getHisseAnaliz(@PathVariable Long id){
        return ResponseEntity.ok(hisseService.hisseAnalizEt(id));
    }

    @GetMapping("/portfoy-analiz")
    public ResponseEntity<PortfoyOzetiDto> tumPortfoyuAnalizEt(){
        return ResponseEntity.ok(hisseService.tumPortfoyuAnalizEt());
    }
}