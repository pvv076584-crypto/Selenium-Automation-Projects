package xPATH;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssENDsWITH {

	public static void main(String[] args)throws InterruptedException {
		//tagName[attribute$='suffix']   ending part

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org");
		Thread.sleep(2000);

		// tagName[attribute$='suffix'] (CSS 'ends-with' formula)
		driver.findElement(By.cssSelector("input[type$='search']")).sendKeys("CLASH OF CLANS");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[class$='progressive']")).click();
 //keep in mind if another tagname comes in middle thats the endswith
	
	}

}
	
  /* Exact Match —  =  — Needs the full attribute value.

  Starts With —  ^=  — Matches the start of the attribute value.

  Ends With —  $=  — Matches the end of the attribute value.

  Contains —  *=  — Matches any piece inside the attribute value.

  Name Locator  —  By.name("...") — Direct locator for the name
  attribute; needs its full value.



  /*  Yes—in your script, all 4 do the exact same job 
   (find the element on the page, then type or click), just 
     using different rules to pick which element matches.  */
