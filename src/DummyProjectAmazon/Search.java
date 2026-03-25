package DummyProjectAmazon;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Search extends LaunchAndQuit
{
	@Test(groups = {"regression" })
	public void search1() throws InterruptedException
	{
		Thread.sleep(3000);
		WebElement e1=  driver.findElement(By.id("twotabsearchtextbox"));
        e1.sendKeys("shoe" + Keys.ENTER);
        Thread.sleep(2000);
	}

}
