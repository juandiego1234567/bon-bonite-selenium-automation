package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DatosPersonalesPage extends BasePage{

    private final By botonActualizarContrasena = By.xpath("//button[normalize-space(.)='Actualizar Contraseña']");
    private final By campoContrasenaActual = By.xpath("//input[@id='current_password']");
    private final By campoNuevaContrasena = By.xpath("//input[@id='new_password']");
    private final By campoConfirmarNuevaContrasena = By.xpath("//input[@id='confirm_password']");
    private final By botonGuardar = By.xpath("(//button[normalize-space(.)='Guardar'])[3]");

    public DatosPersonalesPage(WebDriver driver) {
        super(driver);
    }

    public void cambiarContrasena(String contrasenaActual, String contrasenaNueva){
        hacerClic(botonActualizarContrasena);
        escribirTexto(campoContrasenaActual, contrasenaActual);
        escribirTexto(campoNuevaContrasena, contrasenaNueva);
        escribirTexto(campoConfirmarNuevaContrasena, contrasenaNueva);
        hacerClic(botonGuardar);
    }

}
