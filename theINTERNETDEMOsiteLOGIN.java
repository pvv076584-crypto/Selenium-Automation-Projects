package smalletter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class theINTERNETDEMOsiteLOGIN {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// Launch Chrome Browser
				WebDriver driver = new ChromeDriver();

				// Open Website
				driver.get("https://the-internet.herokuapp.com/login");

				// Maximize Browser
				driver.manage().window().maximize();

				// Enter Username
				driver.findElement(By.id("username")).sendKeys("tomsmith");
				Thread.sleep(2000);
				// Enter Password
				driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");

				// Click Login Button
				driver.findElement(By.cssSelector("button[type='submit']")).click();

				// Print Success Message
				System.out.println("Login Completed");

				// Close Browser
				// driver.quit();
			}
		}
		
	
