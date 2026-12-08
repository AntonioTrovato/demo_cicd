package com.example.tutorato.selenium;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** System test (black box) dei test frame del Category Partition, via browser. */
class NuovoEventoSeleniumTest {

    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions opts = new ChromeOptions();
        opts.addArguments("--headless=new", "--window-size=900,700");
        driver = new ChromeDriver(opts);            // Selenium Manager trova/scarica il driver
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void tc_1b_nomeTroppoLungo() throws Exception {
        NuovoEventoPage page = new NuovoEventoPage(driver).apri();
        page.compila("a".repeat(31), traUnaSettimana(), "Evento interessantissimo!")
            .conferma();
        assertTrue(page.messaggioErrore().contains("nome"));          // ORACOLO
        foto("selenium_tc_1b.png");
    }

    @Test
    void tc_4_tuttoValido() throws Exception {
        NuovoEventoPage page = new NuovoEventoPage(driver).apri();
        page.compila("Evento importante", traUnaSettimana(), "Vi attendiamo in moltissimi")
            .conferma();
        assertEquals("Evento creato!", page.messaggioSuccesso());     // ORACOLO
        foto("selenium_tc_4.png");
    }

    // data relativa a "adesso": il test non "scade" come quello del 2021
    private static String traUnaSettimana() {
        return LocalDateTime.now().plusDays(7).withHour(18).withMinute(0).format(F);
    }

    private void foto(String nome) throws Exception {
        Path src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
        Path dst = Path.of("target", nome);
        Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
    }
}
