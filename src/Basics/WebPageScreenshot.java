package Basics;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebPageScreenshot {
	
	public static void main(String[] args) throws InterruptedException, IOException {

		String date = LocalDateTime.now().toString().replaceAll(":", "-");
		String dynamicName = "BMW"+date;
		System.out.println(dynamicName);
		
		 WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.bmw.in/en/index.html");
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Automation\\"+dynamicName+".png");
		FileHandler.copy(from,to);
	
		Thread.sleep(2000);
		driver.close();
		
}

}
