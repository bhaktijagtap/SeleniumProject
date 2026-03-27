package UtilityClass;

import org.openqa.selenium.By;

public class DigitalDownload extends Base {
	 public static void main(String[] args) throws InterruptedException {
	  preCondition();
	  login();
	  driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	//  driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
	  
	//  driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]")).click();
	  driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
	   driver.findElement(By.xpath("//button[text()='Remove']")).click();
	   logout();
	   postCondition();
	   
	 }

	}