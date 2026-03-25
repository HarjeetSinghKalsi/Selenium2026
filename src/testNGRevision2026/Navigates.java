package testNGRevision2026;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class Navigates 
{
	
	@Test
	public void navigate() throws InterruptedException
	{
	ChromeDriver driver = new ChromeDriver();
	
	driver.navigate().to("https://www.amazon.in");	
	Thread.sleep(5000);
	driver.navigate().back();
	Thread.sleep(5000);
	driver.navigate().forward();
	Thread.sleep(5000);
	driver.navigate().refresh();
	
	
	}
}
