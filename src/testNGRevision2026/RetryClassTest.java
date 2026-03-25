package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RetryClassTest 
{
	
	@Test(retryAnalyzer=testNGRevision2026.RetryClass.class)
	public void method()
	{ 
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox1"));
        e1.sendKeys("shoe" + Keys.ENTER);
	}

}
