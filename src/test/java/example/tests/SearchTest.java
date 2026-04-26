package example.tests;

import example.Pages.CartPage;
import example.Pages.HomePage;
import example.Pages.ProductPage;
import example.Pages.ResultsPage;
import example.base.BaseTest;
import example.utils.CustomProp;
import example.utils.WaitUtils;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {


    @Test(groups = {"Smoke"}, description = "Q1: Validate Amazon Title and Logo")
    public void testQuestion1() {
        HomePage homePage = new HomePage(driver);
        homePage.handleAddressPopUp();
        Assert.assertTrue(driver.getTitle().contains("Amazon"), "Title mismatch!");
        Assert.assertTrue(homePage.checkLogo(), "Logo not displayed!");
    }

    @Test(groups = {"Regression"}, description = "Q2: Search for Laptop")
    public void testQuestion2() {
        HomePage homePage = new HomePage(driver);
        homePage.handleAddressPopUp();
        homePage.enterSearchText(CustomProp.getProp("searchItem1"));
        Assert.assertTrue(driver.getTitle().contains(CustomProp.getProp("searchItem1")));
    }

    @Test(groups = {"Regression"}, description = "Q3: Search Headphones and Open in New Tab")
    public void testQuestion3() {
        HomePage homePage = new HomePage(driver);
        ResultsPage resultsPage = new ResultsPage(driver);
        WaitUtils waitUtils = new WaitUtils(driver);

        // 1. Get Data from Property File
        String item = CustomProp.getProp("searchItem3");
        String brand = CustomProp.getProp("brandName");

        homePage.handleAddressPopUp();
        homePage.enterSearchText(item);

        // 2. Apply Filters
        resultsPage.selectBrand(brand);
        resultsPage.selectFourStarsAndAbove();

        // 3. Proper Window Handling Logic
        String originalWindow = driver.getWindowHandle(); // Save the main window
        resultsPage.clickFirstProduct(); // This opens the new tab

        // 4. Wait until the second window actually exists
        waitUtils.waitForWindowCount(2);

        // 5. Switch to the NEW window (The one that is NOT the original)
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        // 1. Wait for the title of the NEW page to contain "Headphones" or anything specific
        // This ensures the driver is fully ready on the new tab
        waitUtils.waitForElementVisible(By.id("productTitle"));

        // 2. Now capture and print the title
        String newTabTitle = driver.getTitle();
        System.out.println("Switched to window: " + newTabTitle);

        // 3. Assertion
        Assert.assertFalse(newTabTitle.isEmpty(), "New tab title should not be empty!");
    }

    @Test(groups = {"Regression"}, description = "Q4: Add Sony product to cart and verify title")
    public void testQuestion4() {
        // 1. We must run the steps of Q3 first to reach the product page
        testQuestion3();

        // 2. Initialize the needed Page Objects
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);
        String brand = CustomProp.getProp("brandName");

        // 3. Action: Add to cart (Inside ProductPage)
        productPage.addToCart();

        // 4. Action: Go to Cart (Handle the side panel or icon)
        productPage.goToCartPage();

        // 5. Validation: Get the title from the cart and verify it contains the brand
        String cartTitle = cartPage.getCartItemTitle();
        System.out.println("Item in Cart: " + cartTitle);

        Assert.assertTrue(cartTitle.toLowerCase().contains(brand.toLowerCase()),
                "The product in the cart does not match the selected brand: " + brand);
    }
}