package Tests;

import PageObjects.CartPage;
import PageObjects.LandingPage;
import PageObjects.ProductCatalogue;
import TestComponents.BaseTest;
import TestComponents.Retry;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginErrorValidation extends BaseTest {

    @Test (groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
    public void LoginError() throws Exception {

        LandingPage landingPage = launchApplication();
        landingPage.loginPage("md.faizan9902@gmail.com", "password@123");

        String errorMessage = landingPage.getErrorMessage();
        Assert.assertEquals(errorMessage, "Incorrect email or password.");
    }

    @Test
    public void SubmitOrder() throws Exception {

        String productname = "ZARA COAT 33";

        LandingPage landingPage = launchApplication();
        landingPage.loginPage("md.faizan9902@gmail.com", "Password@123");

        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        productCatalogue.addToCart(productname);

        CartPage cartPage = new CartPage(driver);
        cartPage.GotoCartPage();

        Boolean match = cartPage.verifyProductAdded(productname);
        Assert.assertTrue(match, "Product not added to cart");

    }
}
