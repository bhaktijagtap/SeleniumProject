package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PromptAlert {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Alerts.html");	
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("analystic")).click();
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("btn.btn-info")).click();
		Thread.sleep(1000);
		
		
		driver.findElement(By.id("OKTab")).click();
		Thread.sleep(1000);
		driver.close();
		
	}

}
