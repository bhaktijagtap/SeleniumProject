package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectors {

	public static void main(String[] args) {
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//driver.findElement(By.id("small-searchterms")).sendKeys("match");
		
		//driver.findElement(By.cssSelector("input[value-'search']")).click();
		
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("pillow");
		
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		
		
	}
}
