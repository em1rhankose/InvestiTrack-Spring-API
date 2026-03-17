# 📈 InvestiTrack-Spring-API

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

Bu proje, kullanıcıların hisse senedi portföylerini yönetebilecekleri, kâr/zarar analizleri yapabilecekleri ve ilişkisel veritabanı mimarisiyle güçlendirilmiş bir **Spring Boot REST API** uygulamasıdır.

## 🚀 Öne Çıkan Özellikler
- **Gelişmiş Veri Modeli:** Kullanıcılar ve hisseler arasında `@ManyToOne` ilişkisi ile gerçekçi veri yönetimi.
- **Finansal Analiz Motoru:** Portföy maliyeti, anlık piyasa değeri ve dinamik kâr/zarar hesaplamaları.
- **Global Hata Yönetimi:** Tüm `RuntimeException` ve `Validation` hataları için standartlaştırılmış JSON yanıtları.
- **Modern Mimari:** MapStruct ile DTO dönüşümleri ve Lombok ile temiz kod (Boilerplate-free).
- **Veri Doğrulama:** Hibernate Validator ile giriş seviyesinde veri güvenliği.

## 🛠️ Teknoloji Yığını
- **Backend:** Java 21, Spring Boot 3.3.4
- **Persistence:** Spring Data JPA, H2 Database (In-Memory)
- **Mapping & Tooling:** MapStruct, Lombok
- **Documentation:** Swagger UI / OpenAPI 3.0
- **Testing:** JUnit 5, Mockito

## 🧪 Test Disiplini
Proje, **Mockito** kullanılarak veritabanından izole edilmiş birim testleri (Unit Tests) ile korunmaktadır. 
- ✅ Başarılı kayıt ve veri tutarlılığı testleri.
- ✅ `EntityNotFound` gibi negatif senaryoların ve hata mesajlarının doğrulanması.

## 🏁 Kurulum ve Çalıştırma
1. Projeyi klonlayın: `git clone https://github.com/em1rhankose/InvestiTrack-Spring-API.git`
2. Bağımlılıkları yükleyin: `mvn clean install`
3. Uygulamayı çalıştırın: `mvn spring-boot:run`
4. API Dökümantasyonuna erişin: `http://localhost:8080/swagger-ui/index.html`

---
*Bu proje bir eğitim çalışması olup, finansal tavsiye niteliği taşımamaktadır.*
