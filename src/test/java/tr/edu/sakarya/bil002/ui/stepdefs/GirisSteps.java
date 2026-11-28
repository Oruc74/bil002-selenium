package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.ProductsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Senaryo adımları sayfa işlemlerini çağırır ve beklenen sonucu doğrular.
public class GirisSteps {
    private LoginPage loginPage;

    @Given("Kullanıcı giriş sayfasını açar")
    public void kullaniciGirisSayfasiniAcar() {
        loginPage = new LoginPage(Tarayici.al());
        loginPage.ac();
    }

    @When("Standart kullanıcı giriş yapar")
    public void standartKullaniciGirisYapar() {
        loginPage.girisYap("standard_user", "secret_sauce");
    }

    @Given("Standart kullanıcı giriş yapmış")
    public void standartKullaniciGirisYapmis() {
        kullaniciGirisSayfasiniAcar();
        standartKullaniciGirisYapar();
        new ProductsPage(Tarayici.al()).basligiOku();
    }

    @When("Kullanıcı {string} ve {string} ile giriş yapmayı dener")
    public void kullaniciGirisYapmayiDener(String kullaniciAdi, String sifre) {
        loginPage.girisYap(kullaniciAdi, sifre);
    }

    @Then("Giriş hatası {string} metnini içerir")
    public void girisHatasiMetniIcerir(String beklenen) {
        String hata = loginPage.hataMesaji();
        assertTrue(hata.contains(beklenen), hata);
    }

    @Then("Kullanıcı ürünler sayfasında {string} başlığını görür")
    public void kullaniciUrunlerSayfasindaBasligiGorur(String beklenenBaslik) {
        ProductsPage productsPage = new ProductsPage(Tarayici.al());
        assertEquals(beklenenBaslik, productsPage.basligiOku());
    }
}
