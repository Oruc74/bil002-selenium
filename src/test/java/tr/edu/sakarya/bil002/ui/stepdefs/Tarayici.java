package tr.edu.sakarya.bil002.ui.stepdefs;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.Map;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

// Her senaryoda tek sürücü kullanılır ve senaryo sonunda oturum kapatılır.
final class Tarayici {
    private static ChromeDriver driver;

    private Tarayici() {
    }

    static void ac() {
        // Kurulu Chrome sürümüne uygun sürücüyü indirir ve Selenium'a tanıtır.
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,900");
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new");
        }
        // Demo şifresiyle girişte Chrome'un şifre uyarısını engeller.
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
        ));
        driver = new ChromeDriver(options);
    }

    static ChromeDriver al() {
        return driver;
    }

    static void kapat() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }
}
