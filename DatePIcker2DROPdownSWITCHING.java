package tEStNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DatePIcker2DROPdownSWITCHING {

	WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/date-picker");
    }

    @Test
    public void selectDate() throws InterruptedException {
    	
    	// Open calendar
        driver.findElement(By.id("datePickerMonthYearInput")).click();

        // Select Month
        WebElement month = driver.findElement(By.className("react-datepicker__month-select"));
        Select m = new Select(month);
        m.selectByVisibleText("May");

        // Select Year
        WebElement year = driver.findElement(By.className("react-datepicker__year-select"));
        Select y = new Select(year);
        y.selectByVisibleText("2025");

        // Select Date
        
        driver.findElement(By.xpath("//div[text()='20']")).click();

        Thread.sleep(2000);
        
    }
}


/* date dropdown and switch ,month dropdown and switch and year
   dropdown and select*/