package stepDefinition;

import Pages.P02_Login;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TC02_Login {
    public static WebDriver driver;
     SoftAssert soft = new SoftAssert();
     P02_Login login = new P02_Login();

    @BeforeMethod
    public void OpenBrowser()
    {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/");
        soft.assertEquals(driver.getCurrentUrl(),"https://automationexercise.com/");
        System.out.println( "This URL : "+driver.getCurrentUrl());
        soft.assertAll();

    }

    @AfterMethod
    public void CloseBrowser()
    {
        driver.quit();
    }


    @Test
    public  void LoginWithValidCredentail_TC2_And_TC4()
    {




        login.SignUp_Loginbtn().click();


        //Verify Login to your account
        System.out.println(login.AssertLoginToYourAccount().getText());
        soft.assertEquals(login.AssertLoginToYourAccount().getText(),"Login to your account");

        login.LoginEmailAddress().sendKeys("omarfound@gmail.com");
        login.LoginPassword().sendKeys("12345678");
        login.Loginbtn().click();

        //Verify that 'Logged in as username' is visible
        System.out.println(login.AssertLoggedInAs().getText());
        soft.assertEquals(login.AssertLoggedInAs().getText(),"Logged in as omar");

        login.LogOutbtn().click();
        soft.assertAll();
    }


    @Test
    public void LoginWithInvalidCredentail_TC3()
    {

        soft.assertEquals(driver.getCurrentUrl(),"https://automationexercise.com/");
        System.out.println( "This URL : "+driver.getCurrentUrl());
        login.SignUp_Loginbtn().click();

        //Verify Login to your account
        System.out.println(login.AssertLoginToYourAccount().getText());
        soft.assertEquals(login.AssertLoginToYourAccount().getText(),"Login to your account");

        login.LoginEmailAddress().sendKeys("invalid@gmail.com");
        login.LoginPassword().sendKeys("123456");
        login.Loginbtn().click();

        //Verify error 'Your email or password is incorrect!' is visible
        System.out.println(login.AssertInvalidLogin().getText());
        soft.assertEquals(login.AssertInvalidLogin().getText(),"Your email or password is incorrect!");
        soft.assertAll();

    }
}
