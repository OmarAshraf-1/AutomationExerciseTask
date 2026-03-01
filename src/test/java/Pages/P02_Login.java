package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinition.TC02_Login.driver;
public class P02_Login {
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
