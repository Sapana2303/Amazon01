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
   

	public class SignInPage {

	    private WebDriver driver;
	    private Actions act;
	    private WebDriverWait wait;
	    
	    @FindBy(css = "a[class*=\"   nav-progressive-attribute\"]")
	    private WebElement accountList;
	   
	    @FindBy(xpath = "//a[@class='nav-action-signin-button']")
	    private WebElement signInBtn;

	    @FindBy(xpath = "//input[@type='email']")
	    private WebElement number;
	   
	    @FindBy(xpath= "//input[@class=\"a-button-input\"]")
	    private WebElement continueBtn;

	    @FindBy(xpath = "//input[@type='password']")
	    private WebElement password;

	    @FindBy(css = "input[id='signInSubmit']")
	    private WebElement signInSubmit;
      

	  
	    public SignInPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        act = new Actions(driver);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	   public void hoverOnAccountList() {
		    wait.until(ExpectedConditions.visibilityOf(accountList));
		    act.moveToElement(accountList).perform();
		    Assert.assertTrue(accountList.isDisplayed(),
		            "Account & Lists not displayed");
		}


	    public void clickSignIn() {
	        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();
	        Assert.assertTrue(number.isDisplayed(),
	                "number  page not displayed");
	        }

	    public void enterNumber(String usernumber) {
	        wait.until(ExpectedConditions.visibilityOf(number)).sendKeys(usernumber);
	    }

	    public void clickContinue() {
	        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
	        wait.until(ExpectedConditions.visibilityOf(password));
	        Assert.assertTrue(password.isDisplayed(),
	                "Password page not displayed");
	    }


	    public void enterPassword(String userPassword) {
	        wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(userPassword);
	        Assert.assertTrue(signInSubmit.isDisplayed(),
	                "Sign In submit button not displayed");
    	 }

	    public void clickSignInSubmit() {
	        wait.until(ExpectedConditions.elementToBeClickable(signInSubmit)).click();
	    }
	    
	    public void verifySuccessfulLogin() {
	        wait.until(ExpectedConditions.visibilityOf(accountList));
	        Assert.assertTrue(accountList.isDisplayed(),
	                "Login unsuccessful");
	    }
	  
	} 


