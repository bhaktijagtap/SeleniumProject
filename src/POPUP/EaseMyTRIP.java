package POPUP;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EaseMyTRIP {

	public static void main(String[] args) throws InterruptedException {

		// Disable notifications
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");

		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");

		

		// From city
		driver.findElement(By.cssSelector(".srctinput.autoFlll")).click();
		driver.findElement(By.id("a_FromSector_show")).sendKeys("Pune");

		
		driver.findElement(By.xpath("//span[text()='Pune(PNQ)']")).click();

		// To city
		//driver.findElement(By.id("a_EditboxTo_show")).sendKeys("Delhi");
		
		driver.findElement(By.className("autosrpt")).click();

		// Departure date
		driver.findElement(By.id("ddate")).click();
		
		driver.findElement(By.id("fst_1_02/02/2026")).click();

		// Return date
		driver.findElement(By.id("07/02/2026")).click();
		driver.findElement(By.id("rdate")).click();
		
		driver.findElement(By.xpath("//li[@id='fst_6_07/03/2026']")).click();

		// Traveller
		driver.findElement(By.cssSelector(".ftn25.mgr3.drpNoTrv")).click();

		// Add adult
		driver.findElement(By.cssSelector(".add.plus_boxChd")).click();

		// Done
		driver.findElement(By.id("btnTrvl")).click();
	}
}
