package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;

// Cucumber, senaryo başarısız olsa bile After kancasını çağırır.
public class Hooks {
    @Before
    public void tarayiciyiAc() {
        Tarayici.ac();
    }

    @After
    public void tarayiciyiKapat(Scenario scenario) throws IOException {
        try {
            if (scenario.isFailed() && Tarayici.al() != null) {
                byte[] ekranGoruntusu = Tarayici.al().getScreenshotAs(OutputType.BYTES);
                String guvenliAd = scenario.getName().replaceAll("[^\\p{L}0-9_-]+", "-");
                String dosyaAdi = guvenliAd + "-" + scenario.getLine() + ".png";
                scenario.attach(ekranGoruntusu, "image/png", dosyaAdi);

                Path klasor = Path.of("target", "screenshots");
                Files.createDirectories(klasor);
                Files.write(klasor.resolve(dosyaAdi), ekranGoruntusu);
            }
        } finally {
            Tarayici.kapat();
        }
    }
}
