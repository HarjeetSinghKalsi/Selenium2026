package testNGRevision2026;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class IFrame_Amazon 
{
	
	@Test
	public void frame() throws InterruptedException, EncryptedDocumentException, IOException
	{
	WebDriver driver = new EdgeDriver();
	driver.get("https://www.amazon.in/");
    driver.manage().window().maximize();
    Thread.sleep(2000); 
    
    Thread.sleep(2000);
	WebElement e1 =driver.findElement(By.id("nav-link-accountList-nav-line-1"));
	
	Actions a1 = new Actions (driver);
	a1.moveToElement(e1).perform();
	
	WebElement e2 =driver.findElement(By.xpath("(//span[@class='nav-text'])[7]"));
	e2.click();
	
	FileInputStream f1 = new FileInputStream("C:\\Users\\harje\\eclipse-workspace\\SeleniumRevision2026\\Data Excel\\Datasheet2026.xlsx");
	Workbook w1 =WorkbookFactory.create(f1);
	String un =          w1.getSheet("login").getRow(1).getCell(0).getStringCellValue();
	String pwd =        w1.getSheet("login").getRow(1).getCell(1).getStringCellValue();
	
	WebElement e3 = driver.findElement(By.name("email"));
	e3.sendKeys(un);
	
	WebElement e4 = driver.findElement(By.id("continue"));
	e4.click();
	
	WebElement e5 = driver.findElement(By.name("password"));
	e5.sendKeys(pwd);
	
	WebElement e6 = driver.findElement(By.id("signInSubmit"));
	e6.click();

    
    WebElement e7=  driver.findElement(By.id("twotabsearchtextbox"));
    e7.sendKeys("pen" + Keys.ENTER);
    
    WebElement penclick = driver.findElement(By.xpath("(//a[@class='a-link-normal s-no-outline'])[2]"));
	penclick.click();
    
	Set<String> s1 =driver.getWindowHandles();
	 Iterator<String> i1 =   s1.iterator();
	    String Parentid=     i1.next(); 
	    String Childid =     i1.next();
	    System.out.println(Parentid);
	    System.out.println(Childid);
	    driver.switchTo().window(Childid);
	    
	    
	    WebElement e8 = driver.findElement(By.id("buy-now-button"));
		e8.click();
		
		WebElement e9 = driver.findElement(By.xpath("//span[.='Credit or debit card']"));
		e9.click();
		
		WebElement e10 = driver.findElement(By.linkText("Add a new credit or debit card"));
		e10.click();
	    
		Thread.sleep(3000);
		WebElement e11 =    driver.findElement(By.name("ApxSecureIframe")); //iframe xpath
		driver.switchTo().frame(e11);
		
		WebElement e12 =    driver.findElement(By.name("addCreditCardNumber"));
		e12.sendKeys("4862 6989 2178 2058");
		
		WebElement e13 =    driver.findElement(By.name("ppw-accountHolderName"));
		e13.sendKeys(" kalsi");
		
		
		WebElement e14 =    driver.findElement(By.name("ppw-expirationDate_month"));
		Select s2 = new Select(e14);
		s2.selectByVisibleText("02");
		
		WebElement e15 =    driver.findElement(By.name("ppw-expirationDate_year"));
		Select s3 = new Select(e15);
		s3.selectByVisibleText("2029");
		
		WebElement e16 =    driver.findElement(By.name("ppw-widgetEvent:AddCreditCardEvent"));
		e16.click();
		
		driver.switchTo().defaultContent();
		
	    WebElement iframe1 =driver.findElement(By.name("apx-secure-field-addCreditCardVerificationNumber"));
		WebDriverWait w5 = new WebDriverWait (driver, Duration.ofSeconds(10));
		w5.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe1));
		
	
		WebElement e19 =    driver.findElement(By.xpath("//input[@id='field']"));
		e19.sendKeys("000");
		
		driver.switchTo().defaultContent();
		
		
	/*	WebElement e20 =    driver.findElement(By.xpath("//span[@id='checkout-secondary-continue-button-id']"));
		e20.click();*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	    


}
}
