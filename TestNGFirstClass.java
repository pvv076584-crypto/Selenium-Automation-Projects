 package tEStNG;

 import org.testng.annotations.AfterMethod;
 import org.testng.annotations.AfterTest;
 import org.testng.annotations.BeforeMethod;
 import org.testng.annotations.BeforeTest;
 import org.testng.annotations.Test;

 public class TestNGFirstClass {
 
	@BeforeTest
	public void setup() {
		System.out.println("browser open");
	}

	@BeforeMethod
	public void urlload() {
		System.out.println("url loading");
	}

	@Test(priority = 1, invocationCount = 3) // runs multiple times
	public void test1() {
		System.out.println("test1");
	}

	@Test(priority = 0, enabled = false) // skips running this test
	public void test2() {
		System.out.println("test2");
	}

	@AfterMethod
	public void aftrmthd() {
		System.out.println("aftermethod");
	}		

	@AfterTest
	public void teardown() {
		System.out.println("browser close");
			}
		}
	
               //what is?
  /* @BeforeTest: Runs once at the very start before all tests.

     @BeforeMethod: Runs right before each single test.

     @Test: Marks the actual test to run.

     @AfterMethod: Runs right after each single test.

    @AfterTest: Runs once at the very end after all tests finish.*/
 
 
  /*Imagine playing 3 rounds of penalty kicks in football:

    @BeforeTest: Walking onto the field and setting up the 
     goalposts once at the very start.

    @BeforeMethod: Placing the ball on the penalty spot 
    before each kick.

    @Test: Taking the actual penalty kick.

    @AfterMethod: Picking up the ball and resetting the 
    keeper after each kick.

    @AfterTest: Packing up the gear and leaving the field once
     after all 3 kicks are done. */
      
 
               //why use?
  /*@BeforeTest (Open browser once): Launches Chrome once for 
    the whole test batch so you don't waste time opening/closing
     the browser before every test.

    @BeforeMethod (Fresh start before each test): Opens the
     home page or resets state before each test, so a messy
      leftover screen from Test 1 doesn't ruin Test 2.

     @Test (The actual check): Runs just the specific action
      you are testing—like testing Login, then testing Search,
       then testing Add to Cart.

     @AfterMethod (Clean up after each test): Clears cookies,
      logs out, or takes a screenshot if a test fails, keeping
       the next test clean.

     @AfterTest (Close browser once): Closes Chrome cleanly
       once all tests finish. */
 
 
 