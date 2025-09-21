package com.dem;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import io.github.bonigarcia.wdm.WebDriverManager;

public class PracticeFormTest {

    public static void main(String[] args) {
        // Automatically download and setup chromedriver
        WebDriverManager.chromedriver().setup();

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open the Selenium Practice Form URL
        driver.get("https://www.techlistic.com/p/selenium-practice-form.html");

        // Maximize or set size
        driver.manage().window().setSize(new Dimension(1552, 840));

        // Fill out the form fields
        driver.findElement(By.name("firstname")).sendKeys("Rifa");
        driver.findElement(By.name("lastname")).sendKeys("Shaikh");
        driver.findElement(By.id("sex-1")).click();               // Male
        driver.findElement(By.id("exp-4")).click();               // 5 years experience
        driver.findElement(By.id("datepicker")).sendKeys("21-09-2025");
        driver.findElement(By.id("profession-1")).click();        // Automation Tester
        driver.findElement(By.id("tool-2")).click();              // Selenium Webdriver

        // Select continent: Europe
        WebElement continentDropdown = driver.findElement(By.id("continents"));
        continentDropdown.findElement(By.xpath("//option[. = 'Asia']")).click();

        // Select command: Browser Commands
        WebElement commandDropdown = driver.findElement(By.id("selenium_commands"));
        commandDropdown.findElement(By.xpath("//option[. = 'Browser Commands']")).click();

        // Scroll down to submit button using JavaScript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 1000);");

        // Wait a bit to see the scroll (optional)
        try { Thread.sleep(1000); } catch (InterruptedException e) { }

        // Click submit (although this page doesn't actually submit anywhere)
        driver.findElement(By.id("submit")).click();

        // Optional: wait before closing to see result
        try { Thread.sleep(8000); } catch (InterruptedException e) { }

        // Close the browser
        driver.quit();
    }
}
