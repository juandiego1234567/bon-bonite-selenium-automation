package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ZapatosPage extends BasePage{

    public ZapatosPage(WebDriver driver) {
        super(driver);
    }

    public void seleccionarZapato(String identificador) {
        By zapatoSeleccionado = By.cssSelector("a[href$='/producto/" + identificador + "/']");
        hacerScrollHastaElemento(zapatoSeleccionado);
        hacerClic(zapatoSeleccionado);
    }
}
