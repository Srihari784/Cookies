package demo.screenshots;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
 
import static org.openqa.selenium.support.locators.RelativeLocator.with;
 
public class navTabAndSwitchBack {
 
    private WebDriver driver;
    private WebDriverWait wait;
 
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
 
//    @AfterMethod(alwaysRun = true)
//    public void tearDown() throws InterruptedException {
//        if (driver != null) {
//            Thread.sleep(500); // optional brief pause
//            driver.quit();
//        }
//    }
 
    @Test
    public void openNewTabAndSwitchBack() throws InterruptedException {
        
        driver.get("https://the-internet.herokuapp.com/");
        String parent = driver.getWindowHandle();
 
        
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://the-internet.herokuapp.com/login");
 
        System.out.println("Now in the window titled: " + driver.getTitle());
 
      
        WebElement usernameLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("label[for='username']")));
        WebElement passwordLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("label[for='password']")));
 
        WebElement userInp = driver.findElement(with(By.tagName("input")).below(usernameLabel));
        WebElement passInp = driver.findElement(with(By.tagName("input")).below(passwordLabel));
 
        userInp.sendKeys("tomsmith");
        passInp.sendKeys("SuperSecretPassword!");
        passInp.submit();
 
   
        Thread.sleep(1500);
 
        driver.switchTo().window(parent);
        System.out.println("Back to parent title: " + driver.getTitle());
        Thread.sleep(1000);
    }
}