Feature: Alışveriş sepeti

  Scenario: Ürün sepete eklenir ve sepetten çıkarılır
    Given Standart kullanıcı giriş yapmış
    When Kullanıcı Sauce Labs Backpack ürününü sepete ekler
    And Kullanıcı sepetini açar
    Then Sepet rozeti 1 gösterir ve "Sauce Labs Backpack" sepette görünür
    When Kullanıcı Sauce Labs Backpack ürününü sepetten çıkarır
    Then Sepette ürün kalmaz ve sepet rozeti görünmez
