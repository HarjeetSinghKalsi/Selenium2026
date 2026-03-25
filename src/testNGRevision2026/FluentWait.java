package testNGRevision2026;

import java.time.Duration;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class FluentWait
{
	@Test
	public void Fluent()
	{
			
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com/");
		driver.manage().window().maximize();
		
		//fluent wait	
		/*		FluentWait <ChromeDriver> f1 = new FluentWait <ChromeDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(2))
				.ignoring(NoSuchElementException.class);
				f1.until(ExpectedConditions.titleIs("harjeet"));*/
				
				
	   WebElement e1 = driver.findElement(By.name("q"));
	   e1.sendKeys("India");
	   e1.sendKeys(Keys.ENTER);
	   
	   
	 
	}


}
