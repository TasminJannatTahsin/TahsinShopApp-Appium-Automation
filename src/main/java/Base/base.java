package Base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;

public class base {

    protected AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Pixel_4")
                .setUdid("emulator-5554")
                .setAppPackage("com.example.shopapp")
                .setAppActivity("com.example.shopapp.MainActivity")
                .setNoReset(false); // clears app data, so every run starts fresh

        driver = new AndroidDriver(URI.create("http://127.0.0.1:4723").toURL(), options);
        driver.setSetting("disableIdLocatorAutocompletion", true);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public String captureScreenshot(String testName) {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File target = new File(System.getProperty("user.dir")
                + "/Screenshots/" + testName + ".png");
        try {
            target.getParentFile().mkdirs();
            FileHandler.copy(source, target);
            System.out.println("Screenshot saved: " + target.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "../Screenshots/" + testName + ".png"; // from the Report folder up to Screenshots
    }
}