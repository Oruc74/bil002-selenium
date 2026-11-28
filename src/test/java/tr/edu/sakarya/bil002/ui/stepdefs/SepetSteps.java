package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.ProductsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

// Sepeti hazırlayan ortak adımları ve sepet kontrollerini tanımlar.
public class SepetSteps {
    private CartPage cartPage;

    @When("Kullanıcı Sauce Labs Backpack ürününü sepete ekler")
    public void cantayiSepeteEkler() {
        new ProductsPage(Tarayici.al()).cantayiSepeteEkle();
    }

    @When("Kullanıcı sepetini açar")
    public void sepetiniAcar() {
        new ProductsPage(Tarayici.al()).sepetiAc();
        cartPage = new CartPage(Tarayici.al());
        cartPage.acilmasiniBekle();
    }

    @Then("Sepet rozeti {int} gösterir ve {string} sepette görünür")
    public void sepetRozetiVeUrunGorunur(int sayi, String urunAdi) {
        assertEquals(String.valueOf(sayi), cartPage.rozetSayisi());
        assertEquals(urunAdi, cartPage.urunAdi());
    }

    @When("Kullanıcı Sauce Labs Backpack ürününü sepetten çıkarır")
    public void cantayiSepettenCikarir() {
        cartPage.cantayiCikar();
    }

    @Then("Sepette ürün kalmaz ve sepet rozeti görünmez")
    public void sepetBosalir() {
        assertFalse(cartPage.urunVarMi(), "Sepette ürün kaldı");
        assertFalse(cartPage.rozetVarMi(), "Sepet rozeti hâlâ var");
    }
}
