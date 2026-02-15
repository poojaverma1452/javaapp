package com.qkart;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Selenium automation for handling different types of alerts
 */
public class App {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting Alert Handling Automation");

        WebDriver driver = null;

        try {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            driver.get("https://web-locators-static-site-qa.vercel.app/Alerts");

            WebElement element;

            // Handle simple alert
            element = driver.findElement(By.xpath("//p[text()='Show Alert']"));
            element.click();
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            // Handle confirmation alert
            element = driver.findElement(By.xpath("//p[text()=\"Show Agreement\"]"));
            element.click();
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().dismiss();

            // Handle prompt alert with input
            element = driver.findElement(By.xpath("//p[text()='Add Remarks']"));
            element.click();
            wait.until(ExpectedConditions.alertIsPresent());
            Thread.sleep(500); // Small delay to ensure alert is ready for input
            String alertText = driver.switchTo().alert().getText();
            System.out.println("Prompt alert text: " + alertText);
            driver.switchTo().alert().sendKeys("Hi, I am here");
            Thread.sleep(3000); // Pause for 3 seconds so user can view the entered text
            driver.switchTo().alert().accept();

            // Handle sweet alert (HTML modal, not JavaScript alert)
            element = driver.findElement(By.xpath("//p[text()=\"Proceed to Agreement\"]"));
            element.click();
            // Sweet alert is HTML-based, so we click the button instead of accepting alert
            element = driver.findElement(By.xpath("(//button[@type=\"button\"])[2]"));
            element.click();

            System.out.println("All alerts handled successfully!");

        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always close the browser
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
