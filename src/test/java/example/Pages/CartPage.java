package example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Navigates back to the top of the page and opens the cart
     * Uses the Keyboard HOME key to ensure the cart icon is clickable
     */
    public void openCart() {
        // Press HOME key to scroll up
        driver.findElement(By.tagName("body")).sendKeys(Keys.HOME);

        // Click the cart icon
        driver.findElement(By.id("nav-cart")).click();
    }

    /**
     * Captures the product title from the cart for validation
     * @return The text of the product title in the cart
     */
    public String getCartItemTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("sc-item-product-title-cont")));
        return driver.findElement(By.className("sc-item-product-title-cont")).getText();
    }
}