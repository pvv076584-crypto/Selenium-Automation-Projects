package smalletter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class toolsQAdemositeADDTEXTandSUBMITCLICK {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();

		
		String name = "VISHNU1234";
		String email = "vish1234@example.com";
		String shortAddress = "MG Road KASARGOD";

		driver.findElement(By.id("userName")).sendKeys(name);
		driver.findElement(By.id("userEmail")).sendKeys(email);
		driver.findElement(By.id("currentAddress")).sendKeys(shortAddress);
		driver.findElement(By.id("permanentAddress")).sendKeys(shortAddress);

		WebElement submitBtn = driver.findElement(By.id("submit"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);
		submitBtn.click();
	}

}
