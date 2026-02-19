package demo.screenshots;

import java.time.Duration;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;import org.openqa.selenium.Capabilities;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
 
public class desieredCapabilities_ChromeOptions {
@Test
 
	public void desiredCapabilities() {
	  ChromeOptions options = new ChromeOptions();
	  options.addArguments("--start-maximized");
	  options.setAcceptInsecureCerts(true);
	              
	  
	  
	  WebDriver driver= new ChromeDriver(options);
	  try {
		  driver.get("https://the-internet-herokuapp.com/");
		  Capabilities caps =((HasCapabilities)driver).getCapabilities();
		  System.out.println("Browser: " + caps.getBrowserName());
		  System.out.println("Browser Version: " + caps.getBrowserVersion());
		  System.out.println("Platform: " + caps.getPlatformName());
		  
		  
	  }finally {
		  driver.quit();
	  }
  }
}

