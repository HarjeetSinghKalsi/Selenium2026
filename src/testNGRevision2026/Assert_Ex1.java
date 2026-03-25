package testNGRevision2026;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_Ex1
{
	@Test
	public void Amazon() throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        Thread.sleep(2000); 
        
        WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe" + Keys.ENTER);
        
        List<WebElement> li =   driver.findElements(By.xpath("(//span[@class='rush-component s-latency-cf-section']/div/div)"));
        Assert.assertEquals(li.size()>20, true, "count is not greater than actual result");
              
       
		
	}

}
