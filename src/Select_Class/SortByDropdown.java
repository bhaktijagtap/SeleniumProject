package Select_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SortByDropdown {
	
	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		driver.findElement(By.linkText("Digital downloads")).click();
		
		WebElement multi = driver.findElement(By.id("products-orderby"));//
		Select sel = new Select(multi);
		int i = 0;
		List<WebElement> options = sel.getOptions();
		
//		for (WebElement web : options) {
//		     multi = driver.findElement(By.id("products-orderby"));//
//		    sel = new Select(multi);
//			sel.selectByIndex(i++);
//			Thread.sleep(2000);
//		}
		for (WebElement web : options) {
			  multi = driver.findElement(By.id("products-pagesize"));//
			    sel = new Select(multi);
				sel.selectByIndex(i++);
				Thread.sleep(2000);
		}
//		for (WebElement web : options) {
//				 multi = driver.findElement(By.id("products-viewmode"));//
//				    sel = new Select(multi);
//					sel.selectByIndex(i++);
//					Thread.sleep(2000);
//			//driver.navigate().back();   
//		}
	}
	

}

/*WRITE A SCRIPT FOR sort by dropdown menu
in digital download project page
open
maximize
enter dws homepage
click on digital download page
select all option 
available inside sort by dropdown menu */