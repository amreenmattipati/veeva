package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Locators {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://rahulshettyacademy.com/locatorspractise/");
        driver.findElement(By.linkText("Sign Up")).click();
        for(String tab : driver.getWindowHandles()){
            driver.switchTo().window(tab);
        }
        driver.findElement(By.id("name")).sendKeys("Amreen");
        driver.findElement(By.id("email")).sendKeys("amreenmattipati836@gmail.com");
        driver.findElement(By.cssSelector("input[type='checkbox']")).click();
        driver.findElement(By.tagName("button")).click();
        if(driver.findElement(By.id("my-error-id")).isDisplayed()) {
            driver.findElement(By.linkText("Log in")).click();
        }
        else{
            System.out.println("new user need to register");
        }
        Thread.sleep(10000);

    }
    }

