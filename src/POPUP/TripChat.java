package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TripChat {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");

		Thread.sleep(5000);

		// ❌ This is NOT notification, it is HTML popup
		// ✅ Close the popup
		try {
			driver.findElement(By.className("emt_header_close")).click();
		} catch (Exception e) {
			System.out.println("Popup not displayed");
		}

		Thread.sleep(2000);

		// From city (ID)
		driver.findElement(By.id("a_FromSector_show")).sendKeys("Pune");
		Thread.sleep(2000);
		driver.findElement(By.id("spnPune")).click();

		// To city (ID)
		driver.findElement(By.id("a_EditboxTo_show")).sendKeys("Delhi");
		Thread.sleep(2000);
		driver.findElement(By.id("spnDelhi")).click();

		// Departure date
		driver.findElement(By.id("ddate")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("fiv_4_29/01/2026")).click();

		// Traveller
		driver.findElement(By.id("divPaxInfo")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("addAdult")).click();

		System.out.println("Script executed successfully");
	}
}
