package Find_Elements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionOnMultipleEle {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

//	    List<WebElement> poll = driver.findElements(By.name("pollanswers-1"));
//	    
//	    for (WebElement web : poll) {
//			web.click();
//			Thread.sleep(2000);
//		}

		List<WebElement> headerLinks = driver.findElements(By.xpath("//div[@class=\'header-links']/ul/li/a"));
//div[@class="header-links"/ul/li/a]   using contains also
		for (WebElement web : headerLinks) {
			web.click();
			Thread.sleep(2000);
			driver.navigate().back();
			Thread.sleep(2000);
		}
	}

}

