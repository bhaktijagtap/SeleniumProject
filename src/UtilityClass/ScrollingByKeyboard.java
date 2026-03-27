package UtilityClass;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollingByKeyboard {
	
	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.redbus.in/");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		//act.keyDown(Keys.PAGE_DOWN).perform();
		act.scrollByAmount(0, 500).perform();
	}

}
