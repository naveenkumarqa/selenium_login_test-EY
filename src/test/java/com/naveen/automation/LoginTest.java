package com.naveen.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--headless");
    	
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testSuccessfulLogin() {
        try {
            // Navigate to login page
            driver.get("https://practicetestautomation.com/practice-test-login/");

            // Enter username
            WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']"))
            );
            usernameField.sendKeys("student");

            // Enter password
            WebElement passwordField = driver.findElement(By.id("password"));
            passwordField.sendKeys("Password123");

            // Click login button
            WebElement loginButton = driver.findElement(By.id("submit"));
            loginButton.click();

            // Verify success message
            WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("post-title"))
            );
            String messageText = successMessage.getText();
            System.out.println("Login Success Message: " + messageText);

            Assert.assertTrue(messageText.contains("Logged In Successfully"),
                "Login not successful!");
        } catch (Exception e) {
            System.out.println("Test failed due to: " + e.getMessage());
            Assert.fail("Exception occurred: " + e.getMessage());
        }
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.out.println("Error closing driver: " + e.getMessage());
            }
        }
    }
}