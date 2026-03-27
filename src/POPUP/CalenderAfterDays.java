package POPUP;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CalenderAfterDays {
	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options  = new ChromeOptions();
		options.addArguments("--disable-notifications");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		
		//Thread.sleep(2000);
		// calender with textfield
		driver.findElement(By.id("ddate")).click();  //departure date
		//Thread.sleep(2000);
		driver.findElement(By.id("fst_0_01/02/2026")).click();
		//Thread.sleep(2000);
		driver.findElement(By.id("divRtnCal")).click(); // return date block click
		//Thread.sleep(2000);
		driver.findElement(By.id("img2Nex")).click(); // for next calender click
		//Thread.sleep(2000);
		driver.findElement(By.id("img2Nex")).click();
		//Thread.sleep(2000);
		driver.findElement(By.id("img2Nex")).click();
		//Thread.sleep(2000);
		driver.findElement(By.id("six_0_31/05/2026")).click();
		//Thread.sleep(2000);
	}

}
