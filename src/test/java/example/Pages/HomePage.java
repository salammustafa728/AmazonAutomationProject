package example.Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage{
    WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public void handleAddressPopUp() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            // Locate using CSS selector with attribute
            WebElement dismissBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("input[data-action-type='DISMISS']")
                    )
            );
            dismissBtn.click();
        } catch (Exception e) {
            System.out.println("Popup not found or already dismissed");
        }
    }

    public boolean checkLogo(){
        return driver.findElement(By.id("nav-logo-sprites")).isDisplayed();
    }

    public void enterSearchText(String text){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("twotabsearchtextbox")));
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
        searchBox.clear();
        searchBox.sendKeys(text);
        searchBox.submit();
    }
}
