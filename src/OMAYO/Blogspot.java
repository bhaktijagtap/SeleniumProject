package OMAYO;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Blogspot {

	public static void main(String[] args) throws InterruptedException, AWTException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		driver.get("https://omayo.blogspot.com/");
		
		driver.findElement(By.className("dropbtn")).click();
		driver.findElement(By.linkText("Gmail")).click();
		driver.findElement(By.id("identifierId")).sendKeys("heybhaktijagtap@gmail.com");

		driver.navigate().back();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("timerButton")));
		driver.findElement(By.id("timerButton")).click();

		Alert alert = driver.switchTo().alert();

		System.out.println("Alert Message: " + alert.getText());

		alert.accept();

		driver.quit();

	}

}
