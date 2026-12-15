package smalletter;

import java.time.Duration;
/* introduces Java's built-in Duration tool to your file so Java
  understands it and lets you write Duration instead of
   java.time.Duration every time */ 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DROPdownRADIObuttonCHECKboxREGisterandLOGIN {

	public static void main(String[] args)throws InterruptedException {
		WebDriver driver = new ChromeDriver();

		// Window maximize & wait
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 /* If an element isn't there right away, keep looking for up to 10
  seconds before giving up." (And if it appears in 1 second, it 
  moves on right away.) */
		
		String name = "vishnu";
		String email = "vishnu" + System.currentTimeMillis() + "@gmail.com";
		String password = "Password123!";

		// 1. Open page + CSS exact (=), starts-with (^=), and ends-with ($=)
		driver.get("https://automationexercise.com/login");
		Thread.sleep(1500);

		// CSS exact match (=) and starts-with (^=)
		driver.findElement(By.cssSelector("input[data-qa='signup-name']")).sendKeys(name);
		driver.findElement(By.cssSelector("input[data-qa^='signup-em']")).sendKeys(email);

		// CSS ends-with ($=) on button
		driver.findElement(By.cssSelector("button[data-qa$='signup-button']")).click();
		Thread.sleep(1500);

		// 2. Radio button (CSS exact match) + Password (CSS contains *=)
		driver.findElement(By.cssSelector("input[id='id_gender1']")).click();
		driver.findElement(By.cssSelector("input[id*='asswor']")).sendKeys(password);

		// 3. Dropdowns using Select class
		WebElement dayDropdown = driver.findElement(By.cssSelector("select[id='days']"));
		new Select(dayDropdown).selectByValue("10");

		WebElement monthDropdown = driver.findElement(By.cssSelector("select[id='months']"));
		new Select(monthDropdown).selectByValue("5"); // May

		WebElement yearDropdown = driver.findElement(By.cssSelector("select[id='years']"));
		new Select(yearDropdown).selectByValue("2000");

		// 4. Checkboxes (CSS exact match & XPath)
		driver.findElement(By.cssSelector("input[id='newsletter']")).click();
		driver.findElement(By.xpath("//input[@id='optin']")).click();

		// 5. Address fields (mixing CSS and XPath)
		driver.findElement(By.cssSelector("input[id='first_name']")).sendKeys("Vishnu");
		driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("Kumar");
		driver.findElement(By.cssSelector("input[id='company']")).sendKeys("DemoCorp");
		driver.findElement(By.xpath("//input[@id='address1']")).sendKeys("12 Main Street");
		driver.findElement(By.cssSelector("input[id='address2']")).sendKeys("Apt 4B");

		Select countrySelect = new Select(driver.findElement(By.cssSelector("select[id='country']")));
		countrySelect.selectByVisibleText("India");

		driver.findElement(By.cssSelector("input[id='state']")).sendKeys("Kerala");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Thrissur");
		driver.findElement(By.cssSelector("input[id='zipcode']")).sendKeys("680001");
		driver.findElement(By.xpath("//input[@id='mobile_number']")).sendKeys("9876543210");

		// 6. Submit signup & click Continue (XPath + CSS)
		driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
		Thread.sleep(1500);
		driver.findElement(By.cssSelector("a[data-qa='continue-button']")).click();
		Thread.sleep(1500);

		// 7. Logout and log back in with the newly created account
		driver.findElement(By.xpath("//a[contains(text(),'Logout')]")).click();
		Thread.sleep(1500);

		driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys(email);
		driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys(password);
		driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

		Thread.sleep(2000);
		driver.quit();
	}
}

 /* By ("eyes/finder,searching"): Targets locators/paths on
   the page — used inside driver.findElement(By....) to spot
    an element.

 WebDriver ("remote control"): Targets the browser session (driver) 
  — used to open URLs, maximize, wait, find elements, and quit.

 WebElement (found item control): Targets one specific box, button,
 radio, checkbox, or dropdown on the page — used to 
 type (.sendKeys()), click (.click()), or hand to Select
 
 ChromeDriver (Chrome browser): Targets Google Chrome 
 specifically (new ChromeDriver()) — used to start a real
  Chrome window.
  
  Select (dropdown hand): Targets a <select> dropdown
   element — used to pick an option by value, visible text,
    or index.
  
  

/* None of those 5 runs on its own just because it's imported—they 
  only do anything on the exact line where your code calls them */
	

/* currentTimeMillis() is like a ticking clock that gives only
   numbers (no words). Every time you run your code, the clock 
   moves forward and gives a new huge number, making a fresh 
   email for that run. */




