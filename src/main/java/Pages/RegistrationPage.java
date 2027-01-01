package Pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//*[@resource-id='switch_mode']")
    private WebElement createAccountLink;

    @FindBy(xpath = "//*[@resource-id='full_name']")
    private WebElement fullName;

    @FindBy(xpath = "//*[@resource-id='phone_number']")
    private WebElement phoneNumber;

    @FindBy(xpath = "//*[@resource-id='email']")
    private WebElement email;

    @FindBy(xpath = "//*[@resource-id='password']")
    private WebElement password;

    @FindBy(xpath = "//*[@resource-id='confirm_password']")
    private WebElement confirmPassword;

    @FindBy(xpath = "//*[@resource-id='submit']")
    private WebElement registerButton;

    @FindBy(xpath = "//*[@resource-id='tab_home']")
    private WebElement homeTab;

    public RegistrationPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void RegistrationAllProccess(String name, String phone, String mail, String pass) {
        click(createAccountLink);
        type(fullName, name);
        type(phoneNumber, phone);
        type(email, mail);
        type(password, pass);
        type(confirmPassword, pass);
        click(registerButton);
    }

    /** True when the home screen opens after registration. */
    public boolean isHomeShown() {
        return wait.until(ExpectedConditions.visibilityOf(homeTab)).isDisplayed();
    }

    private void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    private void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element)).sendKeys(text);
        // the keyboard can cover the next field
        if (driver.isKeyboardShown()) {
            driver.hideKeyboard();
        }
    }
}