package xPATH;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleAlertHandling{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

		Thread.sleep(4000);

		Alert a = driver.switchTo().alert();

		System.out.println(a.getText());

		a.accept();

		System.out.println(driver.findElement(By.id("result")).getText());
	}

}


/*Imagine you're taking a 4-second nap (Thread.sleep(4000)),
  and someone shakes your shoulder after 2 seconds to say "wake up,
   stop!"—your sleep got disturbed (interrupted).

So throws InterruptedException just tells Java: 
"If my sleep gets disturbed early, pass that alert up instead
 of making me handle it right here." */
