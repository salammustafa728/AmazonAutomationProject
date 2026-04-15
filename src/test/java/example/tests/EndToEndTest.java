package example.tests;
import example.Pages.CartPage;
import example.Pages.HomePage;
import example.Pages.ResultsPage;
import example.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;

public class EndToEndTest extends BaseTest {

    @Test
    public void solveQuestion5() throws IOException {
        HomePage homePage = new HomePage(driver);
        ResultsPage resultsPage = new ResultsPage(driver);
        CartPage cartPage = new CartPage(driver);
        homePage.handleAddressPopUp();

        // 1. Search & Sort
        homePage.enterSearchText("Smartphone");
        resultsPage.sortHighToLow();

        // 2. Use the findAndAddSecondValidSmartphone Method to scroll and add
        String expectedName = resultsPage.findAndAddSecondValidSmartphone();
        takePageScreenshot("Smartphone_Added");

        // 3. Go to Cart using the Page Object
        cartPage.openCart();

        // 4. Final Assertion
        String actualName = cartPage.getCartItemTitle();
        Assert.assertTrue(actualName.contains(expectedName.substring(0, 15)), "Name mismatch in cart!");

        takePageScreenshot("E2E_Final_Success");
    }
}
