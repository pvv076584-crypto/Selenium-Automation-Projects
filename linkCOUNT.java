package smalletter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class linkCOUNT {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();

		List<WebElement> linkdetails = driver.findElements(By.tagName("a"));
		System.out.println("total no of links=" + linkdetails.size());
	}

}
