package Find_Elements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FooterMenuInDWS {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		//act.keyDown(Keys.PAGE_DOWN).perform();
		act.scrollByAmount(0, 1000).perform();
		Thread.sleep(2000);
	
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='RSS']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='YouTube']")).click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[text()='Google+']")).click();
		Thread.sleep(2000);
		
		
	}
}

/*

2. 
write a script for e-commerce link in footer section
open the browser
maximize
enter into dws webpages
scroll down
click fb, twitter, rss,yt, google+ by using findelemets
close browser


*/
