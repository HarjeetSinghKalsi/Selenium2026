package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisaplayed_IsEnabled {
	public static void main(String[] args)
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("file:///C:/Users/harje/Downloads/Learning.html");
		driver.switchTo().alert().accept();
		driver.manage().window().maximize();
		
		 WebElement e1 =driver.findElement(By.id("121"));
		 
		 boolean b1 =e1.isDisplayed();
		 System.out.println(b1);
		 
		 boolean b2 =e1.isEnabled(); 
		 System.out.println(b2);
		 
		 if(b1 && b2)
		 {
			 e1.sendKeys("harjeet");
		 }
		 
		 else
		 {
			System.out.println("can't perform"); 
		 }
		
		

	}

}
