package tr.edu.sakarya.bil002.ui.stepdefs;

import java.math.BigDecimal;
import java.util.List;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.ProductsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Ekrandaki fiyatların sayısını ve sırasını kontrol eder.
public class SiralamaSteps {
    private ProductsPage productsPage;

    @When("Kullanıcı ürünleri fiyata göre ucuzdan pahalıya sıralar")
    public void ucuzdanPahaliyaSiralar() {
        productsPage = new ProductsPage(Tarayici.al());
        productsPage.ucuzdanPahaliyaSirala();
    }

    @Then("Ekrandaki {int} fiyat artan sıradadır")
    public void fiyatlarArtanSiradadir(int beklenenSayi) {
        List<BigDecimal> fiyatlar = productsPage.fiyatlariOku();
        assertEquals(beklenenSayi, fiyatlar.size());
        // Her fiyat kendinden önceki fiyattan büyük veya ona eşit olmalı.
        for (int i = 1; i < fiyatlar.size(); i++) {
            assertTrue(fiyatlar.get(i - 1).compareTo(fiyatlar.get(i)) <= 0,
                    "Fiyat sırası: " + fiyatlar);
        }
    }
}
