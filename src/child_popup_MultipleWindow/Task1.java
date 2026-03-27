package child_popup_MultipleWindow;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {
	
	public static void main(String[] args) throws InterruptedException {
		
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
		 driver.get("file:///C:/Users/ACER/Downloads/MultipleWindow.html");
		 
		 driver.findElement(By.xpath("//input[@value=\'Open Food Sites\']")).click();
		 
		 String parentWindow = driver.getWindowHandle();
		 
		Set<String> allHandle = driver.getWindowHandles();
		
		for (String str : allHandle) 
			System.out.println(str);
		
		
		 String currURL = driver.getCurrentUrl();
		 
		 System.out.println(currURL);
		 
		 driver.quit();
		 
		 
	}

} 
/*1.write a script for multiple window pop-up
 * open the browser
 * maximize
 * enter into multiple window pop page
 * click on open food sites
 * read url often all the child window popup
 * 
 * -----------------------------------------------
 * 
 * 2.write a script for multiple window pop-up
 * open the browser
 * maximize
 * enter into multiple window pop page
 * click on open food sites
 * maximize only barbeque nation page
 * handle notification
 * close only the remaining 2 child window popup
 * 
 * ------------------------------------------------
 * 
 * 3.write a script for multiple window pop-up
 * open the browser
 * maximize
 * enter into multiple window pop page
 * click on open food sites
 * maximize all child browser popup
 * minimize the multiple window page 
 * close only that page
 * 
 * -------------------------------------
 * 
 * 4.write a script for multiple window pop-up
 * open the browser
 * maximize
 * enter into multiple window pop page
 * click on open food sites
 * maximize olive garden page
 * click login button in olive garden page
 * take screenshot of olove garden page
 * close all t he browsers
 * 
 * */
