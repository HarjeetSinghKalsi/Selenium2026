package testNGRevision2026;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ShadowDOM 
{
	@Test
	public void shadow() throws InterruptedException, AWTException
	{
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://www.airindia.com/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement e1 = driver.findElement(By.id("onetrust-accept-btn-handler"));
		e1.click();
	/*	
		//one way
		String s1= "return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-trip-type > ai-radio-group').shadowRoot.querySelector('#radio0')" ;
		WebElement e2 = (WebElement) driver.executeScript(s1);
		e2.click();*/
		
	  		
	    JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement e4 = (WebElement) js.executeScript("return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-trip-type > ai-radio-group').shadowRoot.querySelector('#radio0')");
		e4.click();
		
		Thread.sleep(5000); 
		
		JavascriptExecutor js5 = (JavascriptExecutor)driver;
		WebElement e5 = (WebElement) js5.executeScript("return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-origin-dest-search.valid-input > ai-origin-destination').shadowRoot.querySelector('#originAutoComplete').shadowRoot.querySelector('div > div > div.ai-input-wrap > input')");
		e5.clear();
		e5.sendKeys("Dubai");
		WebDriverWait w1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		w1.until(ExpectedConditions.elementToBeClickable(e5));
		Robot r1 = new Robot();
		r1.keyPress(KeyEvent.VK_DOWN);
		r1.keyPress(KeyEvent.VK_ENTER);
		
		Thread.sleep(3000);
		JavascriptExecutor js6 = (JavascriptExecutor) driver;
		WebElement e6 =  (WebElement) js6.executeScript("return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-origin-dest-search.valid-input > ai-origin-destination').shadowRoot.querySelector('#destinationAutoComplete').shadowRoot.querySelector('div > div > div.ai-input-wrap > input')");
		e6.clear();
		e6.sendKeys("Mumbai" );
		WebDriverWait w2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		w2.until(ExpectedConditions.elementToBeClickable(e6));
		Robot r2 =new Robot();
	//	r2.keyPress(KeyEvent.VK_DOWN);
		r2.keyPress(KeyEvent.VK_ENTER);
		
		Thread.sleep(5000);
		//round way
		String s2 = "return document.querySelector('#ai-booking-widget > ai-tab-group > ai-tab:nth-child(1) > ai-search-flight > slot-fb > div.ai-search-flight-wrapper > div.ai-search-trip > div > div.ai-search-trip-type > ai-radio-group').shadowRoot.querySelector('#radio1')";
		WebElement e3 = (WebElement) driver.executeScript(s2);
		e3.click();
		
		
		
		
		 
		 
		
	}

}
