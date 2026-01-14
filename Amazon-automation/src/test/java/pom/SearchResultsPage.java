package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class SearchResultsPage {

    WebDriver driver;
    Actions act;
    SoftAssert softAssert = new SoftAssert();
    WebDriverWait wait;
   
    @FindBy(css = "a[class*=\"   nav-progressive-attribute\"]")
    private WebElement accountList;
   
    @FindBy(xpath = "//a[@class='nav-action-signin-button']")
    private WebElement signInBtn;

    @FindBy(xpath = "//input[@type='email']")
    private WebElement number;
   
    @FindBy(xpath= "//input[@type='submit']")
    private WebElement continueBtn;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement password;

    @FindBy(css = "input[id='signInSubmit']")
    private WebElement signInSubmit;
    
    @FindBy (xpath ="//div[@id=\"nav-flyout-searchAjax\"]//div[@id=\"sac-suggestion-row-3\"]")
	private WebElement  mobile ;
	
	@FindBy (xpath ="(//div[@role=\"listitem\"]//span[@class=\"a-declarative\"])[4]")
	private WebElement  search;
   
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        PageFactory.initElements(driver, this);
        act = new Actions(driver);
    }

    // Actions
    public void hoverOnAccountList() {
        act.moveToElement(accountList).perform();

        softAssert.assertTrue(accountList.isDisplayed(),
                "Account & Lists not displayed");
    }

    public void clickSignIn() {
        signInBtn.click();
    }

    public void enterEmail(String userEmail) {
        number.sendKeys(userEmail);
    }

    public void clickContinue() {
        continueBtn.click();
        Assert.assertTrue(continueBtn.isEnabled());
    }

    public void enterPassword(String userPassword) {
        password.sendKeys(userPassword);
    }

    public void clickSignInSubmit() {
        signInSubmit.click();
        Assert.assertTrue(signInBtn.isEnabled(),
                "Sign in button not enabled");
    }
    public void clickToMobile()
	   {
		   wait.until(ExpectedConditions.visibilityOf(mobile));
		   Assert.assertTrue(mobile.isDisplayed(),"Mobile suggestion not visible");
		   this.mobile.click();
		}
	   
	   public void clickTosearch()
	   {
		   wait.until(ExpectedConditions.visibilityOf(search));
		   Assert.assertTrue(search.isDisplayed(), "Search result not visible");
		   this.search.click();
		}
}
