package core;


import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {
	
	public static void captureScreenshot(WebDriver driver, String scanarioName) throws IOException { 
		for(int i=1;i<6;i++)
		{ String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
		TakesScreenshot t =(TakesScreenshot) driver; 
		File src =t.getScreenshotAs(OutputType.FILE);
		File dest = new File("D:\\Velocity Class\\Screenshot\\Image"+ timestamp +".jpeg");
		FileHandler.copy(src, dest);
		}
		
	}

}
