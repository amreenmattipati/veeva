package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver .get("https://the-internet.herokuapp.com/hovers");
        Actions a = new Actions(driver);
        a.moveToElement(driver.findElement(By.className("figure"))).build().perform();
        driver.get("https://demoqa.com/buttons");
        a.doubleClick(driver.findElement(By.id("doubleClickBtn"))). build().perform();
        driver.get("https://demoqa.com/buttons");
        a.contextClick(driver.findElement(By.id("rightClickBtn"))).build().perform();

    }
}
