package DynamicElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contains {

	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver ();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		 WebElement e1 =	driver.findElement(By.name("email"));
		 e1.sendKeys("harjeet.kalsi007@gmail.com");
		 
		 WebElement e2 =	driver.findElement(By.name("pass"));
		 e2.sendKeys("Password@123");
		
	     driver.findElement(By.xpath("//button[contains(@id,'u_0_5')")).click(); //contains
	     
	  
		
		

	}

}
