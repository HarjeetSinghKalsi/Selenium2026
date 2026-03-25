package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Youtube_Scroller {
	
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		Thread.sleep(2000);
		
		WebElement e1 =driver.findElement(By.name("search_query"));
		e1.sendKeys("india" + Keys.ENTER);
		
		// find cordinates
		
		int i=10;
		while (i>5)
		{	
		 Point p1 =         e1.getLocation();
		 int x=    p1.getX();
		 int y=    p1.getY();
		 System.out.println(x);
		 System.out.println(y);
		 
		 Thread.sleep(3000);
		 JavascriptExecutor js = driver;
		 js.executeScript("window.scrollBy (0,"+y+")");
		 System.out.println(y);
		 y++;
		}
		 
		 
		}


	}


