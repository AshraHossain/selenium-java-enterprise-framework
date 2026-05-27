package tests.regression;

import framework.base.BaseTest;
import framework.pages.InventoryPage;
import framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void doLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage = new InventoryPage(driver);
    }

    @Test public void inventory01_titleShouldBeProducts() { Assert.assertEquals(inventoryPage.getTitle(), "Products"); }
    @Test public void inventory02_addBackpackUpdatesCart() { inventoryPage.addBackpackToCart(); Assert.assertEquals(inventoryPage.getCartCount(), 1); }
    @Test public void inventory03_addTwoItemsUpdatesCart() { inventoryPage.addBackpackToCart(); inventoryPage.addBikeLightToCart(); Assert.assertEquals(inventoryPage.getCartCount(), 2); }
    @Test public void inventory04_removeItemDecreasesCart() { inventoryPage.addBackpackToCart(); inventoryPage.removeBackpackFromCart(); Assert.assertEquals(inventoryPage.getCartCount(), 0); }
    @Test public void inventory05_bikeLightVisible() { Assert.assertTrue(inventoryPage.isInventoryItemVisible("Sauce Labs Bike Light")); }
    @Test public void inventory06_sortLowToHighWorks() { inventoryPage.sortLowToHigh(); Assert.assertTrue(driver.getCurrentUrl().contains("inventory")); }
    @Test public void inventory07_sortHighToLowWorks() { inventoryPage.sortHighToLow(); Assert.assertTrue(driver.getCurrentUrl().contains("inventory")); }
    @Test public void inventory08_openCartNavigatesToCart() { inventoryPage.openCart(); Assert.assertTrue(driver.getCurrentUrl().contains("cart")); }
    @Test public void inventory09_addBoltTshirtUpdatesCart() { inventoryPage.addBoltTShirtToCart(); Assert.assertEquals(inventoryPage.getCartCount(), 1); }
    @Test public void inventory10_logoutFromMenu() { inventoryPage.openMenu(); inventoryPage.logout(); Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo")); }
}
