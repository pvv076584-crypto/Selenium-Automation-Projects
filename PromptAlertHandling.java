package xPATH;

/*opening the page, typing "Selenium Testing" into the popup box,
  clicking OK to close it, and printing the result*/

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
//handling a JavaScript popup using your usual Java + Selenium setup.

public class PromptAlertHandling {

	public static void main(String[] args) throws InterruptedException {
		// to handle pop as to enter input text in the alert popup 

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

		Thread.sleep(3000);

		Alert a = driver.switchTo().alert();

		System.out.println(a.getText());

		a.sendKeys("Selenium Testing");

		Thread.sleep(2000);
		a.accept();

		System.out.println(driver.findElement(By.id("result")).getText());

		//driver.quit();
	}

}
