package tr.edu.sakarya.bil002.ui.pages;

import java.math.BigDecimal;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Sipariş formunu, ödeme özetini ve sipariş onayını yönetir.
public class CheckoutPage {
    private static final By AD = By.id("first-name");
    private static final By SOYAD = By.id("last-name");
    private static final By POSTA_KODU = By.id("postal-code");
    private static final By DEVAM = By.id("continue");
    private static final By HATA = By.cssSelector("[data-test='error']");
    private static final By URUN_TOPLAMI = By.cssSelector("[data-test='subtotal-label']");
    private static final By VERGI = By.cssSelector("[data-test='tax-label']");
    private static final By GENEL_TOPLAM = By.cssSelector("[data-test='total-label']");
    private static final By BITIR = By.id("finish");
    private static final By ONAY = By.cssSelector("[data-test='complete-header']");

    private final WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void bilgileriGirVeDevamEt(String ad, String soyad, String postaKodu) {
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(AD)).sendKeys(ad);
        wait.until(ExpectedConditions.visibilityOfElementLocated(SOYAD)).sendKeys(soyad);
        if (!postaKodu.isEmpty()) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(POSTA_KODU)).sendKeys(postaKodu);
        }
        wait.until(ExpectedConditions.elementToBeClickable(DEVAM)).click();
    }

    public String hataMesaji() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HATA)).getText();
    }

    public void ozetinAcilmasiniBekle() {
        wait.until(ExpectedConditions.urlContains("/checkout-step-two.html"));
    }

    public BigDecimal urunToplami() {
        return tutariOku(URUN_TOPLAMI);
    }

    public BigDecimal vergi() {
        return tutariOku(VERGI);
    }

    public BigDecimal genelToplam() {
        return tutariOku(GENEL_TOPLAM);
    }

    private BigDecimal tutariOku(By alan) {
        String metin = wait.until(ExpectedConditions.visibilityOfElementLocated(alan)).getText();
        // Özet satırında dolar işaretinden sonraki bölüm tutardır.
        return new BigDecimal(metin.substring(metin.indexOf('$') + 1).trim());
    }

    public void siparisiTamamla() {
        wait.until(ExpectedConditions.elementToBeClickable(BITIR)).click();
    }

    public String onayMesaji() {
        wait.until(ExpectedConditions.urlContains("/checkout-complete.html"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ONAY)).getText();
    }
}
