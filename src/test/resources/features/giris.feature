Feature: SauceDemo kullanıcı girişi

  Scenario: Standart kullanıcı ürünleri görüntüler
    Given Kullanıcı giriş sayfasını açar
    When Standart kullanıcı giriş yapar
    Then Kullanıcı ürünler sayfasında "Products" başlığını görür
