package com.hotel.web;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.AfterAll;
class LoginAcmeBankIT {

    private static final By CAMPO_USUARIO = By.id("username");
    private static final By CAMPO_CLAVE = By.id("password");
    private static final By BOTON_LOGIN = By.id("loginBtn");
    private static final By TEXTO_MENSAJE = By.id("mensaje");

    private static WebDriver driver;
    private static String urlPagina;

    @BeforeAll
    static void configurarDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        urlPagina = Paths.get("src/test/resources/login_acmebank.html")
                .toAbsolutePath().toUri().toString();
    }

    @BeforeEach
    void abrirPagina() {
        driver.get(urlPagina);
    }

    private void iniciarSesion(String usuario, String clave) {
        driver.findElement(CAMPO_USUARIO).clear();
        driver.findElement(CAMPO_CLAVE).clear();
        if (!usuario.isEmpty()) driver.findElement(CAMPO_USUARIO).sendKeys(usuario);
        if (!clave.isEmpty()) driver.findElement(CAMPO_CLAVE).sendKeys(clave);
        driver.findElement(BOTON_LOGIN).click();
    }

    private String leerMensaje() {
        return driver.findElement(TEXTO_MENSAJE).getText();
    }

    @Test
    void configuracionCorrecta() {
        assertNotNull(driver.getTitle());
    }
    @Test
    void escenario1_loginExitoso() {
        iniciarSesion("admin", "12345");
        assertEquals("Bienvenido, admin", leerMensaje());
    }
    @Test
    void escenario2_credencialesInvalidas() {
        iniciarSesion("pedro", "clave_incorrecta");
        assertEquals("Credenciales inválidas", leerMensaje());
    }
    @Test
    void escenario3_camposVacios() {
        iniciarSesion("", "");
        assertEquals("Todos los campos son obligatorios", leerMensaje());
    }
    @AfterAll
    static void cerrarSesion() {
        if (driver != null) {
            driver.quit();
        }
    }
}