package basic2026;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class HeadlessMode {

	public static void main(String[] args) throws InterruptedException
	{
		ChromeOptions c1 = new ChromeOptions();
		c1.addArguments("--headless");
		
		ChromeDriver driver = new ChromeDriver(c1);
		driver.get("https://grotechminds.com/drag-and-drop/");
		driver.manage().window().maximize();
		
		WebElement e1 =driver.findElement(By.id("container-1"));
		WebElement e2 =driver.findElement(By.id("div2"));
		Actions a1 = new Actions(driver);
		a1.dragAndDrop(e1, e2).perform();

	}

}
