package tEStNG;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SCREENSHORTtaking {
 
	ChromeDriver driver;
    String baseurl = "https://demo.guru99.com/test/simple_context_menu.html";

    @BeforeMethod
    public void setup() 
    {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(baseurl);
    }
    @Test
    public void test() throws IOException 
    {
        File Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(Screenshot, new File("./Screenshot/buttonscreenshot.png"));

        WebElement ownersequritybutton = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
        File buttonscreenshot = ownersequritybutton.getScreenshotAs(OutputType.FILE);
        FileHandler.copy(buttonscreenshot, new File("./Screenshot/buttonscreenshot1.png"));
}
}
