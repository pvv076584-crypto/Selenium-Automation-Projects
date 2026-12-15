package xPATH;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ORANGEhrmLOGINandSAVEautomation {

	public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1. Open OrangeHRM login page and log in
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);
        
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        username.sendKeys("Admin");

        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(2000);
        
        // 2. Open Buzz module
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Buzz']"))).click();
        Thread.sleep(2000);
        
        // 3. Enter text in "What's on your mind?" and click Post
        WebElement postBox = wait.until(
        	    ExpectedConditions.elementToBeClickable(By.xpath("//textarea[contains(@class,'oxd-buzz-post-input')]"))
        	);
        	postBox.click();
        	Thread.sleep(1000);
        	
        postBox.sendKeys("vishnu kasargod india");
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);
        // Optional: keep browser open to check result, or call driver.quit();

	}

}
