package example.Pages;

import example.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage{
    private WebDriver driver;
    private WaitUtils wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Method to handle address pop-up
    public void handleAddressPopUp() {
        try {
            // We use our custom wait class here to keep the code clean
            // It does exactly what your old code did but in one line
            wait.waitForElementClickable(By.cssSelector("input[data-action-type='DISMISS']")).click();
        } catch (Exception e) {
            // This is your same logic: if it fails, just print and continue
            System.out.println("Popup not found or already dismissed");
        }
    }

    // Method to check if logo is displayed
    public boolean checkLogo() {
        // Wait and check visibility in one line
        return wait.waitForElementVisible(By.id("nav-logo-sprites")).isDisplayed();
    }

    // Method to enter search text and submit
    public void enterSearchText(String text) {
        // Ensure you are using 'this.wait'
        WebElement searchBox = this.wait.waitForElementClickable(By.id("twotabsearchtextbox"));
        searchBox.clear();
        searchBox.sendKeys(text);
        searchBox.submit();
    }
}
