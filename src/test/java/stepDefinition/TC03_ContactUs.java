package stepDefinition;


import Pages.P02_Login;
import Pages.P03_ContactUs;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


import java.time.Duration;

public class TC03_ContactUs {
    public static WebDriver driver ;
    SoftAssert soft = new SoftAssert() ;
    P03_ContactUs contactus = new P03_ContactUs();
    P03_ContactUs login = new P03_ContactUs();

    //P02_Login login1 = new P02_Login();




    @BeforeClass
    public void OpenBrowser()
    {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/");
        System.out.println("The URL: " +driver.getCurrentUrl());
        soft.assertEquals(driver.getCurrentUrl(),"https://automationexercise.com/");
        soft.assertAll();






      /*  login1.SignUp_Loginbtn().click();
        login1.LoginEmailAddress().sendKeys("omarfound@gmail.com");
        login1.LoginPassword().sendKeys("12345678");
        login1.Loginbtn();
*/

    }

   /* @AfterMethod
    public void CloseBrowser()
    {
        driver.quit();
    }
*/


    @Test(priority = 2)
    public void ContactUsForm_TC6()
    {


        contactus.ContactUsbtn().click();

        // Verify 'GET IN TOUCH' is visible
        System.out.println(contactus.AssertContactUs().getText());
        soft.assertEquals(contactus.AssertContactUs().getText(),"GET IN TOUCH");

        contactus.ContactUsName().sendKeys("Omar");
        contactus.ContactUsEmail().sendKeys("omar@gmail.com");
        contactus.ContactUsSubject().sendKeys("My subject");
        contactus.ContactUsMessage().sendKeys("My Message");
        contactus.ContactUsUploadFile().sendKeys("C:\\Users\\legion\\Downloads\\Duck with glass.png");
        contactus.ContactUsSubmit().click();

        Alert alert = driver.switchTo().alert();   //why don't use word " New" ********
        alert.accept();

        //Verify success message 'Success! Your details have been submitted successfully.' is visible
        System.out.println(contactus.AssertSuccess().getText());
        soft.assertEquals(contactus.AssertSuccess().getText(),"Success! Your details have been submitted successfully.");

        contactus.ContanctUsHomebtn().click();

    }

    //تجربه

    @Test(priority = 1)
    public void login()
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

       // login.LogOutbtn().click();
        soft.assertAll();
    }



}
