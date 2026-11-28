package tr.edu.sakarya.bil002.ui.stepdefs;

import java.math.BigDecimal;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.ui.pages.CartPage;
import tr.edu.sakarya.bil002.ui.pages.CheckoutPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Sipariş bilgilerini girer ve özet, onay veya hata mesajını kontrol eder.
public class OdemeSteps {
    private CheckoutPage checkoutPage;

    @When("Kullanıcı sipariş bilgilerini doldurup devam eder")
    public void siparisBilgileriniDoldurur() {
        formuGonder("54000");
    }

    @When("Kullanıcı sipariş bilgilerinde posta kodunu boş bırakıp devam eder")
    public void postaKodunuBosBirakir() {
        formuGonder("");
    }

    private void formuGonder(String postaKodu) {
        new CartPage(Tarayici.al()).odemeyeGec();
        checkoutPage = new CheckoutPage(Tarayici.al());
        checkoutPage.bilgileriGirVeDevamEt("Deniz", "Yılmaz", postaKodu);
    }

    @Then("Sipariş özetindeki toplam, ürün toplamı ile verginin toplamıdır")
    public void siparisToplaminiKontrolEder() {
        checkoutPage.ozetinAcilmasiniBekle();
        BigDecimal beklenen = checkoutPage.urunToplami().add(checkoutPage.vergi());
        BigDecimal gercek = checkoutPage.genelToplam();
        // compareTo tutarları basamak sayısından bağımsız karşılaştırır.
        assertEquals(0, beklenen.compareTo(gercek), "Beklenen: " + beklenen + ", ekrandaki: " + gercek);
    }

    @When("Kullanıcı siparişi tamamlar")
    public void siparisiTamamlar() {
        checkoutPage.siparisiTamamla();
    }

    @Then("Kullanıcı {string} onayını görür")
    public void siparisOnayiniGorur(String beklenen) {
        assertEquals(beklenen, checkoutPage.onayMesaji());
    }

    @Then("Sipariş bilgileri hatası {string} metnini içerir")
    public void siparisHatasiMetniIcerir(String beklenen) {
        String hata = checkoutPage.hataMesaji();
        assertTrue(hata.contains(beklenen), hata);
    }
}
