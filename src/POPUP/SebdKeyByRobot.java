package POPUP;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SebdKeyByRobot {

	public static void main(String[] args) throws InterruptedException, AWTException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
        Robot bot = new Robot();
        
        bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		

		bot.keyPress(KeyEvent.VK_S);
		Thread.sleep(1000);
		

		bot.keyPress(KeyEvent.VK_A);
		Thread.sleep(1000);
		

		bot.keyPress(KeyEvent.VK_I);
		Thread.sleep(1000);
		
		bot.keyPress(KeyEvent.VK_TAB);
		bot.keyRelease(KeyEvent.VK_S);
		bot.keyRelease(KeyEvent.VK_A);
		bot.keyRelease(KeyEvent.VK_I);							
		
		
		
		
		
	}

}
