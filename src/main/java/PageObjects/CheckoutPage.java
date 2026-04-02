package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends AbstractComponent {

    WebDriver driver;

    public CheckoutPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    // Country textbox
    @FindBy(css="[placeholder='Select Country']")
    WebElement country;

    // Country dropdown option
    @FindBy(css=".ta-item:nth-of-type(2)")
    WebElement selectCountry;

    // Place order button
    @FindBy(css=".action__submit")
    WebElement submit;

    // locator for dropdown results
    By results = By.cssSelector(".ta-results");


    // Method to select country
    public void selectCountry(String countryName){

        Actions a = new Actions(driver);
        a.sendKeys(country, countryName).build().perform();

        // wait until dropdown appears
        WaitforElementtoAppear(results);

        selectCountry.click();

        // wait until dropdown disappears
        WaitforElementtoDisappear(results);
    }


    // Method to place order
    public ConfirmationPage submitOrder(){
        waitForSpinner();
        submit.click();
        return new ConfirmationPage(driver);
    }

}