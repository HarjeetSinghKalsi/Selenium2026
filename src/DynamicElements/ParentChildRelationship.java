package DynamicElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ParentChildRelationship {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver ();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		 WebElement e1 =	driver.findElement(By.id("email")); 
		 e1.sendKeys("harjeet.kalsi007@gmail.com");
		 
		 WebElement e2 =	driver.findElement(By.id("pass"));
		 e2.sendKeys("Password@123");
		
		 WebElement e3 =  driver.findElement(By.xpath("//form[@class='_9vtf']//button[@name='login']"));  // "using double//"
		 e3.click();


	}

}
