package xPATH;
//Starts with (^=) CSS(1)
//match or find the first attribute  value only 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSStartsWith {

	  //Matches when the attribute begins with your text.
	
	public static void main(String[] args)throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org");
		Thread.sleep(2000);

		// tagName[attribute^='prefix'] (CSS 'starts-with' formula)
		driver.findElement(By.cssSelector("input[id^='search']")).sendKeys("PUBG");
		    //taking the 'search' from first or second either is fine
		
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[class^='pure-button']")).click();
	}
}

		//Formula: tagName[attribute^='prefix']
  /*Prefix just means the starting part (the beginning) of a
    word or value  */

		


/*Starts with (^=): Matches when the attribute begins with your text.

Ends with ($=): Matches when the attribute finishes with your text.

Contains (*=): Matches when your text appears anywhere inside the
 attribute.

Exact match (=): Matches only when the attribute equals your text
 character-for-character. */