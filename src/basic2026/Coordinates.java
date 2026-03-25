package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Coordinates {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);		
		WebElement e1 =driver.findElement(By.xpath("//a[.='About Amazon']"));
		Point p1 = e1.getLocation(); // find cordinates
		 int x=    p1.getX();
		 int y=    p1.getY();
		 System.out.println(x);
		 System.out.println(y);
		 
		//scroller 
		 JavascriptExecutor js = driver;
		 js.executeScript("window.scrollBy(0,"+y+")");
	}

}
