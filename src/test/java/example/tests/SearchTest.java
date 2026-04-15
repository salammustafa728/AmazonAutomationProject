package example.tests;

import example.Pages.HomePage;
import example.Pages.ProductPage;
import example.Pages.ResultsPage;
import example.Pages.CartPage;
import example.base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class SearchTest extends BaseTest {

    @Test
    public void solveQ1AndQ2() {
        // 1. Initialize Page Objects and Wait
        HomePage homePage = new HomePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // 1. Handle potential address pop-up immediately after page load
        homePage.handleAddressPopUp();

        // --- Question 1: Basic Navigation & Validation ---

        // 2. Wait until the Page Title actually contains "Amazon"
        // This solves the issue where getTitle() returns an empty string during initial loading
        wait.until(ExpectedConditions.titleContains("Amazon"));

        // 3. Capture and verify the page title
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("Amazon"), "Title validation failed! Page title was not loaded correctly.");

        // 4. Check logo visibility using the HomePage method
        Assert.assertTrue(homePage.checkLogo(), "Logo is not visible on the homepage!");

        // 5. Print the current URL for documentation
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // --- Question 2: Search Functionality ---

        // 6. Search for 'Laptop' using the HomePage method
        homePage.enterSearchText("Laptop");

        // 7. Wait and verify the results page title contains the search keyword
        wait.until(ExpectedConditions.titleContains("Laptop"));
        Assert.assertTrue(driver.getTitle().contains("Laptop"), "Search title validation failed after searching for 'Laptop'!");
    }

    @Test
    public void solveQuestion3And4() {
        HomePage homePage = new HomePage(driver);
        ResultsPage resultsPage = new ResultsPage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        homePage.handleAddressPopUp();
        // --- Question 3: Filters & Window Handling ---
        // 1. Search for Headphones
        homePage.enterSearchText("Headphones");

        // 2. Apply Brand and Rating filters
        resultsPage.selectBrand("Sony");
        resultsPage.selectFourStarsAndAbove();

        // 3. Save original window handle and click first product
        String originalWindow = driver.getWindowHandle();
        resultsPage.clickFirstProduct();

        // 4. Wait for new window and switch to it
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String window : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(window)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // 5. Verify product title in the new tab
        String actualTitle = productPage.getProductTitle();
        Assert.assertNotNull(actualTitle, "Product title is null!");
        System.out.println("Verified Product Title: " + actualTitle);

        // --- Question 4: Add to Cart & Validation ---
        // 1. Add product to cart using ProductPage method
        productPage.addToCart();

        // 2. Navigate to cart page using ProductPage method (Handle side panel)
        productPage.goToCartPage();

        // 3. Verify the product is present in the cart using CartPage method
        String cartTitle = cartPage.getCartItemTitle();
        Assert.assertTrue(cartTitle.toLowerCase().contains("sony"), "Item not found in cart!");
        System.out.println("Q4 Verified: Item added to cart successfully.");
    }
}