import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators & Action methods go here inside the class
    By username_login = By.xpath("//input[@name = 'username']");
    By password = By.xpath("//input[@name='password']");
    By login = By.xpath("//button[@type='submit']");

    //Action Methods
    public void username(String username){
        driver.findElement(username_login).sendKeys("Admin");
    }
    public void pwd(String pwd ){
        driver.findElement(password).sendKeys("admin123");
    }
    public void setlogin(){
        driver.findElement(login).click();
    }
}

