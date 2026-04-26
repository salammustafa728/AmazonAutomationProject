package example.utils;

import example.base.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).getDriver();

        if (driver != null) {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = result.getName() + "_" + System.currentTimeMillis() + ".png";
            try {
                File folder = new File("screenshots");
                if (!folder.exists()) { folder.mkdir(); }

                FileUtils.copyFile(srcFile, new File("screenshots/" + fileName));
                System.out.println("Screenshot saved: " + fileName);
            } catch (IOException e) {
                System.err.println("Could not save screenshot: " + e.getMessage());
            }
        }
    }
}
