package example.Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class ResultsPage {
    WebDriver driver;

    public ResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Question 3 Methods ---

    // Method to select brand filter
    public void selectBrand(String brandName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='brandsRefinements']//span[text()='" + brandName + "']")));
        driver.findElement(By.xpath("//div[@id='brandsRefinements']//span[text()='" + brandName + "']")).click();
    }

    // Method to select 4 stars rating
    public void selectFourStarsAndAbove() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("p_72/1248879011")));
        driver.findElement(By.id("p_72/1248879011")).click();
    }

    // Method to open the first product in a new window
    public void clickFirstProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        By firstProduct = By.xpath("(//a[contains(@class, 'a-link-normal s-line-clamp-2')])[1]");
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
        WebElement product = driver.findElement(firstProduct);
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).click(product).keyUp(Keys.CONTROL).build().perform();
    }

    // --- Question 5 Methods ---

    // Method to sort results from High to Low
    public void sortHighToLow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("s-result-sort-select")));
        Select sortSelect = new Select(driver.findElement(By.id("s-result-sort-select")));
        sortSelect.selectByVisibleText("Price: High to Low");
    }

    // Method to find and add the second valid smartphone directly from search results
    public String findAndAddSecondValidSmartphone() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Ensure result items are present
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("div[data-component-type='s-search-result']")));
        //  Get the list of cards
        List<WebElement> productCards = driver.findElements(By.cssSelector("div[data-component-type='s-search-result']"));

        int validCount = 0;
        String capturedName = "";

        for (WebElement card : productCards) {
            // Scroll to each card using JavaScript
            js.executeScript("arguments[0].scrollIntoView(true);", card);

            // Check if current card has an add button using findElements().size() to avoid errors
            if (card.findElements(By.name("submit.addToCart")).size() > 0 || card.findElements(By.name("submit.add-to-cart")).size() > 0) {
                validCount++;

                // If it's the second valid product, capture info and click
                if (validCount == 2) {
                    capturedName = card.findElement(By.cssSelector("a h2")).getText();

                    try {
                        card.findElement(By.name("submit.addToCart")).click();
                    } catch (Exception e) {
                        card.findElement(By.name("submit.add-to-cart")).click();
                    }
                    break;
                }
            }
        }
        return capturedName;
    }
}