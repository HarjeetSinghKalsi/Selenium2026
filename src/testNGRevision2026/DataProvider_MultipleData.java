package testNGRevision2026;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_MultipleData
{
	
	@Test(dataProvider="set1")
	public void Login(String username, String Password) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		WebElement e1 =driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		
		Actions a1 = new Actions (driver);
		a1.moveToElement(e1).perform();
		
		WebElement e2 =driver.findElement(By.xpath("(//span[@class='nav-text'])[7]"));
		e2.click();
		
		Thread.sleep(2000);
		WebElement e3 = driver.findElement(By.name("email"));
		e3.sendKeys(username);
		
		WebElement e4 = driver.findElement(By.id("continue"));
		e4.click();
		
		Thread.sleep(2000);
		WebElement e5 = driver.findElement(By.name("password"));
		e5.sendKeys(Password);
		
		WebElement e6 = driver.findElement(By.id("signInSubmit"));
		e6.click();
	
	}
	
	@DataProvider(name="set1")
	public Object [][] method1()
	{
		Object data1[][] = new Object[5][2];
		data1[0][0] ="harjeet.kalsi007@gmail.com";
		data1[0][1] ="Test@123";
		  
		data1[1][0] ="harjeet.kalsi007@gmail.com";
		data1[1][1] ="563";
		
		data1[2][0] ="ram.kalsi007@gmail.com";
		data1[2][1] ="123";
		
		data1[3][0] ="abc.kalsi007@gmail.com";
		data1[3][1] ="000";
		
		data1[4][0] ="xyz.kalsi007@gmail.com";
		data1[4][1] ="321";
		 return data1;
		
	}
	
	

}
