package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import static stepDefinition.TC01_Register.driver;
public class P01_Register {

    public WebElement Signup_Loginbtn()
    {
        return driver.findElement(By.xpath("//i[@class=\"fa fa-lock\"]"));
    }

    public WebElement assertNewUserSignup()
    {
        return driver.findElement(By.xpath("//h2[text()=\"New User Signup!\"]"));
    }

    public WebElement NameSignUp()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"signup-name\"]"));
    }

    public WebElement EmailSignUp()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
    }



    public WebElement SignUpBtn()
    {
        return driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]"));
    }

    public WebElement AssertEnterAccountInformation()
    {
        return driver.findElement(By.xpath("//b[text()=\"Enter Account Information\"]"));
    }


    public WebElement SelectTitle()
    {
        return driver.findElement(By.xpath("//input[@id=\"id_gender1\"]"));
    }

    public WebElement PasswordInformation()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"password\"]"));
    }

    public WebElement SelectDay()
    {
        return driver.findElement(By.xpath("//select[@data-qa=\"days\"]"));
    }

    public WebElement SelectMonth()
    {
        return driver.findElement(By.xpath("//select[@data-qa=\"months\"]"));
    }

    public WebElement SelectYear()
    {
        return driver.findElement(By.xpath("//select[@data-qa=\"years\"]"));
    }

    public WebElement MarkSignUpForOurNewLetters()
    {
        return driver.findElement(By.xpath("//input[@name=\"newsletter\"]"));
    }

    public WebElement MarkReceiveSpecialOffersFromOurPartners()
    {
        return driver.findElement(By.xpath("//input[@name=\"optin\"]"));
    }

    public WebElement FirstName()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"first_name\"]"));
    }

    public WebElement LastName()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"last_name\"]"));
    }

    public WebElement Address()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"address\"]"));
    }

    public WebElement SelectCountry()
    {
        return driver.findElement(By.xpath("//select[@data-qa=\"country\"]"));
    }

    public WebElement State()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"state\"]"));
    }

    public WebElement City()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"city\"]"));
    }

    public WebElement Zipcode()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"zipcode\"]"));
    }

    public WebElement MobileNumber()
    {
        return driver.findElement(By.xpath("//input[@data-qa=\"mobile_number\"]"));
    }

    public WebElement CreateAccountbtn()
    {
        return driver.findElement(By.xpath("//button[@data-qa=\"create-account\"]"));
    }

    public WebElement AssertAccountCreated()
    {
        return driver.findElement(By.xpath("//a[@data-qa=\"continue-button\"]"));
    }

    public WebElement AssertLoggedInAsUsernameIsVisible()
    {
        return driver.findElement(By.xpath("//a[text()=\" Logged in as \"]"));
    }

    public WebElement DeleteAccountbtn()
    {
        return driver.findElement(By.xpath("//a[text()=\" Delete Account\"]"));
    }

    public WebElement AssertAccountDeleted()
    {
        return driver.findElement(By.xpath("//b[text()=\"Account Deleted!\"]"));
    }

    public WebElement Continuebtn()
    {
        return driver.findElement(By.xpath("//a[@data-qa=\"continue-button\"]"));
    }

    public WebElement EmailExist()
    {
        return driver.findElement(By.xpath("//p[text()=\"Email Address already exist!\"]"));
    }
}
