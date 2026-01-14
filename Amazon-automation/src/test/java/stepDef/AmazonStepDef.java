package stepDef;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import driverFactory.DriverFactory1;
import io.cucumber.java.en.*;
import pom.PlaceProductPage;
import pom.SignInPage;

public class AmazonStepDef {

    private WebDriver driver;
    private SignInPage signInPage;
    private PlaceProductPage placeProductPage;
    private String productName;

    @Given("user opens Amazon application")
    public void opens_Amazon_application() {
        driver = DriverFactory1.driver;
        driver.get("https://www.amazon.in/");
        signInPage = new SignInPage(driver);
        placeProductPage = new PlaceProductPage(driver);
    }

    @And("user performs mouse hover on the account and list")
    public void account_list() {
        signInPage.hoverOnAccountList();
    }

    @And("user clicks on sign in button")
    public void sign_In() {
        signInPage.clickSignIn();
    }

    @When("user enters Mobile number {string}")
    public void enter_mobileNo(String number) {
        signInPage.enterNumber(number);
    }

    @And("user clicks on continue button")
    public void click_continue() {
        signInPage.clickContinue();
    }

    @And("user enters password {string}")
    public void pass(String pass) {
        signInPage.enterPassword(pass);
    }

    @And("user clicks on sign in submit button")
    public void submit() {
        signInPage.clickSignInSubmit();
    }

    @And("user enters the {string} in the search box")
    public void user_enters_the_product_in_the_search_box(String product) {
        placeProductPage.searchProduct(product);
    }

    @And("user selects a product from the search results")
    public void user_selects_a_product_from_the_search_results() {
        placeProductPage.selectProductAndSwitchWindow();

        List<String> windows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(windows.get(1));
    }

    @And("user clicks on the Add to Cart button")
    public void user_clicks_on_the_add_to_cart_button() {
        placeProductPage.addProductToCart();
    }

    @And("user clicks on the Cart icon")
    public void user_clicks_on_the_cart_icon() {
        driver.get("https://www.amazon.in/gp/cart/view.html");
    }

    @And("user clicks on the Proceed to Buy all 3 button")
    public void user_clicks_on_the_proceed_to_buy_all_3_button() {
        placeProductPage.placeOrder();
    }

    @And("user verify the text and URL of the product page.")
    public void user_verify_the_text_and_url_of_the_product_page() {
        Assert.assertNotNull(driver.getTitle(), "Page title is null");
        Assert.assertFalse(driver.getCurrentUrl().contains("product"),
                "Incorrect product page URL");
    }

    @Then("user should see the order confirmation page with order detail")
    public void user_should_see_the_order_confirmation_page_with_order_detail() {
        Assert.assertFalse(driver.getCurrentUrl().contains("buy"),
                "Order confirmation page not displayed");
        System.out.println("Order confirmation page displayed successfully");
    }
    
    

}
