package UtilityClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class RelativeXPath extends Base {
	
	public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		Thread.sleep(3000);
		//driver.findElement(By.xpath(("//input[@value='Add To Cart'])[2]")).click();
		// XPATH BY TEXT FUNCTION
		//WebElement manufacture = driver.findElement(By.xpath("//strong[text()='manufacturers'"));
		//System.out.println(manufacture.getText());
		
		// XPATH BY CONTAINS TEXT
		//driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		
		driver.findElement(By.xpath("//input[contains(@class,'search-bar-text')]")).sendKeys("watch");
		
		
		
	} // //a[text()='didgital downloads;]

}

/*
 * 1. 
 * */
