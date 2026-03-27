package child_popup_MultipleWindow;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) throws InterruptedException {

		String expected_URL = "https://www.barbequenation.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("file:///C:/Users/ACER/Downloads/MultipleWindow.html");

		driver.findElement(By.xpath("//input[@value=\'Open Food Sites\']")).click();

		String parentWindow = driver.getWindowHandle();

		Set<String> allHandle = driver.getWindowHandles();
		Thread.sleep(9000);
		//MAXIMIZE ONLY BARBEQUE
		String actual_url = driver.getCurrentUrl();
		if(expected_URL.equals(actual_url)) {
			Thread.sleep(9000);
		    driver.manage().window().maximize();
		}
		Thread.sleep(9000);
		driver.quit();

	}

}
/*
 2.write a script for multiple window pop-up
 * open the browser
 * maximize
 * enter into multiple window pop page
 * click on open food sites
 * maximize only barbeque nation page
 * handle notification
 * close only the remaining 2 child window popup
 */
