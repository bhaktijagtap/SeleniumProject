package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSELECTOR1 {
	
   public static void main(String[] args) {
		
        ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("pillow");
		
		WebElement poll = driver.findElement(By.cssSelector(".block.block-poll>div>strong"));
		System.out.println(poll.getText());
   }

		
}
