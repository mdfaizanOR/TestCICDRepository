package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AbstractComponent {

    WebDriver driver;

    public AbstractComponent(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Cart Button
    @FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
    WebElement cartButton;

    @FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
    WebElement MyOrders;

    // Wait for element using By locator
    public void WaitforElementtoAppear(By locator){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait for element using WebElement
    public void WaitforElementtoAppear(WebElement element){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    public void WaitforLoginErrorMessageToAppear(WebElement findBy) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(findBy));
    }
    // Wait for element to disappear using By
    public void WaitforElementtoDisappear(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Wait for element to disappear using WebElement
    public void WaitforElementtoDisappear(WebElement element){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOf(element));
    }

    // Wait for spinner overlay
    public void waitForSpinner(){

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
    }

    // Navigate to Cart Page
    public CartPage GotoCartPage(){

        cartButton.click();
        return new CartPage(driver);
    }
    public OrdersPage GotoOrdersPage(){
        MyOrders.click();
        return new OrdersPage (driver);
    }
}
