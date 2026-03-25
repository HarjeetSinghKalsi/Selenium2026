package testNGRevision2026;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class RobotClass
{
	
	@Test
	public void Rightclick() throws AWTException, InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		WebElement e1 = driver.findElement(By.linkText("Gmail"));
		Actions a1 = new Actions (driver);
		a1.contextClick(e1).perform();
	
		Robot r1 = new Robot();
		r1.keyPress(KeyEvent.VK_DOWN);
		
		Thread.sleep(500);
		r1.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(500);
		r1.keyPress(KeyEvent.VK_DOWN);
		Thread.sleep(500);
		r1.keyPress(KeyEvent.VK_ENTER);
		
		
	}
	
		
	

}
