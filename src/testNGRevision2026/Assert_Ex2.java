package testNGRevision2026;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Assert_Ex2 
{
	@Test
	public void Amazon() throws InterruptedException, EncryptedDocumentException, IOException
	{
	ChromeDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in/");
	driver.manage().window().maximize();
	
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
	
	Thread.sleep(2000);
	WebElement e3 = driver.findElement(By.name("email"));
	e3.sendKeys(un);
	
	WebElement e4 = driver.findElement(By.id("continue"));
	e4.click();
	
	Thread.sleep(2000);
	WebElement e5 = driver.findElement(By.name("password"));
	e5.sendKeys(pwd);
	
	WebElement e6 = driver.findElement(By.id("signInSubmit"));
	e6.click();
	
	Thread.sleep(2000);
	
    WebElement e7 =driver.findElement(By.id("nav-link-accountList-nav-line-1"));
	
	Actions a2 = new Actions (driver);
	a2.moveToElement(e7).perform();
	
	WebElement e8 =driver.findElement(By.xpath("//a[.='Sign Out']"));
	e8.click();

	 WebElement e9 =           driver.findElement(By.name("email"));
	 Assert.assertEquals(e9.isDisplayed(), true, "page is not displaying");
	
	}

}
