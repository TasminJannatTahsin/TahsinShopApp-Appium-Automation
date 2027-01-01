package Pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ShopPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By shopTab = By.xpath("//*[@resource-id='tab_shop']");
    private final By cartTab = By.xpath("//*[@resource-id='tab_cart']");
    private final By increase = By.xpath("//*[@text='+']");
    private final By checkout = By.xpath("//*[@resource-id='checkout']");
    private final By address = By.xpath("//*[@resource-id='delivery_address']");
    private final By placeOrder = By.xpath("//*[@resource-id='place_order']");
    private final By finish = By.xpath("//*[@resource-id='finish']");
    private final By logout = By.xpath("//*[@text='Log out']");
    private final By email = By.xpath("//*[@resource-id='email']");
    private final By password = By.xpath("//*[@resource-id='password']");
    private final By loginButton = By.xpath("//*[@resource-id='submit']");
    private final By message = By.xpath("//*[@resource-id='message']");

    public ShopPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void addToCart(int productId) {
        click(shopTab);
        click(By.xpath("//*[@resource-id='add_" + productId + "']"));
    }

    public void openCartAndIncreaseQuantity() {
        click(cartTab);
        click(increase);
    }

    public void placeOrder(String deliveryAddress) {
        click(checkout);
        type(address, deliveryAddress); // name and phone are already filled in
        click(placeOrder);
    }

    public void openShop() {
        click(shopTab);
    }

    public void sortBy(String option) {
        click(By.xpath("//*[@resource-id='sort']"));
        click(By.xpath("//*[@text='" + option + "']")); // item in the dropdown
    }

    public void search(String productName) {
        type(By.xpath("//*[@resource-id='search']"), productName);
    }

    /** Taps "Add to cart" on the Shop page several times. */
    public void addSameProduct(int productId, int times) {
        openShop();
        for (int i = 0; i < times; i++) {
            click(By.xpath("//*[@resource-id='add_" + productId + "']"));
        }
    }

    public void openAbout() {
        click(By.xpath("//*[@resource-id='tab_about']"));
    }

    public void openAccountPage(String page) {
        click(By.xpath("//*[@resource-id='tab_account']"));
        click(By.xpath("//*[@text='" + page + "']"));
    }

    public boolean isTextContaining(String part) {
        By locator = By.xpath("//*[contains(@text,'" + part + "')]");
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator)) != null;
    }

    public void finishOrder() {
        click(finish);
    }

    public void logout() {
        // the message at the top can cover the Log out button
        wait.until(ExpectedConditions.invisibilityOfElementLocated(message));
        click(logout);
    }

    public void login(String mail, String pass) {
        type(email, mail);
        type(password, pass);
        click(loginButton);
    }

    /** Waits for the exact text, and fails the test if it never appears. */
    public boolean isTextShown(String text) {
        By locator = By.xpath("//*[@text='" + text + "']");
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(locator)) != null;
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println(driver.getPageSource()); // shows what Appium sees
            throw e;
        }
    }

    private void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.sendKeys(text);
        if (driver.isKeyboardShown()) {
            driver.hideKeyboard();
        }
    }
}