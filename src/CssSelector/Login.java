package CssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {
	
	public static void main(String[] args) throws InterruptedException {

		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.cssSelector("a[href='/login']")).click();
		
		driver.findElement(By.cssSelector("input#Email"))
	    .sendKeys("itsbhaktij@gmail.com");
		
		driver.findElement(By.cssSelector("input#Password"))
	    .sendKeys("Bhakti@123");
		
		driver.findElement(By.cssSelector("input.button-1.login-button")).click();
		
		Thread.sleep(3000);
		
		driver.quit();
		
	}

}
