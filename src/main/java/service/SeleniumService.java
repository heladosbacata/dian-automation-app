package com.grupobacata.dianautomation.service;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class SeleniumService {

    private WebDriver driver;

    private void initDriver() {
        if (this.driver == null) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--disable-popup-blocking");

            this.driver = new ChromeDriver(options);
        }
    }

    public String downloadInvoicesFromToken(String nit, String tokenUrl, String startDate, String endDate) {
        try {
            initDriver();

            System.out.println("Navegando a la página de la DIAN...");
            driver.get(tokenUrl);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Histórico"))).click();
            System.out.println("Click en 'Histórico'");

            wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Descarga de listados"))).click();
            System.out.println("Click en 'Descarga de listados'");

            WebElement startInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("fechaInicio")));
            startInput.clear();
            startInput.sendKeys(startDate);

            WebElement endInput = wait.until(ExpectedConditions.elementToBeClickable(By.id("fechaFin")));
            endInput.clear();
            endInput.sendKeys(endDate);

            WebElement downloadBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("btnDescargar")));
            downloadBtn.click();
            System.out.println("Click en 'Descargar'");

            Thread.sleep(5000);

            return "✅ Descarga completada para NIT: " + nit + " entre " + startDate + " y " + endDate;
        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error durante la descarga: " + e.getMessage();
        }
    }

    public void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
