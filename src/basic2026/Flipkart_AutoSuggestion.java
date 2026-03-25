package basic2026;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart_AutoSuggestion {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.switchTo().alert().dismiss();
		
		WebElement e1 =    driver.findElement(By.name("q"));
    //    WebElement e1 =    driver.findElement(By.xpath("//input[@class='lNPl8b']"));
        e1.sendKeys("laptop");
        Thread.sleep(3000);
       List <WebElement> li =  driver.findElements(By.xpath("//form[@class='_Bidnv header-form-search XN_jdV']/ul/li"));
       for (int i=0; i<li.size() ; i++)
       {
    	     String text =  li.get(i).getText();
    	     System.out.println(text);
         
        if (text.toLowerCase().contains("laptop hp 5g"))
        {
        	li.get(i).click();
        	break;
        }
       
       }  

	}

}
