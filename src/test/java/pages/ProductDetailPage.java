package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public ProductDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    private By btn_addToCart = By.id("add-to-cart");
    private By lbl_numberItemIntoCart = By.xpath("//span[@data-test='shopping-cart-badge']");
    private By icon_Cart = By.cssSelector("a[data-test='shopping-cart-link']");
    public void addToCart(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(btn_addToCart));
        driver.findElement(btn_addToCart).click();
    }

    public String verifyNumberProductIntoCart(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(lbl_numberItemIntoCart));
        return driver.findElement(lbl_numberItemIntoCart).getText();
    }

    public CartPage clickCartIcon(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(icon_Cart));
        driver.findElement(icon_Cart).click();
        return new CartPage(driver);
    }
}
