package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(testNGRevision2026.ITestListenersClass.class)


public class ITestListenersTestCase extends ITestListenersClass
{
	
	@Test
	public void list() throws InterruptedException
	{
	driver = new ChromeDriver();
	driver.get("https://www.amazon.in/");
    driver.manage().window().maximize();
    Thread.sleep(2000); 
    
    WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
    e1.sendKeys("shoe" + Keys.ENTER);

	}
}
