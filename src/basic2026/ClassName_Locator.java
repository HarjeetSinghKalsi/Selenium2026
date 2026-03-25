package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName_Locator 
{
	
		public static void main(String[] args) throws InterruptedException
		{
			ChromeDriver driver = new ChromeDriver();
			driver.get("https://www.google.com");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			
			WebElement e1 = driver.findElement(By.className("gLFyf")); //className = value
			e1.sendKeys("shoes" + Keys.ENTER);
		}

}
