# BIL 002 Kısım 2 — SauceDemo web arayüzü testleri

Selenium ve Cucumber testleri için [SauceDemo](https://www.saucedemo.com/) seçildi. Otomasyon için hazırlanmış kararlı bir demo sitesidir. Demo kullanıcıları giriş sayfasında yazılıdır. Sitede giriş, sepet, sıralama ve ödeme akışları bulunur.

## Test edilen 8 senaryo

1. Standart kullanıcı giriş yapar ve ürünleri görür.
2. Kilitli kullanıcının girişi reddedilir.
3. Yanlış şifreyle giriş reddedilir.
4. Kullanıcı adı boş bırakılınca giriş reddedilir.
5. Ürün sepete eklenir ve sepetten çıkarılır.
6. Ürünler ucuzdan pahalıya sıralanır.
7. Siparişte ürün toplamı ve vergi kontrol edilir, ardından sipariş tamamlanır.
8. Posta kodu boş bırakılınca siparişe devam edilemez.

## Çalıştırma ve rapor
Gereksinimler: Java 17, Maven ve Google Chrome. Chrome sürücüsünü WebDriverManager kendisi indirir.

- `mvn test` komutuyla Chrome açılır.
- `mvn test -Dheadless=true` komutuyla Chrome görünmeden çalışır.
- Cucumber raporu `target/cucumber-report.html` dosyasına yazılır.
- Başarısız senaryoların ekran görüntüleri `target/screenshots/` klasörüne kaydedilir ve rapora eklenir.
- Örnek bir rapor [docs/cucumber-report.html](docs/cucumber-report.html) dosyasında (indirip tarayıcıda açın).

![Cucumber raporu](docs/img/cucumber-rapor.png)

## Klasör yapısı

- `pages` sayfa sınıflarını içerir.
- `stepdefs` senaryo adımlarını ve tarayıcı kancalarını içerir.
- `runner` Cucumber test çalıştırıcısını içerir.
- `src/test/resources/features` Gherkin senaryolarını içerir.

Windows Akıllı Uygulama Denetimi Selenium Manager’ı engellediği için WebDriverManager kullanıldı.
