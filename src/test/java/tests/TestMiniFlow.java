package tests;

import bases.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TestMiniFlow extends BaseTest {
    @Test
    public void verifyMiniFlow(){
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = loginPage.performLogin("standard_user", "secret_sauce");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl,"https://www.saucedemo.com/inventory.html","Khong the dang nhap thanh cong");
        int countProduct =  homePage.countProduct();
        Assert.assertEquals(countProduct,6,"Khong dem dung so san pham");

        ProductDetailPage detailPage = homePage.viewDetailProduct();
        detailPage.addToCart();
        String number = detailPage.verifyNumberProductIntoCart();
        Assert.assertEquals(number,"1","Khong the them vao gio hang");

        CartPage cartPage= detailPage.clickCartIcon();
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/cart.html");

        CheckoutPage checkoutPage = cartPage.clickCheckoutButton();
        checkoutPage.performEnterInformation("123123456","12123453","12123453");
        CheckoutStep2Page checkoutStep2Page = checkoutPage.clickContinue();
        CheckoutCompletePage checkoutCompletePage = checkoutStep2Page.clickFinish();
        Assert.assertEquals(checkoutCompletePage.getTextCompleted(),"Thank you for your order!","Khong dat hang thanh cong");
    }

}
