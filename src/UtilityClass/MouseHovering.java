package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHovering {
	
	public static void main(String[] args) throws InterruptedException {
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://myntra.com/");
		
		Thread.sleep(2000);
		
		Actions act = new Actions(driver);
		
		 WebElement genZ = driver.findElement(By.xpath("//a[@data-group='genZ']"));
		 
		 act.moveToElement(genZ).perform();
		 
		 Thread.sleep(2000);
		 
		 WebElement jeans = driver.findElement(By.xpath("//a[text()='Jeans Under ₹599 and @data-rectid=878']"));
		 
		 act.click(jeans).perform();
	}

}
