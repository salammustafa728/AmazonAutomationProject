package example.Pages;

import example.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    private WebDriver driver;
    private WaitUtils wait; // 2. Declare WaitUtils

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver); // 3. Initialize it here
    }

    /**
     * Clicks the Add to Cart button on the individual product page
     */
    public void addToCart() {
        // Use our custom wait instead of creating WebDriverWait
        wait.waitForElementClickable(By.id("add-to-cart-button")).click();
    }

    /**
     * Navigates to the cart page either via the side panel or the main cart icon
     */
    public void goToCartPage() {
        try {
            // Wait and click "Go to Cart" button in the side panel
            wait.waitForElementClickable(By.partialLinkText("Go to Cart")).click();
        } catch (Exception e) {
            // Fallback: Click the main cart icon using driver directly or via wait
            driver.findElement(By.id("nav-cart")).click();
        }
    }

    /**
     * Gets the product title from the detail page
     *
     * @return The product title text
     */
    public String getProductTitle() {
        // Wait for title to be visible, then get text
        return wait.waitForElementVisible(By.id("productTitle")).getText();
    }
}