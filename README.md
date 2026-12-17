# BIL 002 Dönem Projesi - Kısım 2: Selenium + Cucumber Web Otomasyonu

Bu repo, Sakarya Uygulamalı Bilimler Üniversitesi **BIL 002 Yazılım Doğrulama ve Sınama** dersi dönem projesinin **Kısım 2** web arayüzü test otomasyonu çalışmasıdır.

## Seçilen Web Uygulaması
- **URL:** https://www.saucedemo.com
- **Seçim Gerekçesi:** Otomasyon testleri için tasarlanmış, CAPTCHA/2FA içermeyen, kararlı demo hesapları ve uçtan uca e-ticaret akışları (giriş, ürün listesi, sepet yönetimi) sunan açık bir deneme uygulamasıdır.

## Test Edilen Akışlar (Toplam 8 Senaryo)
| Feature Dosyası | Senaryo Sayısı | Kapsam |
|---|---|---|
| src/test/resources/features/login.feature | 4 | Geçerli giriş (pozitif) + Scenario Outline ile kilitli kullanıcı, hatalı şifre ve boş kullanıcı adı (negatif) |
| src/test/resources/features/cart.feature | 4 | Scenario Outline ile 3 farklı ürünün sepete eklenip sepet sayfasında doğrulanması + sepetten ürün kaldırma |

## Proje Yapısı (Page Object Model)
- pages/LoginPage.java: Giriş formu, hata mesajı ve Products başlık doğrulaması
- pages/InventoryPage.java: Ürün ekleme butonları, sepet rozeti ve sepet bağlantısı
- pages/CartPage.java: Sepet sayfası başlığı, eklenen ürün kontrolü ve ürün kaldırma
- steps/LoginSteps.java, steps/CartSteps.java: Gherkin adım tanımları (çıplak locator içermez)
- hooks/Hooks.java: Tarayıcı başlatma (-Dheadless=true destekli) ve hata anında ekran görüntüsü alma
- runner/CucumberRunnerTest.java: JUnit 5 + Cucumber koşucusu ve HTML rapor üretici

## Gereksinimler
- Java 17 (JDK)
- Maven 3.8+
- Google Chrome (Selenium Manager sürücüyü otomatik yönetir)

## Nasıl Çalıştırılır

Normal tarayıcı penceresiyle çalıştırmak için:
```bash
mvn test
```

Headless (arka planda, CI uyumlu) modda çalıştırmak için:
```bash
mvn test -Dheadless=true
```

Çalıştırma sonrasında Cucumber HTML raporu target/cucumber-report.html konumunda oluşur.
