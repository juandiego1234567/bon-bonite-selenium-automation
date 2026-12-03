package pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage{

    private final By campoCedula = By.xpath("//input[@id='reg_username']");
    private final By campoNombres = By.xpath("//input[@id='first_name']");
    private final By campoApellidos = By.xpath("//input[@id='last_name']");
    private final By campoCorreo = By.xpath("//input[@id='reg_email']");
    private final By campoContrasena = By.xpath("//input[@id='reg_password']");
    private final By campoConfirmarContrasena = By.xpath("//input[@id='reg_password2']");
    private final By botonRegistrar = By.xpath("//button[@name='register']");
    private final By checkboxAceptarTerminos = By.xpath("//input[@id='privacy_policy_reg']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registrarUsuario(String cedula, String nombres, String apellidos, String correo, String contrasena) {
        escribirTexto(campoCedula, cedula);
        escribirTexto(campoNombres, nombres);
        escribirTexto(campoApellidos, apellidos);
        escribirTexto(campoCorreo, correo);
        escribirTexto(campoContrasena, contrasena);
        escribirTexto(campoConfirmarContrasena, contrasena);
        marcarCheckbox(checkboxAceptarTerminos);
        hacerClic(botonRegistrar);
    }

}
