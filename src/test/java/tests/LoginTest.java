package tests;

import Base.Base;
import Page.loginpage;
import org.testng.annotations.Test;

import static Constant.Constants.Id;
import static Constant.Constants.Pass;

public class LoginTest extends Base {

    @Test
    public void testLogin() {
        test = extent.createTest("Login Test", "Test the login functionality");
        System.out.println("Executing Login Test");
        loginpage lp = new loginpage(driver);
        lp.login(Id, Pass, test);
    }
}