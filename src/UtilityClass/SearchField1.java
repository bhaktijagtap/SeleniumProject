package UtilityClass;

import org.openqa.selenium.By;

public class SearchField1 extends Base {
	
	public static void main(String[] args) throws InterruptedException {
		preCondition();
		login();
		driver.findElement(By.id("small-searchterms")).sendKeys("watch");
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		logout();
		postCondition();

	}

}
