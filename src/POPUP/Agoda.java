package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Agoda {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");

		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.agoda.com/");

		Thread.sleep(2000);

		driver.findElement(By.id("check-in-box")).click();
		Thread.sleep(2000);

		for (;;) {
			try {
				driver.findElement(By.cssSelector("span[data-selenium-date='2026-01-31']")).click();
				break;
			} catch (Exception e) {
				driver.findElement(By.cssSelector("button[aria-label='Next Month']")).click();
				Thread.sleep(1500);
			}
		}

		driver.findElement(By.cssSelector("span[data-selenium-date='2026-02-18']")).click();
	}
}
