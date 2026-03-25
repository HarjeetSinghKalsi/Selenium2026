package basic2026;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowsHandles 
{
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("shoes" + Keys.ENTER);

		WebElement e2 =driver.findElement(By.xpath("//span[contains(text(),'Sneakers for Man Lightweight Shoes for Men Comfortable Sneakers for Men Air Mesh Casual Shoes Mens Soft Cushion Insole Lace Up Casual Boys Shoe Sneaker DripBloc')]"));
		e2.click();
		
		Set<String> s1 =driver.getWindowHandles();
		   Iterator<String> i1 =   s1.iterator();
		    String Parentid=     i1.next(); 
		    String Childid =     i1.next();
		    System.out.println(Parentid);
		    System.out.println(Childid);
		    driver.switchTo().window(Childid);
		    
        WebElement e3 =	    driver.findElement(By.id("add-to-cart-button"));
		e3.click();

	}

}
