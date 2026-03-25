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

public class Iframe_Google 
{
	@Test
	public void iframe()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	
		WebDriverWait w1 = new WebDriverWait (driver,Duration.ofSeconds(5) );
		
	  	w1.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@aria-label='Google apps']"))).click();
	    
	    w1.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[contains(@src,'ogs.google.com')]")));
	    
		w1.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[.='YouTube']"))).click();
		
		driver.switchTo().defaultContent();
		 
		WebElement q1 =driver.findElement(By.name("search_query"));
	    w1.until(ExpectedConditions.elementToBeClickable(By.name("search_query")));
	    q1.sendKeys("Don't bark song" + Keys.ENTER);
	    
	    w1.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@id='video-title'])[1]"))).click();
	
	

	
	 
	
	
	
	
	
		
	}

}
