package basic2026;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser
{
	
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver(); //Launch chrome
		driver.manage().window().maximize();  //maximize screen
		driver.get("https://www.flipkart.com/"); //launch url
		String s1 = driver.getTitle();  //get title of application
		System.out.println(s1);
	//  driver.close(); //close the current window
	//	driver.quit();  //close all the window
		System.out.println(driver.getWindowHandle());
		System.out.println(driver.getWindowHandles());
		
	}

}
