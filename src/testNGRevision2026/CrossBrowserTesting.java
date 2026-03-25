package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowserTesting 
{
	WebDriver driver;
	
	@Test
	@Parameters("browser")
	public void method1(String nameofbrowser) throws InterruptedException
	{
		if (nameofbrowser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		
		if(nameofbrowser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		
		if(nameofbrowser.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		
	//	driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe" + Keys.ENTER);
		
	}
	

}
