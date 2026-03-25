package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFacebook
{
	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("email")).sendKeys("harjeet.kalsi007@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Password@123");
		driver.findElement(By.name("login")).click();
		
		
		
		
	}

}
