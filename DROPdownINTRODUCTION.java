package smalletter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DROPdownINTRODUCTION {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver;
		String baseurl = "https://register.rediff.com/register/register.php?FormName=user_details";
		driver = new ChromeDriver();
		driver.get(baseurl);

		WebElement dayelement = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[1]"));
		Select day = new Select(dayelement);
		day.selectByValue("10");
	}

}
