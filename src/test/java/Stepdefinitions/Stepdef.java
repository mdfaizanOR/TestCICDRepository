package Stepdefinitions;

import PageObjects.*;
import TestComponents.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.io.IOException;

public class Stepdef extends BaseTest {

    public LandingPage landingPage;
    public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;

    @Given("User landed on login page")
    public void user_landed_on_login_page() throws IOException {
        landingPage = launchApplication();
    }

    @Given("^User logged in with username (.+) and password (.+)$")
    public void user_logged_in_with_username_and_password(String username, String password) {

        productCatalogue = landingPage.loginPage(username, password);
    }

    @When("^User added product (.+) to the cart$")
    public void user_added_product_to_the_cart(String productName) {

        productCatalogue.addToCart(productName);
    }

    @When("^Checkout product (.+) and submit the order$")
    public void checkout_product_and_submit_order(String productName) {

        CartPage cartPage = new CartPage(driver);
        cartPage.GotoCartPage();

        Boolean match = cartPage.verifyProductAdded(productName);
        Assert.assertTrue(match);

        CheckoutPage checkoutPage = cartPage.gotoCheckout();
        checkoutPage.selectCountry("India");

        confirmationPage = checkoutPage.submitOrder();
    }

    @Then("{string} message is displayed on confirmation page")
    public void message_displayed_on_confirmation_page(String expectedMessage) {

        String message = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(message.equalsIgnoreCase(expectedMessage));
        driver.close();
    }
}
