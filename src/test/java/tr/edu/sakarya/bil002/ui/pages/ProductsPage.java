package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Başlık, ürünler sayfası açılıp görünür hale geldiğinde okunur.
public class ProductsPage {
    private static final By BASLIK = By.cssSelector("[data-test='title']");
    private final WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String basligiOku() {
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(BASLIK)).getText();
    }
}
