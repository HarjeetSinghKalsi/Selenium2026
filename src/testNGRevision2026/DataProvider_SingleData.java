package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_SingleData 
{
	
	
	@DataProvider(name="set1")
	public Object[][] method1()
	{
		return new Object[][] {{"shoes"} , {"laptop"}, {"mobile"}};
	}
	
	
    @Test(dataProvider="set1")
	public void search(String input) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys(input + Keys.ENTER);
		 
				
	}

}
