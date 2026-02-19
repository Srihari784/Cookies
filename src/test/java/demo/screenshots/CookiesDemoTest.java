package demo.screenshots;

import java.time.Duration;
import java.util.Set;
 
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
 
public class CookiesDemoTest {
    private WebDriver driver;
 
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        // Start with a clean cookie jar (optional)
        driver.manage().deleteAllCookies();
    }
 
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
 
    @Test
    public void addAndDeleteCookies_demo() {
        driver.get("https://the-internet.herokuapp.com/");
 
        Cookie myCookie = new Cookie("trainerCookie", "Srihari123");
        driver.manage().addCookie(myCookie);
 
        Cookie fetched = driver.manage().getCookieNamed("trainerCookie");
        Assert.assertNotNull(fetched, "Cookie was not added");
        Assert.assertEquals(fetched.getValue(), "Srihari123", "Cookie value mismatch");
        System.out.println("Added cookie: " + fetched.getName() + " = " + fetched.getValue());
 
        Set<Cookie> all = driver.manage().getCookies();
        System.out.println("Total cookies now: " + all.size());
        for (Cookie c : all) {
            System.out.println("Cookie -> " + c.getName() + " = " + c.getValue());
        }
 
        driver.manage().deleteCookieNamed("trainerCookie");
        Cookie afterDelete = driver.manage().getCookieNamed("trainerCookie");
        Assert.assertNull(afterDelete, "Cookie was NOT deleted");
        System.out.println("Deleted cookie trainerCookie");
 
        driver.manage().deleteAllCookies();
        Assert.assertTrue(driver.manage().getCookies().isEmpty(), "Not all cookies were deleted");
    }
}
 