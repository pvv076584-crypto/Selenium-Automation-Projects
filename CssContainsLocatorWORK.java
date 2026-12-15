 package xPATH;
 //CSS (Cascading Style Sheets)language 

 import org.openqa.selenium.By;
 import org.openqa.selenium.WebDriver;
 import org.openqa.selenium.chrome.ChromeDriver;

  /* Yes, exactly! CSS contains (*=) can match any part of an 
    attribute's value—even just half a word or a few letters—as
    long as those exact characters appear inside that attribute. */

  public class CssContainsLocatorWORK {
	
	/* In web design (CSS):CSS selector picks which HTML tag gets 
	  styled (making a button blue)*/
	
 /* In Selenium (By.cssSelector(...)):That same CSS selector pattern 
  tells Selenium which HTML element on the page to find so Java can
  click it  */
	
	public static void main(String[] args) throws InterruptedException {

	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(4000);
	driver.get("https://www.wikipedia.org");
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("input[id*='Input']")).sendKeys("bgmi");
	 // tagName[attribute*='attributeValue'] (CSS 'contains' formula)
	Thread.sleep(3000);
	driver.findElement(By.cssSelector("button[class*='progressive']")).click();	
		
	}

}

 /* CSS: The style-rule syntax Selenium uses to point to an element
   in the page's behind-the-scenes HTML.
   
          By.cssSelector(...)  input[id*='searchtext'] */

 /* Operator = the category name for symbols like +, -, or *=.
                vs
 /* Contains = the name for *= in CSS selectors. 
 The symbol: *=  (for taking certain part of the element only
  primary progressive " can take progressive only*/
      

 //Attributes name: id, name, class,href.
 /*Attribute value: The text stored inside an attribute
   (like "q" in name="q") that *= searches inside. */

 //Element: The whole HTML item on the page
 /* Element tag: Just the name of the tag itself, like input, button,
   or a 
          input:  Creates a box or field where a user can type or 
                select data (like a search box or text field).  
        
         button:  Creates a clickable button that triggers an action
       
          a (anchor) : Creates a clickable link that usually takes 
           the user to another page or URL (often using an href 
           attribute). */

/*  Locator: specific lookup type used to find an HTML element by
    matching an attribute (like id) and its = value.
          
          search rule (like By.name) that scans the webpage HTML
          at runtime to find the matching element.
         
          By.id("...") By.name("...") By.cssSelector("...")*/

