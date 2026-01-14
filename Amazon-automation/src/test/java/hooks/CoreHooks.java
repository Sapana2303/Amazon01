package hooks;

import org.openqa.selenium.WebDriver;

import driverSetup.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CoreHooks extends DriverFactory {
	
	private WebDriver driver;
	
	@Before
	public void beforescenario() {
	   setup() ;
	   driver=DriverFactory.driver;
	
	}
	
	@After
	public void afterScenario (Scenario  seanario) {
		
		if(seanario.isFailed())
		{
			//screenshot
		}
		tearDown();
	
	}
	}


