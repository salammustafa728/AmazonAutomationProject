package example.Pages;

import example.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;
    private WaitUtils wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    /**
     * Navigates back to the top of the page and opens the cart
     * Uses the Keyboard HOME key to ensure the cart icon is clickable
     */
    public void openCart() {
        // Press HOME key to scroll up
        driver.findElement(By.tagName("body")).sendKeys(Keys.HOME);

        // Wait until the cart icon is clickable, then click it
        wait.waitForElementClickable(By.id("nav-cart")).click();
    }

    /**
     * Captures the product title from the cart for validation
     * @return The text of the product title in the cart
     */
    public String getCartItemTitle() {
        // Wait for the title container to be visible, then get its text
        return wait.waitForElementVisible(By.className("sc-item-product-title-cont")).getText();
    }
}