package example.tests;

import example.Pages.CartPage;
import example.Pages.HomePage;
import example.Pages.ResultsPage;
import example.base.BaseTest;
import example.utils.CustomProp;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseTest {


    @Test(groups = {"Regression"}, description = "Q5: End to End search, sort, and add 2nd valid product")
    public void solveQuestion5() {
        HomePage homePage = new HomePage(driver);
        ResultsPage resultsPage = new ResultsPage(driver);
        CartPage cartPage = new CartPage(driver);

        // Reading data from properties
        String searchItem = CustomProp.getProp("searchItem2");

        homePage.handleAddressPopUp();

        // 1. Search & Sort
        homePage.enterSearchText(searchItem);
        resultsPage.sortHighToLow();

        String expectedName = resultsPage.addProductByOrder(2);

        // 3. Go to Cart
        cartPage.openCart();

        // 4. Final Assertion
        String actualName = cartPage.getCartItemTitle();

        // We use wait/logic inside Pages now, so test is clean
        Assert.assertTrue(actualName.contains(expectedName.substring(0, 15)), "Name mismatch in cart!");
    }
}
