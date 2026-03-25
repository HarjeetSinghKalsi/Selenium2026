package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Grouping
{
	
	@Test(groups = {"integration"})
	public void TC1() throws InterruptedException
	{
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe" + Keys.ENTER);

		
	}
	
	@Test(groups = {"smoke", "regression"})
	
	public void TC2() throws InterruptedException
	{
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("pen" + Keys.ENTER);
	}
	
	
	@Test (groups = {"system" ,"regression"})
	
	public void TC3() throws InterruptedException
	{
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("laptop" + Keys.ENTER);
	}
	
	@Test(groups = {"smoke", "system"})
	
	public void TC4() throws InterruptedException
	{
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("mobile" + Keys.ENTER);
	}
	
	@Test (groups = {"regression"})
	public void TC5() throws InterruptedException
	{
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shirt" + Keys.ENTER);
	}

}
