package testNGRevision2026;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws IOException 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	    List<WebElement> li =	driver.findElements(By.tagName("a"));
	     int count  =   li.size();
	    System.out.println(count);
        
	   for (int i=0; i<count; i++)
	   {
		  WebElement e1=  li.get(i);
		  String url =    e1.getAttribute("href"); 
	   // System.out.println(url);
		  verifylink(url);
	   }
	   
	}
	
	static void verifylink(String url) throws IOException
	{
	   try {
		URL u1 = new URL (url);
		HttpURLConnection u2 =    (HttpURLConnection) u1.openConnection();
		if (u2.getResponseCode() == 200)
		{
			System.out.println("link is valid " + url + " " + u2.getResponseMessage());
		}
		else
		{
			System.out.println("link is invalid " + url + " " + u2.getResponseMessage());
		}
	   }
	   catch (MalformedURLException w1)
	   {
		   System.out.println("expection is handled");
	   }
		
	}

}
