package Test;

import Base.base;
import Pages.RegistrationPage;
import Pages.ShopPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FeatureTest extends base {

    private ShopPage shop;

    // runs after base.setUp(), so every test starts with a new registered user
    @BeforeMethod
    public void register() {
        RegistrationPage registration = new RegistrationPage(driver);
        registration.RegistrationAllProccess("Test User", "01700000000", "test@example.com", "test1234");
        Assert.assertTrue(registration.isHomeShown());
        shop = new ShopPage(driver);
    }

    @Test
    public void sortingTest() {
        shop.openShop();

        shop.sortBy("Price: low to high");
        Assert.assertTrue(shop.isTextShown("Salt (1 kg)"));

        shop.sortBy("Price: high to low");
        Assert.assertTrue(shop.isTextShown("Laptop"));

        shop.sortBy("Discount");
        Assert.assertTrue(shop.isTextShown("Summer dress"));
    }

    @Test
    public void searchTest() {
        shop.openShop();
        shop.search("Rasgulla");
        Assert.assertTrue(shop.isTextShown("Rasgulla (1 kg)"));
    }

    @Test
    public void searchWithNoResultTest() {
        shop.openShop();
        shop.search("Aeroplane");
        Assert.assertTrue(shop.isTextShown("No products found."));
    }

    @Test
    public void stockOutTest() {
        shop.addSameProduct(1, 5);
        Assert.assertTrue(shop.isTextShown("Stock out"));
    }

    @Test
    public void aboutUsTest() {
        shop.openAbout();
        Assert.assertTrue(shop.isTextShown("Who we are"));
        Assert.assertTrue(shop.isTextShown("Tasmin Jannat Tahsin"));
    }

    @Test
    public void accountPagesTest() {
        shop.openAccountPage("My orders");
        Assert.assertTrue(shop.isTextShown("You have no orders yet."));

        shop.openAccountPage("Help & FAQ");
        Assert.assertTrue(shop.isTextShown("How can I pay?"));

        shop.openAccountPage("Return policy");
        Assert.assertTrue(shop.isTextShown("Sample policy"));

        shop.openAccountPage("Privacy policy");
        Assert.assertTrue(shop.isTextShown("Where it is stored"));
    }
}