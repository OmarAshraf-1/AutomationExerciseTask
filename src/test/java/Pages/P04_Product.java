package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static stepDefinition.TC04_Product.driver;
public class P04_Product {


    public WebElement ProductBtn()
    {
        return driver.findElement(By.xpath("//a[text()=\" Products\"]"));
    }

    public WebElement ViewProductBtn()
    {
        return driver.findElement(By.xpath("//div[@class='col-sm-9 padding-right']//div[2]//div[1]//div[2]//ul[1]//li[1]//a[1]//i[1]"));
    }

    public WebElement AddToCart()
    {
        return driver.findElement(By.xpath("//a[@data-product-id=\"1\"]"));
    }

    public WebElement ContinueShoppingBtn()
    {
        return driver.findElement(By.xpath("//button[@data-dismiss=\"modal\"]"));
    }
    public WebElement ViewCart()
    {
        return driver.findElement(By.xpath("//u[text()=\"View Cart\"]"));
    }
}
