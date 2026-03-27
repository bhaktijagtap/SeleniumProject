package UtilityClass;

import org.openqa.selenium.By;

public class GiftCart extends Base{
	 public static void main(String[] args) throws InterruptedException {
	  preCondition();
	  login();
	  driver.findElement(By.xpath("//a[contains(text(),'Gift Cards')]")).click();
	  driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();
	  driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("BHAKTI JAGTAP");
	  logout();
	  postCondition();
	 }

	 
	}
