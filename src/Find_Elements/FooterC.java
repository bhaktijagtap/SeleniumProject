package Find_Elements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FooterC {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Enter into DWS webpage
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		// Scroll down
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 1000).perform();
		Thread.sleep(2000);

		// Locate all footer social media links
		List<WebElement> socialLinks = driver.findElements(
				By.xpath("//div[@class='column follow-us']//a"));

		System.out.println("Total Links: " + socialLinks.size());

		// Using for-each loop
		for (WebElement link : socialLinks) {

			link.click();
			Thread.sleep(2000);

			driver.navigate().back();
			Thread.sleep(2000);

			// Scroll again after coming back
			act.scrollByAmount(0, 1000).perform();
			Thread.sleep(2000);

			// Re-locate elements to avoid StaleElementReferenceException
			socialLinks = driver.findElements(
					By.xpath("//div[@class='column follow-us']//a"));
		}

		// Close browser
		driver.quit();
	}
}
