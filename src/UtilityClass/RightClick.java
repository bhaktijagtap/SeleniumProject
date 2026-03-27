package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	
	public static void main(String[] args) throws InterruptedException {
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		
		//Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		
//		WebElement rightClickMe = driver.findElement(By.xpath("//span[text()='right click me']"));
//		
//		WebElement copy = driver.findElement(By.xpath("//span[text()='Copy']"));
//		
//		act.moveToElement(rightClickMe).contextClick().click(copy).perform();
//		Thread.sleep(2000);
//		
		WebElement doubleClickMe = driver.findElement(By.xpath("//span[text()='Double-Click Me To See Alert']"));
		
		//WebElement doubleClick = driver.findElement(By.xpath("//span[text()='doubleClick']"));
		
		act.moveToElement(doubleClickMe).contextClick().click().perform();
		
		
	}

} 
