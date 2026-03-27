package WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DMS {

      public static void main(String[] args) throws InterruptedException {
		
		// open the browser
		ChromeDriver driver = new ChromeDriver();
		// MAXIMIZE THE BROWSER
		driver.manage().window().maximize();
		// enter  into demo web shop page
		driver.get("https://demowebshop.tricentis.com/");
		//WebElement searchField = driver.findElement(By.tagName("input"));
		//searchField.sendKeys("iphone");
		
		//WebElement register = driver.findElement(By.tagName("a"));
		WebElement register = driver.findElement(By.className("ico-register"));
		register.click();
		Thread.sleep(3000);
		// close the browser
		driver.close();
		
	}
}
