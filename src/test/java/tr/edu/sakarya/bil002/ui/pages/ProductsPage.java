package tr.edu.sakarya.bil002.ui.pages;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

// Ürünler sayfasında çanta ekleme ve fiyat sıralama işlemlerini yapar.
public class ProductsPage {
    private static final By BASLIK = By.cssSelector("[data-test='title']");
    private static final By CANTAYI_EKLE = By.id("add-to-cart-sauce-labs-backpack");
    private static final By SEPET_BAGLANTISI = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By SIRALAMA = By.cssSelector("[data-test='product-sort-container']");
    private static final By SECILI_SIRALAMA = By.cssSelector("[data-test='active-option']");
    private static final By FIYATLAR = By.cssSelector("[data-test='inventory-item-price']");
    private final WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String basligiOku() {
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(BASLIK)).getText();
    }

    public void cantayiSepeteEkle() {
        wait.until(ExpectedConditions.elementToBeClickable(CANTAYI_EKLE)).click();
        // Ürün eklenince Ekle düğmesi yerini Çıkar düğmesine bırakır.
        wait.until(ExpectedConditions.invisibilityOfElementLocated(CANTAYI_EKLE));
    }

    public void sepetiAc() {
        wait.until(ExpectedConditions.elementToBeClickable(SEPET_BAGLANTISI)).click();
    }

    public void ucuzdanPahaliyaSirala() {
        WebElement siralama = wait.until(ExpectedConditions.presenceOfElementLocated(SIRALAMA));
        new Select(siralama).selectByValue("lohi");
        // Sıralama etiketi ürün listesiyle birlikte güncellenir.
        wait.until(ExpectedConditions.textToBe(SECILI_SIRALAMA, "Price (low to high)"));
    }

    public List<BigDecimal> fiyatlariOku() {
        List<WebElement> fiyatAlanlari = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(FIYATLAR));
        List<BigDecimal> fiyatlar = new ArrayList<>();
        for (WebElement alan : fiyatAlanlari) {
            // Dolar işaretini çıkarıp fiyatı sayı olarak okuruz.
            fiyatlar.add(new BigDecimal(alan.getText().replace("$", "").trim()));
        }
        return fiyatlar;
    }
}
