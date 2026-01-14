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
import org.testng.asserts.SoftAssert;

public class AddToCard {
	
	 WebDriver driver;
	 Actions act;
	 JavascriptExecutor js;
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
	    
	@FindBy (css="#twotabsearchtextbox")
	private WebElement searchBtn;
	
	@FindBy(xpath ="//input[@id='nav-search-submit-button']")
	private WebElement Search;
	
	@FindBy(xpath="//div[@data-index=\"6\"]")
	private WebElement FaceWash;
	
	@FindBy(xpath="//input[@name='submit.addToCart']")
	private WebElement AddToCardView;
	
	@FindBy(xpath="//a[@id='nav-cart']")
	private WebElement AddToCart;
	
	public AddToCard (WebDriver driver)
	{
		 this.driver = driver;
	     PageFactory.initElements(driver,this);
	     act = new Actions(driver);
	     js = (JavascriptExecutor) driver;
	    this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    
	} 
	  public void hoverOnAccountList() {
	    act.moveToElement(accountList).perform();

	     softAssert.assertTrue(accountList.isDisplayed(),"Account & Lists not displayed");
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
	public void sendTextToSearch(String SearchData) {
		this.searchBtn.sendKeys(SearchData);
		
		 Assert.assertEquals(searchBtn.getAttribute("value"), searchBtn, "Search text not entered correctly!");
	}
	public void clickSearchButton() {
		Search.click();
	}
	public void FaceWashClick() {
		FaceWash.click();
		Assert.assertTrue(FaceWash.isDisplayed(), "FaceWash element is not displayed after search");
		 List<String> windows = new ArrayList<>(driver.getWindowHandles());
	        driver.switchTo().window(windows.get(1));
	}
	public void AddToViewClick() {
		js.executeScript("window.scrollBy(0,6000)");
		wait.until(ExpectedConditions.elementToBeClickable(AddToCardView)).click();
		Assert.assertTrue(AddToCardView.isDisplayed(), "Cart button is not displayed after adding product");
		
		
	}
	public void AddToCartClick() {
		AddToCart.click();
		Assert.assertTrue(AddToCart.getText().contains("Cart"), "Cart page not loaded properly");
		
	}	
	
}

//
//public void sendTextTosearch(String SearchData) {
//	this.searchBtn.sendKeys(SearchData);
//	Search.click();
//	FaceWash.click();
//	AddToCardView.click();
//	AddToCard.click();
//	
//}