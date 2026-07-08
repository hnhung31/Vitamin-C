package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletePage {
    
    private WebDriver driver;
    private WebDriverWait wait;

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    private By lblCompleted = By.xpath("//h2[@data-test='complete-header']");
    public String getTextCompleted(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(lblCompleted));
        return driver.findElement(lblCompleted).getText();
    }
}
