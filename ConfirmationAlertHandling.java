package xPATH;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmationAlertHandling {

	public static void main(String[] args)throws InterruptedException {
 
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		Thread.sleep(3000);

		Alert a = driver.switchTo().alert();

		System.out.println(a.getText());

		a.dismiss();  //to click the cancel button
		//a.accept();  to click the OK button

		System.out.println(driver.findElement(By.id("result")).getText());
		// System.out.println(driver.findElement(By.xpath("//*[@id=\"result\"]")).getText());

		// driver.quit();
	}

}
