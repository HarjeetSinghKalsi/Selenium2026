package DummyProjectAmazon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class LaunchAndQuit
{
	public  WebDriver driver;
	@BeforeMethod(alwaysRun = true)
	@Parameters("browser")
	public void precondition(String nameofbrowser) throws InterruptedException
	{
		if (nameofbrowser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		
		if(nameofbrowser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		
		if(nameofbrowser.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
	 }
	
	@AfterSuite
	public void Postcondition() throws InterruptedException
	{
		Thread.sleep(5000);
		driver.quit();
	}

} 

