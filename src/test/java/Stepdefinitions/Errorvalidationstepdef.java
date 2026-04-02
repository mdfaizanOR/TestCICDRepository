package Stepdefinitions;

import PageObjects.LandingPage;
import TestComponents.BaseTest;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class Errorvalidationstepdef extends BaseTest {

    public LandingPage landingPage;

    @Then("{string} message is displayed")
    public void message_is_displayed(String expectedMessage) {

        String actualMessage = landingPage.getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage);
}
}