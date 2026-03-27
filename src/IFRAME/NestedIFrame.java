package IFRAME;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIFrame {

		public static void main(String[] args) throws InterruptedException {

			ChromeDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demo.automationtesting.in/Frames.html");
			Thread.sleep(2000);
			driver.findElement(By.linkText("Iframe with an Iframe")).click();
			WebElement outerFrame = driver.findElement(By.xpath("//div[@id='Multiple']/iframe"));
			driver.switchTo().frame(outerFrame);
			WebElement innerFrame = driver.findElement(By.xpath("//div[@class='iframe-container']/iframe"));
			driver.switchTo().frame(innerFrame);
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys("friday");
			Thread.sleep(2000);
			driver.close();
			
			
	
}

}
