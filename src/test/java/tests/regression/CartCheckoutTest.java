package tests.regression;

import framework.base.BaseTest;
import framework.pages.CartPage;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartCheckoutTest extends BaseTest {

    private InventoryPage inventoryPage;
    private CartPage cartPage;

    @BeforeMethod
    public void doLogin() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
    }

    private void addItemAndOpenCart() { inventoryPage.addBackpackToCart(); inventoryPage.openCart(); }

    @Test public void cart01_itemVisibleInCart() { addItemAndOpenCart(); Assert.assertTrue(cartPage.isItemInCart("Sauce Labs Backpack")); }
    @Test public void cart02_removeItemFromCart() { addItemAndOpenCart(); cartPage.removeBackpack(); Assert.assertEquals(cartPage.getCartItemCount(), 0); }
    @Test public void cart03_checkoutStepOneUrl() { addItemAndOpenCart(); cartPage.checkout(); Assert.assertTrue(cartPage.getCurrentUrl().contains("checkout-step-one")); }
    @Test public void cart04_checkoutStepTwoUrl() { addItemAndOpenCart(); cartPage.checkout(); cartPage.enterCheckoutInfo("John", "Doe", "80202"); Assert.assertTrue(cartPage.getCurrentUrl().contains("checkout-step-two")); }
    @Test public void cart05_finishCheckoutShowsComplete() { addItemAndOpenCart(); cartPage.checkout(); cartPage.enterCheckoutInfo("Jane", "Doe", "10001"); cartPage.finishCheckout(); Assert.assertTrue(cartPage.getCheckoutCompleteText().contains("Thank you")); }
    @Test public void cart06_cartCountAfterAddingTwoFromInventory() { inventoryPage.addBackpackToCart(); inventoryPage.addBikeLightToCart(); inventoryPage.openCart(); Assert.assertEquals(cartPage.getCartItemCount(), 2); }
    @Test public void cart07_checkoutWithoutItemsStillNavigatesStepOne() { inventoryPage.openCart(); cartPage.checkout(); Assert.assertTrue(cartPage.getCurrentUrl().contains("checkout-step-one")); }
    @Test public void cart08_checkoutInfoAcceptsData() { addItemAndOpenCart(); cartPage.checkout(); cartPage.enterCheckoutInfo("A", "B", "12345"); Assert.assertTrue(cartPage.getCurrentUrl().contains("checkout-step-two")); }
    @Test public void cart09_finishCheckoutUrlContainsComplete() { addItemAndOpenCart(); cartPage.checkout(); cartPage.enterCheckoutInfo("T", "U", "30301"); cartPage.finishCheckout(); Assert.assertTrue(cartPage.getCurrentUrl().contains("checkout-complete")); }
    @Test public void cart10_inventoryToCartNavigationWorks() { inventoryPage.openCart(); Assert.assertTrue(cartPage.getCurrentUrl().contains("cart")); }
}
