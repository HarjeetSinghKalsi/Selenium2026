package DummyProjectAmazon;

import java.util.Iterator;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test; 


public class AddtoCart extends LaunchAndQuit
{
	@Test (groups = {"smoke"})
    public void add1() throws InterruptedException
    {
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe" + Keys.ENTER);
	//	WebElement e2 =driver.findElement(By.xpath("(//div[@class='a-section aok-relative s-image-tall-aspect'])[1])]"));
    	WebElement e2 =driver.findElement(By.xpath("(//div[@class='a-section aok-relative s-image-tall-aspect'])[1]"));
		e2.click();
		
		Set<String> s1 =driver.getWindowHandles();
		 Iterator<String> i1 =   s1.iterator();
		    String Parentid=     i1.next(); 
		    String Childid =     i1.next();
		    System.out.println(Parentid);
		    System.out.println(Childid);
		    driver.switchTo().window(Childid);
		    
      	WebElement e3 =	    driver.findElement(By.name("submit.add-to-cart"));
		e3.click();
    }
}
