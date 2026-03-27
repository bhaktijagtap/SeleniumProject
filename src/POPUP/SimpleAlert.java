package POPUP;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleAlert {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");	
		Thread.sleep(1000);
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		Thread.sleep(1000);
		
		Alert alt = driver.switchTo().alert();
		System.out.println(alt.getText());
		
		driver.switchTo().alert().accept();
		driver.findElement(By.className("ico-login")).click();
		Thread.sleep(1000);
		driver.close();
		
		
		
	}
}
