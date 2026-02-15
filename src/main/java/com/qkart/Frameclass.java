package com.qkart;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.*;
import io.github.bonigarcia.wdm.WebDriverManager;

class Frameclass {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://web-locators-static-site-qa.vercel.app/Windows");
        String windowHandle = driver.getWindowHandle();

        WebElement window = driver.findElement(By.xpath("//p[text()=\"Launch New Window\"]"));
        window.click();
        Set<String> windows = driver.getWindowHandles();
        for (String strWindow : windows) {
            driver.switchTo().window(strWindow);
            String qKartURL = driver.getCurrentUrl();
            if (qKartURL.equals("https://crio-qkart-frontend-qa.vercel.app/")) {
                driver.close();
            }

        }

    }
}
