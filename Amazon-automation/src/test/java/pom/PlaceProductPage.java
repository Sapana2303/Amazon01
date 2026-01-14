package pom;

	import java.time.Duration;
	import java.util.ArrayList;
	import java.util.List;

	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;

	public class PlaceProductPage {

	    WebDriver driver;
	    WebDriverWait wait;
	    JavascriptExecutor js;
	    Actions act;

	    @FindBy(xpath = "//a[@data-nav-role='signin']")
	    private WebElement signInLink;

	    @FindBy(id = "ap_email_login")
	    private WebElement email;

	    @FindBy(xpath ="//input[@type='submit']")
	    private WebElement continueBtn;

	    @FindBy(xpath = "//input[@type='password']")
	    private WebElement password;

	    @FindBy(css = "input#signInSubmit")
	    private WebElement signInBtn;

	    @FindBy(css = "#twotabsearchtextbox")
	    private WebElement searchBox;

	    @FindBy(xpath = "//input[@id='nav-search-submit-button']")
	    private WebElement searchBtn;

	    @FindBy(xpath = "(//img[@class='s-image'])[2]")
	    private WebElement product;

	    @FindBy(xpath = "//input[contains(@aria-label,'Add all 3 to Cart')]")
	    private WebElement addToCart;

	    @FindBy(css = "input[class=\"a-button-input\"]")
	    private WebElement placeOrder;


	    public PlaceProductPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        this.js = (JavascriptExecutor) driver;
	        this.act = new Actions(driver);
	        PageFactory.initElements(driver, this);
	    }


	    public void clickSignInLink() {
	        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOf(signInLink)).isDisplayed(),
	                "Sign-in link not visible");
	        signInLink.click();
	    }

	    public void enterEmail(String emailId) {
	        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOf(email)).isDisplayed(),
	                "Email field not visible");
	        email.sendKeys(emailId);
	    }

	    public void clickContinue() {
	        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
	        wait.until(ExpectedConditions.visibilityOf(password));
	        Assert.assertTrue(password.isDisplayed(),
	                "Password page not displayed");
	    }


	    public void enterPassword(String pass) {
	        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOf(password)).isDisplayed(),
	                "Password field not visible");
	        password.sendKeys(pass);
	    }

	    public void clickSignIn() {
	        Assert.assertTrue(wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).isEnabled(),
	                "Sign in button not clickable");
	        signInBtn.click();
	    }

	    public void searchProduct(String productName) {
	        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOf(searchBox)).isDisplayed(),
	                "Search box not visible");
	        searchBox.sendKeys(productName);
	        searchBtn.click();
	    }

	    public void selectProductAndSwitchWindow() {
	        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOf(product)).isDisplayed(),
	                "Product not visible");
	        js.executeScript("arguments[0].scrollIntoView(true);", product);
	        product.click();
	    }

	    public void addProductToCart() {
	        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOf(addToCart)).isDisplayed(),
	                "Add to Cart button not visible");
	        js.executeScript("arguments[0].scrollIntoView(true);", addToCart);
	        addToCart.click();
	    }

	    public void placeOrder() {
	        Assert.assertTrue(wait.until(ExpectedConditions.elementToBeClickable(placeOrder)).isEnabled(),
	                "Place Order button not clickable");
	        placeOrder.click();
	    }

	    public void verifyOrderPage() {
	        Assert.assertTrue(driver.getCurrentUrl().contains("buy"),
	                "User not navigated to order page");
	        Assert.assertNotNull(driver.getTitle(), "Page title is null");
	    }
	}



