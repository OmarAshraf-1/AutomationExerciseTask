package stepDefinition;

import Pages.P04_Product;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class TC04_Product {

    public static WebDriver driver ;
    P04_Product product = new P04_Product();
    SoftAssert soft = new SoftAssert();


    @BeforeMethod
    public void OpenBrowser()
    {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/");

    }

    /*@AfterMethod
    public void CloseBrowser()
    {
        driver.quit();
    }
*/



    @Test
    public void ListProductDetails()
    {
        product.ProductBtn().click();
        //JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("window.scrollBy(0,500)");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", product.ViewProductBtn());
        product.ViewProductBtn().click();

    }

    @Test
    public void AddToCart()
    {
        product.ProductBtn().click();
//To scroll down y = 500
        //JavascriptExecutor js = (JavascriptExecutor) driver;
        //js.executeScript("window.scrollBy(0,500)");

    //To scroll auto to element
         JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",product.AddToCart());




        product.AddToCart().click();

        //To Remove Ads

        //driver.findElement(By.xpath("//*[contains(@aria-label,'collapse') or contains(@aria-label,'Collapse')]")).click();


        // product.ContinueShoppingBtn().click();

        product.ViewCart().click();
    }
}
