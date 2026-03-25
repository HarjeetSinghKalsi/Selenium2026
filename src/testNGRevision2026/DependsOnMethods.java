package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DependsOnMethods
{
	@Test
	public void login () throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		WebElement e1 = driver.findElement(By.id("1twotabsearchtextbox")); //failing TC
		e1.sendKeys("shoe" + Keys.ENTER);
		
		
	}
	
    @Test(dependsOnMethods="login")
	public void logout(WebDriver driver) throws InterruptedException
	{
    	Thread.sleep(2000);
		driver.quit();
	}

}
