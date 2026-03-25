package testNGRevision2026;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Multiple_TC_Together_2 //using testNG.xml file 
{
	@Test
	public void login_to_amazon()
	{
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		
		
	}

}
