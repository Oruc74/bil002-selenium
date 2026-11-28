package tr.edu.sakarya.bil002.ui.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Page Object, giriş formunun locator'larını ve etkileşimlerini bir arada tutar.
public class LoginPage {
    private static final By KULLANICI_ADI = By.id("user-name");
    private static final By SIFRE = By.id("password");
    private static final By GIRIS_DUGMESI = By.id("login-button");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void ac() {
        driver.get("https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(KULLANICI_ADI));
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(KULLANICI_ADI)).sendKeys(kullaniciAdi);
        wait.until(ExpectedConditions.visibilityOfElementLocated(SIFRE)).sendKeys(sifre);
        wait.until(ExpectedConditions.elementToBeClickable(GIRIS_DUGMESI)).click();
    }
}
