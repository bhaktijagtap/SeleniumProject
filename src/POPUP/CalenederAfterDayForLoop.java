package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenederAfterDayForLoop {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");

		Thread.sleep(2000);
		// calender with textfield
		driver.findElement(By.id("ddate")).click(); // departure date
		Thread.sleep(2000);
		driver.findElement(By.id("fst_0_01/02/2026")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("divRtnCal")).click();
		
		for(; ;) {
			try {
				driver.findElement(By.id("trd_4_18/06/2026")).click();
				break;
			} catch (Exception e) {
				
				driver.findElement(By.id("img2Nex")).click();
				
			}
			Thread.sleep(1500);
		}

	}

}
