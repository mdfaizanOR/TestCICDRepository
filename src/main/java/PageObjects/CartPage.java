package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CartPage extends AbstractComponent {

    WebDriver driver;

    public CartPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".totalRow button")
    WebElement checkoutButton;

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProducts;

    public boolean verifyProductAdded(String productName){

        Boolean match = cartProducts.stream()
                .anyMatch(cartproduct -> cartproduct.getText().equalsIgnoreCase(productName));

        return match;
    }

    public CheckoutPage gotoCheckout(){

        checkoutButton.click();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        return checkoutPage;

    }
}