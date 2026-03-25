package basic2026;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GetWindowHandles2
{
	@Test
    public void GetWindow2()
    {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("shoe" + Keys.ENTER);
		
		WebElement e2 =  driver.findElement(By.xpath("(//div[@role='listitem'])[1]"));
  		e2.click();
  		
  		 for (String handle : driver.getWindowHandles())
  		 {
  			   driver.switchTo().window(handle);
  		 }
  		 		
		WebElement e4 = driver.findElement(By.id("add-to-cart-button"));
		e4.click();
			    
    }

	
}
