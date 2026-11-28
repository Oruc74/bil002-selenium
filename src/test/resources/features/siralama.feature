Feature: Ürünlerin fiyata göre sıralanması

  Scenario: Ürünler ucuzdan pahalıya sıralanır
    Given Standart kullanıcı giriş yapmış
    When Kullanıcı ürünleri fiyata göre ucuzdan pahalıya sıralar
    Then Ekrandaki 6 fiyat artan sıradadır
