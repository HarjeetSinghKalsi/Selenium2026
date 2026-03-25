package basic2026;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AnotherwaytopenTABorWINDOW
{
  @Test
  public void tab()
{
	ChromeDriver driver = new ChromeDriver();
//	driver.manage().window().maximize();
	driver.get("https://www.amazon.in");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	WebElement e1 = driver.findElement(By.id("twotabsearchtextbox"));
	e1.sendKeys("shoe" + Keys.ENTER);
	
	driver.switchTo().newWindow(WindowType.TAB);
  //driver.switchTo().newWindow(WindowType.WINDOW);
	
	driver.get("https://www.google.com");
	WebElement e2 =driver.findElement(By.name("q"));
	e2.sendKeys("Gurgoan"  + Keys.ENTER);
	
}

}
