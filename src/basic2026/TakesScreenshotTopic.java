package basic2026;

import java.io.File;
import java.io.IOException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenshotTopic {

	public static void main(String[] args) throws IOException, InterruptedException 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
		

    Thread.sleep(2000);
		
         TakesScreenshot ts = driver;
          File source =  ts.getScreenshotAs(OutputType.FILE);
          File Destination = new File ("C:\\Users\\harje\\OneDrive\\Pictures\\Selenium screenshots\\" + new TakesScreenshotTopic().getClass() + Math.random() + ".png");
          FileHandler.copy(source, Destination);
	}

}
