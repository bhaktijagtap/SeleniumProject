package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ArrowKeyRedBus {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		WebElement from = driver.findElement(By.id("srcinput"));
		act.sendKeys(from, "pune");
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		Thread.sleep(2000);
		//WebElement to = driver.findElement(By.id("destinput"));
		act.sendKeys("chennai").perform();
		Thread.sleep(2000);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	}
}
