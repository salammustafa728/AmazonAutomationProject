package example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class WaitUtils {
    // 1. Rename this to 'myWait' to avoid any confusion with local variables
    private WebDriverWait myWait;

    public WaitUtils(WebDriver driver) {
        // 2. Initialize it properly
        this.myWait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public WebElement waitForElementClickable(By locator) {
        // This is your line 21. Using 'myWait' prevents the NullPointer error.
        return myWait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForElementVisible(By locator) {
        return myWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public List<WebElement> waitForAllElements(By locator) {
        return myWait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    public void waitForWindowCount(int expectedNumberOfWindows) {
        myWait.until(ExpectedConditions.numberOfWindowsToBe(expectedNumberOfWindows));
    }

}