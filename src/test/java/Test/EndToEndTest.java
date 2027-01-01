package Test;

import Base.base;
import Pages.RegistrationPage;
import Pages.ShopPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends base {

    @Test
    public void shoppingFlowTest() {
        String mail = "test@example.com";
        String pass = "test1234";

        RegistrationPage registration = new RegistrationPage(driver);
        ShopPage shop = new ShopPage(driver);

        // 1. Register
        registration.RegistrationAllProccess("Tasmin Jannat Tahsin", "01700000000", mail, pass);
        // the message first (it disappears after a few seconds), then the home page
        Assert.assertTrue(shop.isTextShown("Registration successful"),
                "Registration message missing");
        Assert.assertTrue(registration.isHomeShown(), "Home page did not open");

        // 2. Add to cart (product 1 is the Cotton T-shirt, price 450)
        shop.addToCart(1);
        Assert.assertTrue(shop.isTextShown("Cotton T-shirt added to cart"));

        // 3. Change quantity and check the total (\u09F3 is the Taka sign)
        shop.openCartAndIncreaseQuantity();
        Assert.assertTrue(shop.isTextShown("Total: \u09F3900"));

        // 4. Checkout and finish
        shop.placeOrder("Dhaka, Bangladesh");
        Assert.assertTrue(shop.isTextShown("Thank you for your order!"));
        shop.finishOrder();

        // the order is saved in the history
        shop.openAccountPage("My orders");
        Assert.assertTrue(shop.isTextContaining("Order #"));

        // 5. Log out and log in again
        shop.logout();
        shop.login(mail, pass);
        Assert.assertTrue(shop.isTextShown("Login successful"));
    }
}