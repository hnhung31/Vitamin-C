package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutStep2Page {

    
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutStep2Page(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By btn_finish = By.id("finish");
    
    public CheckoutCompletePage clickFinish(){
        wait.until(ExpectedConditions.elementToBeClickable(btn_finish));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",driver.findElement(btn_finish));
        wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/checkout-complete.html"));
        return new CheckoutCompletePage(driver);
    }
}
