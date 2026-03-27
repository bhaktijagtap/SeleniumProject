package Child_Popup;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ChildWindow {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		String parentHandle = driver.getWindowHandle();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Facebook']")));

		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		Thread.sleep(2000);

		Set<String> allHandles = driver.getWindowHandles();

		for (String str : allHandles) 

			driver.switchTo().window(str);

		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[contains@id,'_r1e_']")).sendKeys("its@gmail.com");
		driver.close();

	}
}
