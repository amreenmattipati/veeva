package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class window {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
        driver.findElement(By.className("blinkingText")).click();
        Set<String>Windows = driver.getWindowHandles();
        Iterator<String>it = Windows.iterator();
        String parentID = it.next();
        String childID = it.next();
        driver.switchTo().window(childID);

    }
}
