package UtilityClass;

import org.openqa.selenium.By;

public class Base extends BaseClassMethods{
	
	public static void main(String[] args) throws InterruptedException {
		
		preCondition();
		Thread.sleep(1000);
		login();
		driver.findElement(By.id("small-searchterms")).sendKeys("Bhakti");
		driver.findElement(By.cssSelector("input[value='search']")).click();
		logout();
		postCondition();
	}

}
/* 1. write a script for dws register module. 
 * open the browser --> maximize the browser --> enter dws site -> 
 * click register link -> fill all details of register form and then click register button*
 * do only absolute xpath for all the elements/
 * 
 * 2. write the remaining 2 scripts which is present in white board and complete task by using base class
 */