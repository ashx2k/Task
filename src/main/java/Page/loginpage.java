package Page;

import Actions.action;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginpage {
    WebDriver driver;

    private final By usernameField = By.xpath("//input[@id='username']");
    private final By passwordField = By.xpath("//input[@id='password']");
    private final By loginButton = By.xpath("//button[@id='submit']");

    public loginpage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String id, String pass, ExtentTest test) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));

        action.type(driver, test, driver.findElement(usernameField), id);
        action.type(driver, test, driver.findElement(passwordField), pass);
        action.click(driver, test, driver.findElement(loginButton));
    }
}