package tEStNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGCOPYPASTE {

	WebDriver driver;
    String url = "https://demoqa.com/text-box";
    
    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    @Test
    public void copyPasteTest() throws InterruptedException {
    	
    	// Enter text in first field
        WebElement fullname = driver.findElement(By.id("userName"));
        fullname.sendKeys("Nandhana");

        // Copy the text (Ctrl + A then Ctrl + C)
        fullname.sendKeys(Keys.CONTROL + "a");
        fullname.sendKeys(Keys.CONTROL + "c");

        // Paste into second field
        WebElement email = driver.findElement(By.id("userEmail"));
        email.click();
        email.sendKeys(Keys.CONTROL + "v");
    }
}





  /*  invocationCount = 3: Runs the same test 3 times—useful when
   checking if a page or button behaves consistently across
    multiple runs  
    
    
    enabled = false: Turns a test off temporarily 
    (like a broken or unfinished test) without deleting your 
    code, so the rest of your automation suite still runs
     smoothly. */

    