package Basics;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class WebElementScreenshot {

	public static void main(String[] args) throws InterruptedException, IOException {

		String dateTime = LocalDateTime.now().toString().replaceAll(":", "-");
		String dynamicName = "dwsSearchBox"+dateTime;
		
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement searchBox = driver.findElement(By.xpath("//div[@class='search-box']"));
		File from = searchBox.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Automation\\"+dynamicName+".png");
		FileHandler.copy(from, to);

	}

}
