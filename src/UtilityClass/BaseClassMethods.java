package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClassMethods {

	public static ChromeDriver driver = null;

	public static void preCondition() throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
	}
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("itsbhaktij@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("Bhakti@123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	public static void logout() {
		driver.findElement(By.linkText("log out")).click();
		
	}
	public static void postCondition() {
		driver.close();
	}
}
	