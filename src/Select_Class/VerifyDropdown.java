package Select_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifyDropdown {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("file:///C:/Users/ACER/Downloads/demo.html");
		Thread.sleep(2000);

		WebElement single = driver.findElement(By.id("standard_cars"));
		Select sel = new Select(single);
		
		if(sel.isMultiple()) {
			System.out.println("It performs De-Select");
		}else {
			System.out.println("It can't perform De-Select");
		}
		driver.close();
	}

}
