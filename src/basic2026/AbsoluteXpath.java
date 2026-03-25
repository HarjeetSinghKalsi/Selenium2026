package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath {

	public static void main(String[] args) {
			ChromeDriver driver= new ChromeDriver();
			driver.get("file:///C:/Users/harje/Downloads/Learning.html");
			driver.switchTo().alert().accept();
			driver.manage().window().maximize();
			WebElement e1 =    driver.findElement(By.xpath("(/html/body/input)[1]")); //grandParent/Parent/Child
			e1.sendKeys("harjeet@123");
			
			WebElement e2 =    driver.findElement(By.xpath("(/html/body/input)[2]"));
			e2.sendKeys("harjeet@1991");
			
			WebElement e3 =    driver.findElement(By.xpath("(/html/body/input)[3]"));
			e3.sendKeys("Test@123");
			
			WebElement e4 =    driver.findElement(By.xpath("((/html/body)/form[1]/input)[1]"));
			e4.sendKeys("harjeet");
			
			WebElement e7 =    driver.findElement(By.xpath("((/html/body)/form[2]/input)[1]"));
			e7.click();
			
			WebElement e9 =    driver.findElement(By.xpath("((/html/body)/input)[4]"));
			e9.click();
			
			WebElement e10 =    driver.findElement(By.xpath("((/html/body)/input)[6]"));
			e10.click();
				

	}

}
