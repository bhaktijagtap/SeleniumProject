package UtilityClass;

import org.openqa.selenium.By;

public class ClickShoppingCart extends Base {
		 public static void main(String[] args) throws InterruptedException {
		  preCondition();
		  login();
		  driver.findElement(By.className("cart-label")).click();
		  logout();
		  postCondition();
		 }

		}                      