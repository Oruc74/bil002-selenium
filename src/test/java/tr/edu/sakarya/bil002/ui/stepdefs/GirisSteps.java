package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.LoginPage;
import tr.edu.sakarya.bil002.ui.pages.ProductsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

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

    @Then("Kullanıcı ürünler sayfasında {string} başlığını görür")
    public void kullaniciUrunlerSayfasindaBasligiGorur(String beklenenBaslik) {
        ProductsPage productsPage = new ProductsPage(Tarayici.al());
        assertEquals(beklenenBaslik, productsPage.basligiOku());
    }
}
