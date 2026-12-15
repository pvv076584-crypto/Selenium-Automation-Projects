package xPATH;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class XpathGOOGLEsearchDEMO {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.findElement(By.xpath("//*[@id='ti6dpd']")).sendKeys("kbfc");
		driver.findElement(By.xpath("//*[@id='ti6dpd']")).sendKeys(Keys.ENTER);
		
	    
	}
	

}

 /* XPath finds an element using its visible text or HTML 
    family/position (like parent or child) when its own 
    attributes aren't enough.  */

