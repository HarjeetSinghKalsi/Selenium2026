package testNGRevision2026;


import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShadowDom1 
{
	@Test
	public void sha() throws InterruptedException
	{
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("chrome://settings/appearance");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		        
	/*	WebElement e1 = (WebElement) driver.findElement(By.xpath("settings-ui")).getShadowRoot()
				                .findElement(By.cssSelector("settings-main#main")).getShadowRoot()
				                .findElement(By.cssSelector("cr-view-manager#switcher")).getShadowRoot()
				                .findElement(By.cssSelector(""))*/
		Thread.sleep(3000);
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		 WebElement e1 =       (WebElement) js1.executeScript("return document.querySelector('body > settings-ui').shadowRoot.querySelector('#main').shadowRoot.querySelector('#appearance > settings-appearance-page-index').shadowRoot.querySelector('#parent').shadowRoot.querySelector('settings-section > div > settings-toggle-button:nth-child(5)').shadowRoot.querySelector('#control')");
		e1.click();		
		
		
	}

}
