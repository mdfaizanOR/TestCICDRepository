package Tests;

import TestComponents.BaseTest;
import PageObjects.*;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class Login extends BaseTest {

    String productname = "ZARA COAT 3";

    @Test(dataProvider = "getData", groups = {"DataDriven"})
    public void SubmitOrder(HashMap<String, String> input) throws Exception {

        LandingPage landingPage = launchApplication();

        ProductCatalogue productCatalogue =
                landingPage.loginPage(input.get("email"), input.get("password"));

        productCatalogue.addToCart(input.get("product"));

        CartPage cartPage = new CartPage(driver);
        cartPage.GotoCartPage();

        Boolean match = cartPage.verifyProductAdded(input.get("product"));
        Assert.assertTrue(match, "Product not added to cart");

        CheckoutPage checkoutPage = cartPage.gotoCheckout();
        checkoutPage.selectCountry("India");

        ConfirmationPage confirmationPage = checkoutPage.submitOrder();
        String message = confirmationPage.getConfirmationMessage();

        Assert.assertTrue(message.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    }

    @Test(dependsOnMethods = {"SubmitOrder"})
    public void ValidateProductAdded() throws IOException {

        LandingPage landingPage = launchApplication();

        ProductCatalogue productCatalogue =
                landingPage.loginPage("md.faizan9902@gmail.com", "Password@123");

        OrdersPage ordersPage = productCatalogue.GotoOrdersPage();

        Assert.assertTrue(ordersPage.verifyOrderPlaced(productname));
    }

    @DataProvider
    public Object[][] getData() throws IOException {

    /*
    HashMap<String, String> map1 = new HashMap<>();
    map1.put("email", "md.faizan9902@gmail.com");
    map1.put("password", "Password@123");
    map1.put("product", "ZARA COAT 3");

    HashMap<String, String> map2 = new HashMap<>();
    map2.put("email", "testuser@gmail.com");
    map2.put("password", "Password@123");
    map2.put("product", "ADIDAS ORIGINALS");
    */

        DataReader reader = new DataReader();

        List<HashMap<String, String>> data =
                reader.getJSONDatatoMap(System.getProperty("user.dir") + "/src/test/java/DataDrivenTesting/data/productorder.json");

        return new Object[][]{
                {data.get(0)},
                {data.get(1)}
        };
    }

}
