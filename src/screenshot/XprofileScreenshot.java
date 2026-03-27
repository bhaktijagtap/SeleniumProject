package screenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class XprofileScreenshot {

	public static void main(String[] args) throws InterruptedException, IOException {

		String dateTime = LocalDateTime.now().toString().replaceAll(":", "-");
		String dynamicName = "BackgroundPicture" + dateTime;

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://x.com/junjihyunonly?lang=en");
		Thread.sleep(5000);

		driver.get("https://x.com/junjihyunonly/header_photo");
		Thread.sleep(5000);
		

		WebElement searchBox = driver.findElement(
				By.xpath("//img[@class='css-9pa8cd']")); 
		File from = searchBox.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Automation\\" + dynamicName + ".png");
		FileHandler.copy(from, to);
		
		

		Thread.sleep(2000);
		driver.close();

	}

}
