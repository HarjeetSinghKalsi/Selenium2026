package basic2026;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Actual_Auto_Suggestion {

	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		WebElement e1 =driver.findElement(By.name("q"));
		e1.sendKeys("Gurgoan");
		
		Thread.sleep(3000);
		
		List<WebElement> li = driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
		  for (int i=0; i<li.size(); i++) 
		  {
		    String text =    li.get(i).getText();
		    System.out.println(text);
		    if (text.toLowerCase().contains("gurgaon pin code"))
		    {
		    	li.get(i).click();
		    	break;	
		    }
		        
		  }
		                

	}

}
