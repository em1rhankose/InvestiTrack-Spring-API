\# 📈 InvestiTrack-Spring-API



Bu proje, kullanıcıların hisse senedi portföylerini yönetebilecekleri, kâr/zarar analizleri yapabilecekleri ve ilişkisel veritabanı mimarisiyle güçlendirilmiş bir \*\*Spring Boot REST API\*\* uygulamasıdır.



\## 🚀 Özellikler

\- \*\*İlişkisel Veri Modeli:\*\* Kullanıcılar ve hisseler arasında `@ManyToOne` ilişkisi.

\- \*\*Portföy Analizi:\*\* Tüm portföyün maliyet, anlık değer ve kâr/zarar yüzdesi hesaplamaları.

\- \*\*Global Exception Handling:\*\* Tüm hata durumları için standartlaştırılmış JSON yanıtları.

\- \*\*DTO \& Mapping:\*\* MapStruct ile katmanlı mimari (Entity -> DTO) dönüşümleri.

\- \*\*Validation:\*\* Giriş verileri için sıkı `@Valid` kontrolleri.



\## 🛠️ Kullanılan Teknolojiler

\- \*\*Java 21\*\*

\- \*\*Spring Boot 3.x\*\* (Data JPA, Web, Validation)

\- \*\*H2 Database\*\* (In-memory database for development)

\- \*\*MapStruct\*\* (Mapping framework)

\- \*\*Lombok\*\*

\- \*\*JUnit 5 \& Mockito\*\* (Unit testing)

\- \*\*Swagger UI (OpenAPI 3)\*\*



\## 🧪 Test Stratejisi

Proje, servis katmanında yüksek test kapsama oranına (Test Coverage) sahiptir. \*\*Mockito\*\* kullanılarak veritabanından izole edilmiş birim testleri (Unit Tests) yazılmıştır:

\- Başarılı kayıt senaryoları.

\- Hata senaryoları (Entity Not Found vb.) ve hata mesajı doğrulamaları.



\## 🏁 Nasıl Çalıştırılır?

1\. Projeyi klonlayın.

2\. Maven bağımlılıklarını yükleyin: `mvn clean install`

3\. Uygulamayı başlatın: `mvn spring-boot:run`

4\. Swagger UI üzerinden test edin: `http://localhost:8080/swagger-ui.xml`

