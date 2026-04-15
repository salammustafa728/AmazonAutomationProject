package example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Question 4 Methods (Optional but good for completeness) ---

    /**
     * Clicks the Add to Cart button on the individual product page
     */
    public void addToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
        driver.findElement(By.id("add-to-cart-button")).click();
    }

    /**
     * Navigates to the cart page either via the side panel or the main cart icon
     */
    public void goToCartPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            // Check for the "Go to Cart" button in the side panel
            wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Go to Cart")));
            driver.findElement(By.partialLinkText("Go to Cart")).click();
        } catch (Exception e) {
            // Fallback: Click the main cart icon if the side panel is not displayed
            driver.findElement(By.id("nav-cart")).click();
        }
    }

    // --- Question 3 Method (Validation) ---

    /**
     * Gets the product title from the detail page to verify the correct product was opened
     * @return The product title text
     */
    public String getProductTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));
        return driver.findElement(By.id("productTitle")).getText();
    }
}