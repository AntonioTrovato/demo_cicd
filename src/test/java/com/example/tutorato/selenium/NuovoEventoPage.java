package com.example.tutorato.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;

/** Page Object: il test parla di "compila" e "conferma", non di locator. */
public class NuovoEventoPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public NuovoEventoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public NuovoEventoPage apri() {
        driver.get(Path.of("src/test/resources/nuovo-evento.html").toUri().toString());
        return this;
    }

    public NuovoEventoPage compila(String nome, String dataOra, String descrizione) {
        driver.findElement(By.id("nome")).sendKeys(nome);
        driver.findElement(By.id("dataOra")).sendKeys(dataOra);
        driver.findElement(By.id("descrizione")).sendKeys(descrizione);
        return this;
    }

    public void conferma() {
        driver.findElement(By.cssSelector("[data-testid=conferma]")).click();
    }

    public String messaggioErrore() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid=errore]"))).getText();
    }

    public String messaggioSuccesso() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-testid=successo]"))).getText();
    }
}
