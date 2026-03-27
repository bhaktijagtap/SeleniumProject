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

public class AWS {

	public static void main(String[] args) throws InterruptedException, IOException {

		String dateTime = LocalDateTime.now().toString().replaceAll(":", "-");
		String dynamicName = "awsMenuBar" + dateTime;

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://aws.amazon.com/");
		Thread.sleep(3000);

		WebElement menuBar = driver.findElement(By.id("m-subnav"));
		File to = menuBar.getScreenshotAs(OutputType.FILE);
		File from = new File("C:\\Automation\\" + dynamicName + ".png");
	    FileHandler.copy(from, to);

	}

}
