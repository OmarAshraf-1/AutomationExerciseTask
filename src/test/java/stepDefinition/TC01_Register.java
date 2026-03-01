package stepDefinition;

import Pages.P01_Register;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.security.PublicKey;
import java.time.Duration;

public class TC01_Register {
   public static WebDriver driver ;

    P01_Register register =new P01_Register();

    @BeforeMethod
    public void OpenBrowser()
    {

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/");

    }


   /* @AfterMethod
    public void CloseBrowser()
    {
        driver.quit();
    }
*/


    @Test
    public void validRegister_TC1() throws InterruptedException {
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(driver.getCurrentUrl(),"https://automationexercise.com/");
        System.out.println( "This URL : "+driver.getCurrentUrl());
        register.Signup_Loginbtn().click();

        soft.assertEquals(register.assertNewUserSignup().getText(),"New User Signup!");
        System.out.println(register.assertNewUserSignup().getText());

        register.NameSignUp().sendKeys("omar");
        register.EmailSignUp().sendKeys("omar10_test@gmail.com");
        register.SignUpBtn().click();

        System.out.println(register.AssertEnterAccountInformation().getText());
        soft.assertEquals(register.AssertEnterAccountInformation().getText(),"Enter Account Information");
        //Enter All Information

        register.SelectTitle().click();
        register.PasswordInformation().sendKeys("12345678");

        //select random element from 1 to 32 (Days)
        //int random_int = (int)Math.floor(Math.random()+(max-min+1)+min)
        int random_int = (int) Math.floor(Math.random()+(32-1+1)+1);

        WebElement listDays = register.SelectDay();
        Select selectDay = new Select(register.SelectDay());
        selectDay.selectByIndex(random_int);
        Select selectMonth = new Select(register.SelectMonth());
        selectMonth.selectByVisibleText("May");

        Thread.sleep(3000);
        //Must Put Locator start By only Explicit wait
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"id_gender1\"]")));


        register.SelectDay().sendKeys("1");
        register.SelectMonth().sendKeys("October");
        register.SelectYear().sendKeys("2002");
        register.MarkSignUpForOurNewLetters().click();
        register.MarkReceiveSpecialOffersFromOurPartners().click();
        register.FirstName().sendKeys("Omar");
        register.LastName().sendKeys("Ashraf");
        register.Address().sendKeys("Zahr");
        register.SelectCountry().sendKeys("India");
        register.State().sendKeys("Cairo");
        register.City().sendKeys("Cairo");
        register.Zipcode().sendKeys("02");
        register.MobileNumber().sendKeys("01023708936");
        // Click Create Account
        //register.CreateAccountbtn().sendKeys(Keys.ENTER);


        //Verify ACCOUNT CREATED!
        System.out.println(register.AssertAccountCreated().getText());
        soft.assertEquals(register.AssertAccountCreated().getText(),"Continue");
        register.AssertAccountCreated().click();


        //Verify that 'Logged in as username' is visible
        System.out.println(register.AssertLoggedInAsUsernameIsVisible().getText());
        soft.assertEquals(register.AssertLoggedInAsUsernameIsVisible().getText()," Logged in as ");

        //delete account
        register.DeleteAccountbtn().click();
        //Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
        System.out.println(register.AssertAccountDeleted().getText());
        soft.assertEquals(register.AssertAccountDeleted().getText(),"Account Deleted!");
        register.Continuebtn().click();

        soft.assertAll();

    }
    @Test
    public void InvalidRegister_TC5()
    {
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(driver.getCurrentUrl(),"https://automationexercise.com/");
        System.out.println( "This URL : "+driver.getCurrentUrl());
        register.Signup_Loginbtn().click();

        soft.assertEquals(register.assertNewUserSignup().getText(),"New User Signup!");
        System.out.println(register.assertNewUserSignup().getText());

        register.NameSignUp().sendKeys("omar");
        register.EmailSignUp().sendKeys("omarfound@gmail.com");
        register.SignUpBtn().click();
        System.out.println(register.EmailExist().getText());
        soft.assertEquals(register.EmailExist().getText(),"Email Address already exist!");
        soft.assertAll();

    }
}
