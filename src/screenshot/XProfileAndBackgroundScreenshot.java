package screenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class XProfileAndBackgroundScreenshot {

	public static void main(String[] args) throws InterruptedException, IOException {

		String date = LocalDateTime.now().toString().replaceAll(":", "-");
		String dynamicName = "XTwitter"+date;
		System.out.println(dynamicName);
		
		
		//String time = LocalDateTime.now().toString().replace(":", "-");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// webpage of x
	
		driver.get("https://x.com/junjihyunonly?lang=en");
		Thread.sleep(10000);
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Automation\\" + dynamicName + ".png");
		FileHandler.copy(from, to);

		// Background picture
		driver.get("https://x.com/junjihyunonly/header_photo");
		Thread.sleep(8000);

		WebElement headerImg = driver.findElement(By.xpath("//img[@class='css-9pa8cd']"));

		File headerFrom = headerImg.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(headerFrom, new File("C:\\Automation\\Header_" + dynamicName + ".png"));

		// profile picture
		driver.get("https://x.com/junjihyunonly/photo");
		Thread.sleep(8000);

		WebElement profileImg = driver.findElement(By.xpath("//img[@class='css-9pa8cd']"));

		File profileFrom = profileImg.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(profileFrom, new File("C:\\Automation\\Profile_" + dynamicName + ".png"));

		Thread.sleep(2000);
		driver.close();
	}
}
