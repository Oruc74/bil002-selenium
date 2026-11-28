Feature: SauceDemo kullanıcı girişi

  Scenario: Standart kullanıcı ürünleri görüntüler
    Given Kullanıcı giriş sayfasını açar
    When Standart kullanıcı giriş yapar
    Then Kullanıcı ürünler sayfasında "Products" başlığını görür

  Scenario Outline: Geçersiz bilgilerle giriş reddedilir
    Given Kullanıcı giriş sayfasını açar
    When Kullanıcı "<kullanıcı>" ve "<şifre>" ile giriş yapmayı dener
    Then Giriş hatası "<hata>" metnini içerir

    Examples:
      | kullanıcı       | şifre        | hata                 |
      | locked_out_user | secret_sauce | locked out           |
      | standard_user   | yanlis_sifre | do not match         |
      |                 | secret_sauce | Username is required |
