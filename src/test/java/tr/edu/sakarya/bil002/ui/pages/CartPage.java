package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Sepetteki ürünü ve rozeti okur, çıkarma ve ödeme işlemlerini başlatır.
public class CartPage {
    private static final By SEPET_LISTESI = By.cssSelector("[data-test='cart-list']");
    private static final By ROZET = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By URUN_ADI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By CANTAYI_CIKAR = By.id("remove-sauce-labs-backpack");
    private static final By ODEME = By.id("checkout");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void acilmasiniBekle() {
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEPET_LISTESI));
    }

    public String rozetSayisi() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ROZET)).getText();
    }

    public String urunAdi() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(URUN_ADI)).getText();
    }

    public void cantayiCikar() {
        wait.until(ExpectedConditions.elementToBeClickable(CANTAYI_CIKAR)).click();
        // Çıkarma sonrası ürün adının ve rozetin kaybolmasını bekleriz.
        wait.until(ExpectedConditions.numberOfElementsToBe(URUN_ADI, 0));
        wait.until(ExpectedConditions.numberOfElementsToBe(ROZET, 0));
    }

    public boolean urunVarMi() {
        return !driver.findElements(URUN_ADI).isEmpty();
    }

    public boolean rozetVarMi() {
        return !driver.findElements(ROZET).isEmpty();
    }

    public void odemeyeGec() {
        wait.until(ExpectedConditions.elementToBeClickable(ODEME)).click();
    }
}
