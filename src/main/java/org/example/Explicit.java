package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Explicit {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement Username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        Username.sendKeys("Amreen");
        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.sendKeys("12345");
        WebElement loginButton =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[type='submit']")
                ));

        loginButton.click();

    }
}
