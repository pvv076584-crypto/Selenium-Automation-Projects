package tEStNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGMOUSEHOVERandSELECT {


	    WebDriver driver;
	    String baseurl = "https://www.ebay.com";

	    @BeforeMethod
	    public void setup() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get(baseurl);
	    }

	    @Test
	    public void mouseHoverExample() {

	        // Hover over "Electronics"
	        Actions act = new Actions(driver);
	        act.moveToElement(driver.findElement(By.linkText("Electronics"))).perform();

	        // Click after hover
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Headphones"))).click();
	    }
	}

