package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import stepDefinition.TC02_Login;

import static stepDefinition.TC03_ContactUs.driver;


public class P03_ContactUs {


    public WebElement ContactUsbtn()
    {
        return driver.findElement(By.xpath("//a[text()=\" Contact us\"]"));
    }

    public WebElement AssertContactUs()
    {
        return driver.findElement(By.xpath("//h2[text()=\"Get In Touch\"]"));
    }


    public WebElement ContactUsName()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"name\"]"));
    }

    public WebElement ContactUsEmail()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"email\"]"));
    }

    public WebElement ContactUsSubject()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"subject\"]"));
    }

    public WebElement ContactUsMessage()
    {
        return driver.findElement(By.xpath("//textarea[@data-qa=\"message\"]"));
    }

    public WebElement ContactUsUploadFile()
    {
        return driver.findElement(By.xpath("//input[@name=\"upload_file\"]"));
    }

    public WebElement ContactUsSubmit()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"submit-button\"]"));
    }

    public WebElement AssertSuccess()
    {
        return driver.findElement(By.xpath("//div[@class=\"status alert alert-success\"]"));
    }

    public WebElement ContanctUsHomebtn()
    {
        return driver.findElement(By.xpath("//a[@class=\"btn btn-success\"]"));
    }



    //تجربة



    public WebElement SignUp_Loginbtn()
    {
        return driver.findElement(By.xpath("//a[text()=\" Signup / Login\"]"));

    }

    public WebElement AssertLoginToYourAccount()
    {
        return driver.findElement(By.xpath("//h2[text()=\"Login to your account\"]"));
    }

    public WebElement LoginEmailAddress()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
    }

    public WebElement LoginPassword()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"login-password\"]"));
    }

    public WebElement Loginbtn()
    {
        return driver.findElement(By.xpath("//button[@data-qa=\"login-button\"]"));
    }

    public WebElement AssertLoggedInAs()
    {

        return driver.findElement(By.xpath("//a[text()=\" Logged in as \"]"));
    }


    public WebElement LogOutbtn()
    {
        return driver.findElement(By.xpath("//a[text()=\" Logout\"]"));
    }

    public WebElement AssertInvalidLogin()
    {
        return driver.findElement(By.xpath("//p[text()=\"Your email or password is incorrect!\"]"));
    }

}
