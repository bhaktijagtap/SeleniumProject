package Select_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDropdown {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("file:///C:/Users/ACER/Downloads/demo.html");
		Thread.sleep(2000);

		WebElement single = driver.findElement(By.id("standard_cars"));
		Select sel = new Select(single);

		sel.selectByVisibleText("Jaguar");
		Thread.sleep(2000);

		sel.selectByValue("toy");
		Thread.sleep(2000);

		sel.selectByIndex(1);
		Thread.sleep(2000);

		/* Exception in thread "main" java.lang.UnsupportedOperationException: You may
		   only deselect all options of a multi-select
		 sel.deselectAll();*/

		driver.close();

	}

}
