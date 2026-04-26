package example.Pages;

import example.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ResultsPage {
    private WebDriver driver;
    private WaitUtils wait;

    public ResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // --- Question 3 Methods ---

    // Method to select brand filter using text
    public void selectBrand(String brandName) {
        // Wait until the brand span is clickable, then click it
        wait.waitForElementClickable(By.xpath("//div[@id='brandsRefinements']//span[text()='" + brandName + "']")).click();
    }

    // Method to select 4 stars rating by its ID
    public void selectFourStarsAndAbove() {
        // Wait and click using the specific ID for 4 stars
        wait.waitForElementClickable(By.id("p_72/1248879011")).click();
    }

    // Method to open the first product in a new window using Control key
    public void clickFirstProduct() {
        // Find the first product link
        WebElement product = wait.waitForElementClickable(By.xpath("(//a[contains(@class, 'a-link-normal s-line-clamp-2')])[1]"));

        // Using Keys.CONTROL to force open in a new tab
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).click(product).keyUp(Keys.CONTROL).build().perform();
    }

    // --- Question 5 Methods ---

    // Method to sort results from High to Low using the dropdown
    public void sortHighToLow() {
        // Wait for the select element to be visible
        WebElement sortDropdown = wait.waitForElementVisible(By.id("s-result-sort-select"));

        // Use Select class to choose option by visible text
        Select sortSelect = new Select(sortDropdown);
        sortSelect.selectByVisibleText("Price: High to Low");
    }

    // Helper method to scroll to a specific element using JavaScript
    private void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Helper method to check if the product card has an active Add to Cart button
    private boolean hasAddToCartButton(WebElement card) {
        // Returns true if any of the two common name attributes are found
        return card.findElements(By.name("submit.addToCart")).size() > 0 ||
                card.findElements(By.name("submit.add-to-cart")).size() > 0;
    }

    // Main method to find a valid product based on its order (e.g., 2nd valid product)
    public String addProductByOrder(int targetOrder) {
        // Wait for all search result containers to appear
        List<WebElement> cards = wait.waitForAllElements(By.xpath("//div[@data-component-type='s-search-result']"));

        int validFound = 0;

        for (WebElement card : cards) {
            // Scroll to the card so it's loaded in the DOM
            scrollToElement(card);

            // If card is valid (has a button), increment the counter
            if (hasAddToCartButton(card)) {
                validFound++;

                // If this is the specific order we want
                if (validFound == targetOrder) {
                    // Capture product title
                    String name = card.findElement(By.tagName("h2")).getText();

                    // Click the correct button based on which name attribute exists
                    if (card.findElements(By.name("submit.addToCart")).size() > 0) {
                        card.findElement(By.name("submit.addToCart")).click();
                    } else {
                        card.findElement(By.name("submit.add-to-cart")).click();
                    }
                    return name;
                }
            }
        }
        return "Product Not Found";
    }
}