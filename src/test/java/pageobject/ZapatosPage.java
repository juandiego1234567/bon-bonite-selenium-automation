package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ZapatosPage extends BasePage{

    public ZapatosPage(WebDriver driver) {
        super(driver);
    }

    public void seleccionarZapatoPorPosicion(int posicion){
        By zapatoSeleccionado = By.cssSelector("div.group:nth-child(" + posicion + ") a[href*='/producto/']");
        hacerScrollHastaElemento(zapatoSeleccionado);
        hacerClic(zapatoSeleccionado);
    }
}
