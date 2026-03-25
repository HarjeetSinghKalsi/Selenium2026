package basic2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		driver.manage().window().maximize();
		
	 WebElement e1 =	driver.findElement(By.id("file"));
	  e1.sendKeys("C:\\Users\\harje\\Downloads\\Resume (1).pdf");
	 

	}

}
