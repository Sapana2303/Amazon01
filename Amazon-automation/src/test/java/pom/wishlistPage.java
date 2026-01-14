package pom;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class wishlistPage {
	
	WebDriver driver;
	Actions act;
	WebDriverWait wait;
    SoftAssert softAssert = new SoftAssert();
	   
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
	
       @FindBy (id="twotabsearchtextbox")
       private WebElement searchBox;
   
       @FindBy (id="nav-search-submit-button")
       private WebElement searchBtn;
    
       @FindBy (css=".s-image")
       private WebElement firstProduct;
   
       @FindBy (xpath="//input[@aria-label=\"Add to Wish List\"]")
       private WebElement addToWishlist;
   
      @FindBy (xpath="//a[text()='View Your List']")
      private WebElement viewwishlist;
    
    public wishlistPage(WebDriver driver) {
	     this.driver=driver;
	     this.act=new Actions(driver);
	     this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	   PageFactory.initElements(driver, this);   
   }
   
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
   public void sendToSearchBox(String name) {
	    Assert.assertTrue(
	        wait.until(ExpectedConditions.visibilityOf(searchBox)).isDisplayed(),
	        "Search box is not visible"
	    );
	    searchBox.sendKeys(name);
	}

	public void clickTosearchBtn() {
	    Assert.assertTrue(
	        wait.until(ExpectedConditions.elementToBeClickable(searchBtn)).isEnabled(),
	        "Search button is not clickable"
	    );
	    searchBtn.click();
	}

	public void clickTofirstProduct() {
	    Assert.assertTrue(
	        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).isDisplayed(),
	        "First product is not displayed"
	    );
	    firstProduct.click();
	    List<String> addr1  = new ArrayList<String>(  driver.getWindowHandles()  );
		driver.switchTo().window(addr1.get(1));
	}

	
		public void addtowishlist() {
		    WebElement wishBtn = wait.until(ExpectedConditions.elementToBeClickable(addToWishlist));
		    Assert.assertTrue(wishBtn.isDisplayed(), "Add to Wishlist button not visible");
		    wishBtn.click();
		}


	public void clickTowishlist() {
		viewwishlist.click();

	}

  

}
