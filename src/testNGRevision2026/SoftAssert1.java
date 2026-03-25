package testNGRevision2026;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.asserts.SoftAssert;

public class SoftAssert1
{
	public static void main(String[] args) throws InterruptedException 
	{
		
	
	EdgeDriver driver = new EdgeDriver();
	driver.get("https://www.amazon.in/");
    driver.manage().window().maximize();
    Thread.sleep(2000); 
    
    SoftAssert s1 =new SoftAssert();
    s1.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in", "sorry title is wrong");
    s1.assertAll();
    
    WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
    e1.sendKeys("shoe" + Keys.ENTER);
    
 
    

	}
}

