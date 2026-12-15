package tEStNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DATEPICKERwithINSPECT {
	WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/datepicker/");
    }

    @Test
    public void selectDate() throws InterruptedException {
    	
    	// Switch to frame (datepicker is inside iframe)
        driver.switchTo().frame(0);

        // Click on date input field
        WebElement dateInput = driver.findElement(By.id("datepicker"));
        dateInput.click();

        // Select a date (example: 15)
        driver.findElement(By.xpath("//a[text()='15']")).click();

        Thread.sleep(2000);
    }

}


 //in this we do inspect 
//selects dates 
