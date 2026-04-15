package example.base;

import example.utils.CustomProp;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;


public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        String url = CustomProp.getProp("url");

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    public void takePageScreenshot(String imageName) throws IOException {
        // 1. Create the screenshots folder if it doesn't exist
        File directory = new File("screenshots");
        if (!directory.exists()) {
            directory.mkdir();
        }

        String nameImage = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + imageName + ".png";

        // 3. Capture and save the file
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFile, new File(nameImage));
        System.out.println("Screenshot saved at: " + nameImage);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
