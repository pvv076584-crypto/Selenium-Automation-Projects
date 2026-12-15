package tEStNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DRAGandDROPvalueBELOW {

	String baseurl="https://demo.guru99.com/test/drag_drop.html";
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get(baseurl);
	}
	@Test
	public void test()
	{
		WebElement bank=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement amount=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement debitaccount=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		WebElement debitamt=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
		Actions act=new Actions(driver);
		act.dragAndDrop(bank,debitaccount).perform();
		act.dragAndDrop(amount,debitamt).perform();
		
		WebElement sales=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement amount1=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement creditaccount=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		WebElement creditamt=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		act.dragAndDrop(sales, creditaccount).perform();
		act.dragAndDrop(amount1, creditamt).perform();
		
		act.perform();
		WebElement button=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
		if(button.equals("perfect"));
		{
			System.out.println("true");
		}
	}
}
