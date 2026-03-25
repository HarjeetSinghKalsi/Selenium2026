package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RightClickDoesntWork {

	public static void main(String[] args)
	{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://retail.sbi.bank.in/retail/login.htm");
		 WebElement e1 =driver.findElement(By.linkText("CONTINUE TO LOGIN"));
		 e1.click();
		 
		 WebElement e2 =driver.findElement(By.name("userName"));
		 e2.sendKeys("Harjeet");
		 e2.click();
		 
		 WebElement e3 =driver.findElement(By.name("password"));
		 e3.sendKeys("Password@123");
		 e3.click();
		 
		 WebElement e4 =driver.findElement(By.id("loginCaptchaValue"));
		 e4.sendKeys("123345");
		 e4.click();
		  
		 WebElement e6 =driver.findElement(By.id("Button2"));
		 e6.click();
		 
		
		

	}

}
