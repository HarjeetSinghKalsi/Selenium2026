package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class XpathWithMassage {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		 WebElement e1=        driver.findElement(By.xpath("//div[@class='CJ8XRW']"));
		 Actions a1 = new Actions (driver);
		 a1.moveToElement(e1).perform();
		 
		 WebElement e4 = driver.findElement(By.xpath("//div[@class='jqs3Ji']"));
		 e4.click();
		  
		 WebElement e2 = driver.findElement(By.linkText("Men's Bottom Wear"));
		 e2.click();
		
		 WebElement e3 = driver.findElement(By.linkText("Men's Jeans"));
		 e3.click();
		 
		 
		

	}

}
