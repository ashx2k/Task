package Base;

import Actions.Report_Extend;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import static Constant.Constants.Pageurl;

public class Base extends Report_Extend {
    public WebDriver driver;

    @Parameters("browser")
    @BeforeTest
    public void driversetup(@Optional("chrome") String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            System.out.println("Initializing the Chrome Browser");
        } else if (browser.equalsIgnoreCase("Firefox")) {
            driver = new FirefoxDriver();
            System.out.println("Initializing the Firefox Browser");
        } else if (browser.equalsIgnoreCase("Edge")) {
            driver = new EdgeDriver();
            System.out.println("Initializing the Edge Browser");
        } else {
            System.out.println("The Browser not Found: " + browser);
        }
        driver.get(Pageurl);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
    }

    @AfterTest
    public void DriverClose() {
        if (driver != null) {
            driver.quit();
        }
    }
}