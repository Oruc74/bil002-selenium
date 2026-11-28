package tr.edu.sakarya.bil002.ui.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;

// Cucumber, senaryo başarısız olsa bile After kancasını çağırır.
public class Hooks {
    @Before
    public void tarayiciyiAc() {
        Tarayici.ac();
    }

    @After
    public void tarayiciyiKapat() {
        Tarayici.kapat();
    }
}
