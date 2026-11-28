Feature: Siparişin tamamlanması

  Scenario: Kullanıcı siparişini tamamlar
    Given Standart kullanıcı giriş yapmış
    When Kullanıcı Sauce Labs Backpack ürününü sepete ekler
    And Kullanıcı sepetini açar
    And Kullanıcı sipariş bilgilerini doldurup devam eder
    Then Sipariş özetindeki toplam, ürün toplamı ile verginin toplamıdır
    When Kullanıcı siparişi tamamlar
    Then Kullanıcı "Thank you for your order!" onayını görür

  Scenario: Posta kodu olmadan siparişe devam edilemez
    Given Standart kullanıcı giriş yapmış
    When Kullanıcı Sauce Labs Backpack ürününü sepete ekler
    And Kullanıcı sepetini açar
    And Kullanıcı sipariş bilgilerinde posta kodunu boş bırakıp devam eder
    Then Sipariş bilgileri hatası "Postal Code is required" metnini içerir
