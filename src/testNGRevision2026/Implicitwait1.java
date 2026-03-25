package testNGRevision2026;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Implicitwait1
{
	WebDriver driver;
	@Test
	public void im()
	{
		driver = new ChromeDriver();
		driver.get("https://google.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	   WebElement e1 = driver.findElement(By.id("APjFqb"));
	   e1.sendKeys("India");
	   e1.sendKeys(Keys.ENTER);
	  			
	}

}
