package Find_Elements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Header_Menu {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		List<WebElement> header = driver.findElements(By.xpath("//div[@class='header-menu']/ul/li"));

		
		for (WebElement web : header) {
			web.click();
			
			driver.navigate().back();
			Thread.sleep(2000);
		}
	}

}
/*
 * write a script for dws homepages open the browser maximize enter into dws
 * webpages -top-menu-triangle click all the products sections in heade area
 * like books , computer, electronics and appearel and shoes, digital downloads
 * and jwellary, giftcars=d by using find elements close
 */