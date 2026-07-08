package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {



    
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By txt_firstname = By.id("first-name");
    private By txt_lastname = By.id("last-name");
    private By txt_zipcode = By.id("postal-code");
    private By btn_continue = By.id("continue");

    public void performEnterInformation(String firstname, String lastname, String zipCode){
        wait.until(d -> {
            d.findElement(txt_firstname).clear();
            d.findElement(txt_firstname).sendKeys(firstname);
            return d.findElement(txt_firstname).getAttribute("value").equals(firstname);
        });

        // Tương tự cho lastname
        wait.until(d -> {
            d.findElement(txt_lastname).clear();
            d.findElement(txt_lastname).sendKeys(lastname);
            return d.findElement(txt_lastname).getAttribute("value").equals(lastname);
        });

        // Tương tự cho zipcode
        wait.until(d -> {
            d.findElement(txt_zipcode).clear();
            d.findElement(txt_zipcode).sendKeys(zipCode);
            return d.findElement(txt_zipcode).getAttribute("value").equals(zipCode);
        });
    }
    public CheckoutStep2Page clickContinue(){
        wait.until(ExpectedConditions.elementToBeClickable(btn_continue));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",driver.findElement(btn_continue));
        return new CheckoutStep2Page(driver);
    }


}
