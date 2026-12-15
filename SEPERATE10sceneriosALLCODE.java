package tEStNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SEPERATE10sceneriosALLCODE {

	WebDriver driver;
    String baseUrl = "https://demowebshop.tricentis.com/";
    String registeredEmail = "vishnu.qa2026@example.com";

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(baseUrl);
    }

    // 1. Register (By.linkText, By.id, By.name, By.cssSelector)
    @Test(priority = 1)
    public void tc01_registerUser() {
        driver.get(baseUrl);
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.name("FirstName")).sendKeys("Vishnu");
        driver.findElement(By.name("LastName")).sendKeys("Test");
        registeredEmail = "vishnu" + System.currentTimeMillis() + "@example.com";
        driver.findElement(By.id("Email")).sendKeys(registeredEmail);
        driver.findElement(By.id("Password")).sendKeys("Test@1234");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("Test@1234");
        driver.findElement(By.cssSelector("#register-button")).click();
        driver.findElement(By.cssSelector("input.register-continue-button")).click();
        //logout needed or it would fail to login on next
        driver.findElement(By.linkText("Log out")).click();
   
    }
 
    
    // 2. Login (By.linkText, By.id, By.xpath)
    @Test(priority = 2)
    public void tc02_loginUser() {
        driver.get(baseUrl);
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys(registeredEmail);
        driver.findElement(By.name("Password")).sendKeys("Test@1234");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    // 3. Newsletter Email Subscription on Home Page (By.id, By.cssSelector)
    @Test(priority = 3)
    public void tc03_newsletterSubscription() {
        driver.get(baseUrl);
        driver.findElement(By.id("newsletter-email")).clear();
        driver.findElement(By.id("newsletter-email")).sendKeys("news.qa2026@example.com");
        driver.findElement(By.cssSelector("#newsletter-subscribe-button")).click();
    }

    // 4. Community Poll Radio Selection & Vote (By.id, By.cssSelector)
    @Test(priority = 4)
    public void tc04_communityPollVote() {
        driver.get(baseUrl);
        driver.findElement(By.id("pollanswers-1")).click(); // Radio button: Excellent
        driver.findElement(By.cssSelector("#vote-poll-1")).click();
    }

    // 5. Search Product (By.id, By.cssSelector)
    @Test(priority = 5)
    public void tc05_searchProduct() {
        driver.get(baseUrl);
        driver.findElement(By.id("small-searchterms")).clear();
        driver.findElement(By.id("small-searchterms")).sendKeys("Laptop");
        driver.findElement(By.cssSelector("input.button-1.search-box-button")).click();
    }

    // 6. Mouse Hover on Top Menu & Click Sub-category (Actions + By.xpath + By.partialLinkText)
    @Test(priority = 6)
    public void tc06_mouseHoverCategory() {
        driver.get(baseUrl);
        WebElement computersMenu = driver.findElement(By.xpath("//ul[@class='top-menu']//a[contains(text(),'Computers')]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(computersMenu).perform();
        driver.findElement(By.partialLinkText("Notebooks")).click();
    }

    // 7. Dropdown Selection using Select Class (By.id)
    @Test(priority = 7)
    public void tc07_sortByDropdown() {
        driver.get(baseUrl + "notebooks");
        WebElement sortDropdown = driver.findElement(By.id("products-orderby"));
        Select selectSort = new Select(sortDropdown);
        selectSort.selectByVisibleText("Price: Low to High");
    }

    // 8. Select Product to Open Product Details (By.linkText)
    @Test(priority = 8)
    public void tc08_selectProduct() {
        driver.get(baseUrl + "notebooks");
        driver.findElement(By.linkText("14.1-inch Laptop")).click();
    }

    // 9. Add Product to Cart (By.cssSelector / By.id)
    @Test(priority = 9)
    public void tc09_addToCart() {
        driver.get(baseUrl + "141-inch-laptop");
        driver.findElement(By.cssSelector("input[id^='add-to-cart-button-']")).click();
    }

    // 10. Checkbox / Tick Box Selection on Shopping Cart (By.linkText, By.id)
    @Test(priority = 10)
    public void tc10_termsCheckboxSelection() {
        driver.findElement(By.linkText("Shopping cart")).click();
        WebElement termsCheckbox = driver.findElement(By.id("termsofservice"));
        if (!termsCheckbox.isSelected()) {
            termsCheckbox.click(); // Tick box: I agree with the terms of service
        }
    }
    
    @AfterMethod
    public void afterEachScenario() throws InterruptedException {
        Thread.sleep(7000);
    }
    
    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
    //scenarios in the google doc



/* vishnu pv,8330890674, pvv076584@gmail.com,
www.linkedin.com/in/vishnu-pv-448899234 ,
 https://github.com/pvv076584-crypto , kasargod kerala ,
  degree ba  economics(kannur university),
   Diploma in Computer Applications (DCA)
  
  Software Testing Training (Manual & Automation) | Linnk Academy 
  (Ongoing) (tutor said to add it as internship seperate section
   though the software testing) ,
  
  
  
  Project 1 (Automation): Combines all your Selenium/TestNG work (Demo Web Shop + UI elements/OrangeHRM) into one project.

Project 2 (Manual): Combines all your manual testing work (IRCTC, SauceDemo, CURA Healthcare, OrangeHRM) into one project.

SQL: Goes under Technical Skills.
*/