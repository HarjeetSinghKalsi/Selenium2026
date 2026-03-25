
package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderPractice
{
	
	@DataProvider(name ="set1")
	public Object[][] dp()
	{
		Object data[][] = new Object [2][2];
		
		data [0][0] ="harjeet.kalsi007@gmail.com";
		data [0][1] = "Test@123";
		
		data [1][0] = "test123@gmail.com";
		data [1][1] ="Test @123";
		
		return data;
	}
	
	@Test(dataProvider = "set1")
	public void tc(String username, String Password) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		WebElement e1 =driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		
		Actions a1 = new Actions (driver);
		a1.moveToElement(e1).perform();
		
		WebElement e2 =driver.findElement(By.xpath("(//span[@class='nav-text'])[7]"));
		e2.click();
		
		Thread.sleep(2000);
		WebElement e3 = driver.findElement(By.name("email"));
		e3.sendKeys(username);
		
		WebElement e4 = driver.findElement(By.id("continue"));
		e4.click();
		
		Thread.sleep(2000);
		WebElement e5 = driver.findElement(By.name("password"));
		e5.sendKeys(Password);
		
		WebElement e6 = driver.findElement(By.id("signInSubmit"));
		e6.click();
	
	}

}
