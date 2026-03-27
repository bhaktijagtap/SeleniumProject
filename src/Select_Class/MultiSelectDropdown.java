package Select_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropdown {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("file:///C:/Users/ACER/Downloads/demo.html");
		Thread.sleep(2000);
		
		WebElement multi = driver.findElement(By.id("multiple_cars"));
		Select sel = new Select(multi);
		
		//selecting
		sel.selectByVisibleText("Jaguar");
		Thread.sleep(2000);
		
		sel.selectByValue("toy");
		Thread.sleep(2000);
		
		sel.selectByIndex(1);
		Thread.sleep(2000);
		
		//de-selcting
		sel.deselectByVisibleText("Jaguar");
		Thread.sleep(2000);
		
		sel.deselectByValue("toy");
		Thread.sleep(2000);
		
		sel.deselectByIndex(1);
		Thread.sleep(2000);
		
		//de-select all at once
		//sel.deselectAll();
		
		driver.close();
		
	}

}
