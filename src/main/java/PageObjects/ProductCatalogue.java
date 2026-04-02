package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductCatalogue extends AbstractComponent {

    WebDriver driver;

    public ProductCatalogue(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".mb-3")
    List<WebElement> products;

    @FindBy(css = "#toast-container")
    WebElement toast;

    @FindBy(css = ".ngx-spinner-overlay")
    WebElement spinner;

    By productsBy = By.cssSelector(".mb-3");
    By addToCart = By.cssSelector(".card-body button:last-of-type");
    By toastMessage = By.cssSelector("#toast-container");

    public List<WebElement> getProductsList(){
        WaitforElementtoAppear(productsBy);
        return products;
    }

    public WebElement getProductsByName(String productName){

        return getProductsList().stream()
                .filter(prod -> prod.findElement(By.cssSelector("b"))
                        .getText().equalsIgnoreCase(productName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found: " + productName));
    }

    public void addToCart(String productName){
        WebElement product = getProductsByName(productName);
        product.findElement(addToCart).click();

        WaitforElementtoAppear(toastMessage);
        WaitforElementtoDisappear(toast);
        WaitforElementtoDisappear(spinner);
    }
}