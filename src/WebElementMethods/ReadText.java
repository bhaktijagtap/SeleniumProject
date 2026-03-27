package WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadText {
	
	public static void main(String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		//WebElement register = driver.findElement(By.className("ico-register"));
		
		WebElement register = driver.findElement(By.linkText("Register"));
		
	   System.out.println(register.getText());
		
		
	}

}
