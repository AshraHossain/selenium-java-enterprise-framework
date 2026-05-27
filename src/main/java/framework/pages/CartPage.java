package framework.pages;

import framework.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private final WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isItemInCart(String name) {
        WaitUtil.waitForUrlContains("cart");
        return !driver.findElements(By.xpath("//div[@class='inventory_item_name' and text()='" + name + "']")).isEmpty();
    }

    public int getCartItemCount() {
        WaitUtil.waitForUrlContains("cart");
        return driver.findElements(By.className("cart_item")).size();
    }

    public void removeBackpack() { WaitUtil.clickWithFallback(By.id("remove-sauce-labs-backpack")); }
    public void checkout() { WaitUtil.clickWithFallback(By.id("checkout")); }

    public void enterCheckoutInfo(String first, String last, String postal) {
        WaitUtil.waitForUrlContains("checkout-step-one");
        WaitUtil.waitForVisibility(By.id("first-name")).sendKeys(first);
        WaitUtil.waitForVisibility(By.id("last-name")).sendKeys(last);
        WaitUtil.waitForVisibility(By.id("postal-code")).sendKeys(postal);
        WaitUtil.clickWithFallback(By.id("continue"));
        WaitUtil.waitForUrlContains("checkout-step-two");
    }

    public void finishCheckout() { WaitUtil.clickWithFallback(By.id("finish")); }
    public String getCheckoutCompleteText() { return WaitUtil.waitForVisibility(By.className("complete-header")).getText(); }
    public String getCurrentUrl() { return driver.getCurrentUrl(); }
}
