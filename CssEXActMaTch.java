package xPATH;
 //completely equal to
 //find only if tagname and attribute exact same as the code 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssEXActMaTch {
	
 /*means the exact attribute name and its full value—every
	letter, space, hyphen, and character inside the attribute's
	 value must match as written*/
	
	public static void main(String[] args)throws InterruptedException {
		//Formula: tagName[attribute='exactValue']

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org");
		Thread.sleep(2000);

		// tagName[attribute='exactValue'] (CSS 'exact match' formula)
		driver.findElement(By.cssSelector("input[id='searchInput']")).sendKeys("wild robot");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[class='pure-button pure-button-primary-progressive']")).click();
	}
}
		

  //exact same idea! Just like By.name("...") or By.id("...")
 
  /* normal way of finding elements  like b.naame but full long
    attribute should be added even lines or all  */
