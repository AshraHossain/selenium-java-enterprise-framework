package framework.pages;

import framework.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;

    private final By title = By.className("title");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By burgerButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        WaitUtil.waitForUrlContains("inventory");
        WaitUtil.waitForVisibility(title);
    }

    public String getTitle() { return WaitUtil.waitForVisibility(title).getText(); }

    public void addBackpackToCart() {
        WaitUtil.clickWithFallback(By.cssSelector("button[data-test='add-to-cart-sauce-labs-backpack']"));
        WaitUtil.waitForVisibility(By.cssSelector("button[data-test='remove-sauce-labs-backpack']"));
    }

    public void removeBackpackFromCart() {
        WaitUtil.clickWithFallback(By.cssSelector("button[data-test='remove-sauce-labs-backpack']"));
        WaitUtil.waitForVisibility(By.cssSelector("button[data-test='add-to-cart-sauce-labs-backpack']"));
    }

    public void addBikeLightToCart() {
        WaitUtil.clickWithFallback(By.cssSelector("button[data-test='add-to-cart-sauce-labs-bike-light']"));
    }

    public void addBoltTShirtToCart() {
        WaitUtil.clickWithFallback(By.cssSelector("button[data-test='add-to-cart-sauce-labs-bolt-t-shirt']"));
    }

    public int getCartCount() {
        if (driver.findElements(cartBadge).isEmpty()) return 0;
        return Integer.parseInt(WaitUtil.waitForVisibility(cartBadge).getText());
    }

    public void openCart() {
        WaitUtil.clickWithFallback(cartLink);
        try {
            WaitUtil.waitForUrlContains("cart");
        } catch (TimeoutException e) {
            driver.get("https://www.saucedemo.com/cart.html");
            WaitUtil.waitForUrlContains("cart");
        }
    }

    public void openMenu() { WaitUtil.clickWithFallback(burgerButton); }

    public void logout() {
        WaitUtil.waitForVisibility(logoutLink);
        WaitUtil.clickWithFallback(logoutLink);
    }

    public void sortLowToHigh() { WaitUtil.waitForClickable(By.cssSelector("select.product_sort_container")).sendKeys("Price (low to high)"); }
    public void sortHighToLow() { WaitUtil.waitForClickable(By.cssSelector("select.product_sort_container")).sendKeys("Price (high to low)"); }

    public boolean isInventoryItemVisible(String itemName) {
        return !driver.findElements(By.xpath("//div[@class='inventory_item_name' and text()='" + itemName + "']")).isEmpty();
    }
}
