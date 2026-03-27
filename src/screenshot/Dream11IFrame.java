package screenshot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dream11IFrame {
	public static void main(String[] args) throws InterruptedException {

		 ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.dream11.com/fantasy-football");
		Thread.sleep(1000);

		//driver.switchTo().frame(0);//int 
		//driver.switchTo().frame("send-sms-iframe"); // string
		 WebElement iframe = driver.findElement(By.className("send-sms-iframe")); // webelement
		
		Thread.sleep(1000);
		driver.findElement(By.id("regEmail")).sendKeys("9876543210");
		
		Thread.sleep(1000);
		driver.close();

	}

}
