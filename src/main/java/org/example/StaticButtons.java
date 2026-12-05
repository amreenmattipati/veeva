package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StaticButtons {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement StaticDropDown = driver.findElement(By.id("dropdown-class-example"));
        Select dropdown = new Select(StaticDropDown);
        dropdown.selectByIndex(3);
        System.out.println(dropdown.getFirstSelectedOption().getText());
        dropdown.selectByVisibleText("Option2");
        System.out.println(dropdown.getFirstSelectedOption().getText());
        dropdown.selectByValue("option3");
        System.out.println(dropdown.getFirstSelectedOption().getText());


    }
}
