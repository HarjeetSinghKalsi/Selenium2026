package testNGRevision2026;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ExplicitWait1 
{
	
	@Test
	public void ex()
	{
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com/");
		driver.manage().window().maximize();
		
	//	WebDriverWait w1 = new WebDriverWait(driver, Duration.ofSeconds(10));
	//	w1.until(ExpectedConditions.elementToBeClickable(By.name("q")));
		
		WebDriverWait w1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		w1.until(ExpectedConditions.visibilityOfElementLocated(By.name("q")));
		
	   WebElement e1 = driver.findElement(By.name("q"));
	   e1.sendKeys("India");
	   e1.sendKeys(Keys.ENTER);
	   
	   
	 
	}

}
