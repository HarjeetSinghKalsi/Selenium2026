package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class CSS_Selector
{
	@Test
	public void css() throws InterruptedException
	{
		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		Thread.sleep(2000);
		
	//	WebElement e1 = driver.findElement(By.cssSelector("#twotabsearchtextbox")); // #id_value , amazon
		
		WebElement e1 = driver.findElement(By.cssSelector(".gLFyf")); //.classname_value , google
		
	//	WebElement e1 = driver.findElement(By.cssSelector("[id=twotabsearchtextbox]")); // [AV ='AV'] , amazon
		
	//	WebElement e1 = driver.findElement(By.cssSelector("textarea.gLFyf[name='q']")); // TN.CN[AN='AV'] , google
		
	//	WebElement e1 = driver.findElement(By.cssSelector("textarea.gLFyf")); // TN.CN_value , google
		
	//	WebElement e1 = driver.findElement(By.cssSelector("input[id=twotabsearchtextbox]")); // TN[AV='AV'] , amazon

	//	WebElement e1 = driver.findElement(By.cssSelector("input[id^=two]")); // TN[AV^='AV'] , amazon

		e1.sendKeys("shoe" + Keys.ENTER);
		
	}

}
