package testNGRevision2026;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.Assertion;

public class HardAssert
{
	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		Assertion a1 = new Assertion();
		a1.assertEquals(driver.getTitle(), "Google", "sorry title is invalid");
		
		WebElement e1 =  driver.findElement(By.name("q"));
		e1.sendKeys("india" + Keys.ENTER);
		
	//	Assert.assertEquals(driver.getTitle(), "india Google", "title is not correct");
		
		
		
		
	}

}
